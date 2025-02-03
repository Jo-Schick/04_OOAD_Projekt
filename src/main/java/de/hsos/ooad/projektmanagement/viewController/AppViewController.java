/**
 * Der AppViewController ist für die Steuerung der Hauptansicht der Anwendung verantwortlich.
 * Er verwaltet die Projektliste, Benutzerwechsel, das Laden von Projekten und die Interaktion mit Overlays.
 *
 * Verantwortlich: Jonas Schick
 * Mitwirkend: Leon Vetterick
 */

package de.hsos.ooad.projektmanagement.viewController;

import de.hsos.ooad.projektmanagement.manager.Manager;
import de.hsos.ooad.projektmanagement.model.Project;
import de.hsos.ooad.projektmanagement.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class AppViewController {

    private final Manager manager = Manager.getInstance();
    private ContentViewController contentController;
    private Label activeLabel;
    private Project activeProject;

    @FXML
    private Label projectName;
    @FXML
    private AnchorPane contentPane;
    @FXML
    private VBox projectList;
    @FXML
    private MenuButton userMenu;
    @FXML
    private Button btnEdit;

    /**
     * Wird beim Initialisieren der Ansicht aufgerufen.
     * Lädt das Content-View, die Benutzer und die Projekte für den aktuellen Benutzer.
     */
    @FXML
    public void initialize() {
        loadContentView();
        loadUsers();
        loadProjectsForCurrentUser();
    }

    /**
     * Lädt alle verfügbaren Benutzer in das Benutzer-Menü.
     * Setzt automatisch den ersten Benutzer als aktuellen Benutzer.
     */
    private void loadUsers() {
        Map<Integer, String> users = manager.getAllUsers();

        if (!users.isEmpty()) {
            Map.Entry<Integer, String> firstEntry = users.entrySet().iterator().next();
            manager.setCurrentUser(manager.getUser(firstEntry.getKey()));
            userMenu.setText(manager.getCurrentUser().getName());
        }

        userMenu.getItems().clear();

        for (Map.Entry<Integer, String> entry : users.entrySet()) {
            User user = manager.getUser(entry.getKey());
            MenuItem item = new MenuItem(user.getName());
            item.setOnAction(event -> switchUser(user));
            userMenu.getItems().add(item);
        }
    }

    /**
     * Wechselt den aktuellen Benutzer und lädt die zugehörigen Projekte neu.
     *
     * @param user Der Benutzer, der gesetzt werden soll.
     */
    private void switchUser(User user) {
        manager.setCurrentUser(user);
        userMenu.setText(user.getName());
        loadProjectsForCurrentUser();
    }

    /**
     * Lädt alle Projekte des aktuellen Benutzers und zeigt sie in der UI an.
     */
    private void loadProjectsForCurrentUser() {
        projectList.getChildren().clear();

        List<Project> userProjects = manager.getProjectsByUser(manager.getCurrentUser().getId());
        boolean firstProject = true;

        for (Project project : userProjects) {
            String projectName = project.getName();

            Label label = new Label(projectName);
            label.setCursor(Cursor.HAND);
            projectList.getChildren().add(label);

            label.setOnMouseClicked(event -> onProjectClick(label, project));

            if (firstProject) {
                firstProject = false;
                setActiveProject(label, project);
            }
        }
    }

    /**
     * Wird aufgerufen, wenn ein Projekt aus der Liste ausgewählt wird.
     *
     * @param clickedLabel Die angeklickte Projekt-Label.
     * @param project      Das ausgewählte Projekt.
     */
    private void onProjectClick(Label clickedLabel, Project project) {
        setActiveProject(clickedLabel, project);
    }

    /**
     * Setzt das aktive Projekt und lädt dessen Inhalte.
     *
     * @param clickedLabel Die angeklickte Projekt-Label.
     * @param project      Das aktive Projekt.
     */
    private void setActiveProject(Label clickedLabel, Project project) {
        if (activeLabel != null) {
            activeLabel.getStyleClass().remove("active-project");
        }

        activeLabel = clickedLabel;
        activeLabel.getStyleClass().add("active-project");
        activeProject = project;
        projectName.setText(activeProject.getName());

        if (contentController != null && activeProject != null) {
            loadProjectContent(activeProject.getId());
        }

        // Verstecke den Bearbeiten-Button, wenn der aktuelle Benutzer nicht der Autor ist
        btnEdit.setVisible(manager.getCurrentUser().equals(activeProject.getAuthor()));
    }

    /**
     * Lädt die Inhaltsansicht der Anwendung.
     */
    private void loadContentView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/content_view.fxml"));
            Parent contentRoot = loader.load();
            contentController = loader.getController();

            contentPane.getChildren().clear();
            contentPane.getChildren().add(contentRoot);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lädt den Inhalt eines bestimmten Projekts in die Ansicht.
     *
     * @param projectId Die ID des zu ladenden Projekts.
     */
    private void loadProjectContent(int projectId) {
        if (contentController != null) {
            contentController.setActiveProject(projectId);
        }
    }

    /**
     * Öffnet das Overlay zum Hinzufügen eines neuen Projekts.
     */
    @FXML
    public void showAddOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_project_overlay.fxml"));
            Parent root = loader.load();

            AddProjectOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);
            overlayController.setOnSaveCallback(this::createProject);

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Projekt hinzufügen");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Öffnet das Overlay zum Bearbeiten des aktuellen Projekts.
     */
    public void showEditOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_project_overlay.fxml"));
            Parent root = loader.load();

            AddProjectOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);
            overlayController.setOnSaveCallback(this::editProject);

            overlayController.setProjectData(activeProject.getName(), activeProject.getDescription(), activeProject.getDeadline(), activeProject.getAssignedUsers());

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Projekt bearbeiten");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Aktualisiert das aktuelle Projekt mit den neuen Daten.
     */
    public void editProject(String projectName, String projectDescription, LocalDate projectDeadline, List<Integer> userIds) {
        if (projectName == null || projectName.isEmpty() ||
                projectDescription == null || projectDescription.isEmpty() ||
                projectDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        Project project = activeProject;
        project.setName(projectName);
        project.setDescription(projectDescription);
        project.setDeadline(projectDeadline);

        project.getAssignedUsers().clear();
        for (Integer userId : userIds) {
            manager.assignProject(project.getId(), userId);
        }

        activeLabel.setText(projectName);
        loadProjectsForCurrentUser();
    }

    /**
     * Erstellt ein neues Projekt mit den angegebenen Daten.
     */
    public void createProject(String projectName, String projectDescription, LocalDate projectDeadline, List<Integer> userIds) {
        if (projectName == null || projectName.isEmpty() || projectDescription == null || projectDescription.isEmpty() || projectDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        LocalDate createDate = LocalDate.now();
        int projectId = manager.addProject(projectName, projectDescription, projectDeadline, createDate, manager.getCurrentUser());

        for (Integer userId : userIds) {
            manager.assignProject(projectId, userId);
        }

        loadProjectsForCurrentUser();
    }
}

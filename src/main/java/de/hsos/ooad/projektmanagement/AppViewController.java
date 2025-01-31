package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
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

    @FXML
    private AnchorPane contentPane;

    @FXML
    private VBox projectList;

    @FXML
    private MenuButton userMenu;

    private String currentUser;

    @FXML
    public void initialize() {
        loadContentView();
        loadUsers();
        loadProjects();
    }

    /**
     * Lädt die Benutzerliste aus dem Manager und setzt den ersten Benutzer als Standard.
     */
    private void loadUsers() {
        Map<Integer, String> users = manager.getAllUsers();

        if (!users.isEmpty()) {
            Map.Entry<Integer, String> firstEntry = users.entrySet().iterator().next();
            currentUser = firstEntry.getValue();  // Ersten Benutzer als Standard setzen
            userMenu.setText(currentUser);
        }

        userMenu.getItems().clear();

        for (Map.Entry<Integer, String> entry : users.entrySet()) {
            String user = entry.getValue();
            MenuItem item = new MenuItem(user);
            item.setOnAction(event -> switchUser(user));
            userMenu.getItems().add(item);
        }
    }

    private void switchUser(String user) {
        currentUser = user;
        userMenu.setText(user);
        //loadProjectsForCurrentUser();
    }

    /*
    private void loadProjectsForCurrentUser() {
        projectList.getChildren().clear();

        Map<Integer, String> userProjects = manager.getProjectsByUser(currentUser);
        boolean firstProject = true;

        for (Map.Entry<Integer, String> entry : userProjects.entrySet()) {
            int projectId = entry.getKey();
            String projectName = entry.getValue();

            Label label = new Label(projectName);
            label.setCursor(Cursor.HAND);
            projectList.getChildren().add(label);

            label.setOnMouseClicked(event -> onProjectClick(label, projectId));

            if (firstProject) {
                firstProject = false;
                setActiveProject(label, projectId);
            }
        }
    }
    */

    /**
     * Lädt die Projektliste aus dem Manager und zeigt sie in der UI an.
     */
    private void loadProjects() {
        projectList.getChildren().clear();

        Map<Integer, String> allProjects = manager.getAllProjects();
        boolean firstProject = true;

        for (Map.Entry<Integer, String> entry : allProjects.entrySet()) {
            int projectId = entry.getKey();
            String projectName = entry.getValue();

            Label label = new Label(projectName);
            label.setCursor(Cursor.HAND);
            projectList.getChildren().add(label);

            label.setOnMouseClicked(event -> onProjectClick(label, projectId));

            if (firstProject) {
                firstProject = false;
                setActiveProject(label, projectId);
            }
        }
    }

    private void onProjectClick(Label clickedLabel, int projectId) {
        setActiveProject(clickedLabel, projectId);
    }

    private void setActiveProject(Label clickedLabel, int projectId) {
        if (activeLabel != null) {
            activeLabel.getStyleClass().remove("active-project");
        }

        activeLabel = clickedLabel;
        activeLabel.getStyleClass().add("active-project");

        loadProjectContent(projectId);
    }

    /**
     * Lädt die Haupt-Content-View in das contentPane.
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

    private void loadProjectContent(int projectId) {
        if (contentController != null) {
            contentController.setProject(projectId);
        }
    }

    /**
     * Zeigt das Overlay zum Erstellen eines neuen Projekts.
     */
    public void showOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_project_overlay.fxml"));
            Parent root = loader.load();

            AddProjectOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);

            overlayController.setOnSaveCallback(this::createProject);

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Add Task");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Erstellt ein neues Projekt und aktualisiert die UI.
     */
    public void createProject(String projectName, String projectDescription, LocalDate projectDate, List<Integer> userIds) {
        if (projectName == null || projectName.isEmpty() ||
                projectDescription == null || projectDescription.isEmpty() ||
                projectDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        LocalDate createDate = LocalDate.now();
        int projectId = manager.addProject(projectName, projectDescription, projectDate, createDate);

        // Benutzer dem Projekt zuweisen
        for (Integer userId : userIds) {
            manager.assignProject(projectId, userId);
        }

        loadProjects();
    }

}

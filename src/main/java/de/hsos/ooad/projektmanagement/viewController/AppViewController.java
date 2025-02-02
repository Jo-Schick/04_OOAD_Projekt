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

    @FXML
    private Label projectName;

    private Project activeProject;

    @FXML
    private AnchorPane contentPane;

    @FXML
    private VBox projectList;

    @FXML
    private MenuButton userMenu;

    @FXML
    private Button btnEdit;

    @FXML
    public void initialize() {
        loadContentView();
        loadUsers();
        loadProjectsForCurrentUser();
    }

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

    private void switchUser(User user) {
        manager.setCurrentUser(user);
        userMenu.setText(user.getName());
        loadProjectsForCurrentUser();
    }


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

    private void onProjectClick(Label clickedLabel, Project project) {
        setActiveProject(clickedLabel, project);
    }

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


        if(manager.getCurrentUser() != activeProject.getAuthor()) {
            btnEdit.setVisible(false);
        } else {
            btnEdit.setVisible(true);
        }
    }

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
            contentController.setActiveProject(projectId);
        }
    }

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
            overlayStage.setTitle("Add Task");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
            overlayStage.setTitle("Add Task");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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

    public void createProject(String projectName, String projectDescription, LocalDate projectDeadline, List<Integer> userIds) {
        if (projectName == null || projectName.isEmpty() ||
                projectDescription == null || projectDescription.isEmpty() ||
                projectDeadline == null) {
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

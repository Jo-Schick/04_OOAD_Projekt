package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Project;
import de.hsos.ooad.projektmanagement.tasks.User;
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

    private User currentUser;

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
            currentUser = manager.getUser(firstEntry.getKey());
            userMenu.setText(currentUser.getName());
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
        currentUser = user;
        userMenu.setText(user.getName());
        loadProjectsForCurrentUser();
    }


    private void loadProjectsForCurrentUser() {
        projectList.getChildren().clear();

        List<Project> userProjects = manager.getProjectsByUser(currentUser.getId());
        boolean firstProject = true;

        for (Project project : userProjects) {
            int projectId = project.getId();
            String projectName = project.getName();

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

    public void createProject(String projectName, String projectDescription, LocalDate projectDate, List<Integer> userIds) {
        if (projectName == null || projectName.isEmpty() ||
                projectDescription == null || projectDescription.isEmpty() ||
                projectDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        LocalDate createDate = LocalDate.now();
        int projectId = manager.addProject(projectName, projectDescription, projectDate, createDate);

        for (Integer userId : userIds) {
            manager.assignProject(projectId, userId);
        }

        loadProjects();
    }

}

package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Map;

public class AppViewController {

    private ContentViewController contentController;
    private final Manager manager = Manager.getInstance();
    private Label activeLabel;

    @FXML
    private AnchorPane contentPane;

    @FXML
    private VBox projectList;


    public void initialize() {
        loadContentView();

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

    private void updateProjectList() {
        projectList.getChildren().clear();

        Map<Integer, String> allProjects = manager.getAllProjects();
        for (Map.Entry<Integer, String> entry : allProjects.entrySet()) {
            int projectId = entry.getKey();
            String projectName = entry.getValue();

            Label label = new Label(projectName);
            label.setCursor(Cursor.HAND);
            projectList.getChildren().add(label);

            label.setOnMouseClicked(event -> onProjectClick(label, projectId));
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

    public void createProject(String projectName, String projectDescription, LocalDate projectDate) {
        Date projectDeadline = Date.from(projectDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date createDate = new Date();

        if (projectName.isEmpty() || projectDescription.isEmpty() || projectDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        manager.addProject(projectName, projectDescription, projectDeadline, createDate, Color.BLUE);
        updateProjectList();
    }
}

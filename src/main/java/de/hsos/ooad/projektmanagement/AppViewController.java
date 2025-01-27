package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Project;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Map;
import java.util.ResourceBundle;

public class AppViewController {

    private ContentViewController contentController;
    private Manager manager = Manager.getInstance();
    private Label activeLabel;

    @FXML
    private AnchorPane contentPane;

    @FXML
    private VBox projectList;

    @FXML
    private VBox overlay;

    @FXML
    private TextField projectNameField;

    @FXML
    private TextArea projectDescriptionField;

    @FXML
    private DatePicker projectDatePicker;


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

    public void createProject() {
        String projectName = projectNameField.getText();
        String projectDescription = projectDescriptionField.getText();
        Date projectDeadline = Date.from(projectDatePicker.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date createDate = new Date();

        if (projectName.isEmpty() || projectDescription.isEmpty() || projectDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        manager.addProject(projectName, projectDescription, projectDeadline, createDate, Color.BLUE);
        updateProjectList();
        hideOverlay();
    }

    public void showOverlay() {
        overlay.setVisible(true);
        overlay.setPickOnBounds(true);
    }

    public void hideOverlay() {
        overlay.setVisible(false);
        overlay.setPickOnBounds(false);
    }
}

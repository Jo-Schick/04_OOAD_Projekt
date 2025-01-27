package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.time.ZoneId;
import java.util.Date;

public class ContentViewController {

    private Project project;
    @FXML
    private TextField taskNameField;
    @FXML
    private TextArea taskDescriptionField;
    @FXML
    private DatePicker taskDatePicker;
    @FXML
    private VBox overlay;
    @FXML
    private Label taskCount;
    @FXML
    private Label inProgressCount;
    @FXML
    private Label doneCount;
    @FXML
    private VBox taskToDoList;
    @FXML
    public VBox taskInProgressList;
    @FXML
    public VBox taskDoneList;
    @FXML
    private Label projectName;
    @FXML
    private Label dateAdded;
    @FXML
    private Label deadline;
    @FXML
    private Label projectDescription;

    public void initialize() {
        if (project != null) {
            projectName.setText(project.getName());
            projectDescription.setText(project.getDescription());
            dateAdded.setText(project.getCreateDate().toString());
            deadline.setText(project.getDeadline().toString());
            loadTaskList();
        }
    }

    public void createTask() {
        String taskName = taskNameField.getText();
        String taskDescription = taskDescriptionField.getText();
        Date taskDeadline = Date.from(taskDatePicker.getValue().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date createDate = new Date();

        if (taskName.isEmpty() || taskDescription.isEmpty() || taskDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        Manager.getInstance().addTask(taskName, taskDescription, taskDeadline, createDate, Status.TO_DO, project.getId(), new User(7,"yes","no"));
        loadTaskList();
        hideOverlay();
    }

    private void loadTaskList() {
        taskToDoList.getChildren().clear();
        taskInProgressList.getChildren().clear();
        taskDoneList.getChildren().clear();
        for (int taskId : project.getTasks()) {
            loadTaskView(taskId);
        }
    }

    private void loadTaskView(int taskId) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/task_view.fxml"));
            Parent taskRoot = loader.load();

            TaskViewController taskViewController = loader.getController();
            taskViewController.setTask(taskId);

            Task task = Manager.getInstance().getTask(taskId);
            switch (task.getStatus()) {
                case TO_DO -> addToStatusList(taskToDoList, taskRoot);
                case WORK_IN_PROGRESS -> addToStatusList(taskInProgressList, taskRoot);
                case DONE -> addToStatusList(taskDoneList, taskRoot);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void addToStatusList(VBox statusList, Parent taskRoot) {
        statusList.getChildren().add(taskRoot);
    }

    public void setProject(int projectId) {
        this.project = Manager.getInstance().getProject(projectId);
        initialize();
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

package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class ContentViewController {

    private Project project;

    @FXML
    private VBox taskToDoList;

    @FXML
    private VBox taskInProgressList;

    @FXML
    private VBox taskDoneList;

    @FXML
    private Label projectName;

    @FXML
    private Label dateAdded;

    @FXML
    private Label deadline;

    @FXML
    private Label projectDescription;

    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public void initialize() {
        if (project != null) {
            projectName.setText(project.getName());
            projectDescription.setText(project.getDescription());

            dateAdded.setText(project.getCreateDate().format(dateFormatter));  // Korrekte Formatierung für LocalDate
            deadline.setText(project.getDeadline().format(dateFormatter));  // Korrekte Formatierung für LocalDate

            loadTaskList();
        }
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

    public void showAddOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_task_overlay.fxml"));
            Parent root = loader.load();

            AddTaskOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);

            overlayController.setOnSaveCallback(this::createTask);

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Add Task");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createTask(String taskName, String taskDescription, LocalDate taskDate) {
        if (taskName == null || taskName.isEmpty() ||
                taskDescription == null || taskDescription.isEmpty() ||
                taskDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        LocalDate taskDeadline = taskDate;
        LocalDate createDate = LocalDate.now();

        Manager.getInstance().addTask(taskName, taskDescription, taskDeadline, createDate, Status.TO_DO, project.getId(), new User(7, "yes", "no"), Priority.Low);
        loadTaskList();
    }
}

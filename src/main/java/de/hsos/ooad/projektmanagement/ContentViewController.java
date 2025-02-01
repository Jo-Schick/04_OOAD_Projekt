package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ContentViewController {

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final Manager manager = Manager.getInstance();
    @FXML
    public Label taskCount;
    @FXML
    public Label inProgressCount;
    @FXML
    public Label doneCount;
    public Label workers;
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

    public void initialize() {
        if (project != null) {
            projectName.setText(project.getName());
            projectDescription.setText(project.getDescription());

            dateAdded.setText(project.getCreateDate().format(dateFormatter));
            deadline.setText(project.getDeadline().format(dateFormatter));

            List<String> workerNames = new ArrayList<>();
            for (Integer i : project.getAssignedUsers()) {
                workerNames.add(manager.getUser(i).getName());
            }

            workers.setText(String.join(", ", workerNames));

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

    public void createTask(String taskName, String taskDescription, LocalDate taskDeadline, List<Integer> userIds) {
        if (taskName == null || taskName.isEmpty() || taskDescription == null || taskDescription.isEmpty() || taskDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        LocalDate createDate = LocalDate.now();
        int taskId = manager.addTask(taskName, taskDescription, taskDeadline, createDate, Status.TO_DO, project.getId(), manager.getCurrentUser(), Priority.Low);
        for (Integer userId : userIds) {
            manager.assignTask(taskId, userId);
        }
        loadTaskList();
    }
}

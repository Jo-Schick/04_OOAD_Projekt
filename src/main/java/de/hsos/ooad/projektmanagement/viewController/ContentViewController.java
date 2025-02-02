package de.hsos.ooad.projektmanagement.viewController;

import de.hsos.ooad.projektmanagement.manager.Manager;
import de.hsos.ooad.projektmanagement.model.Priority;
import de.hsos.ooad.projektmanagement.model.Project;
import de.hsos.ooad.projektmanagement.model.Status;
import de.hsos.ooad.projektmanagement.model.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.SnapshotParameters;
import javafx.scene.control.Label;
import javafx.scene.image.WritableImage;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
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
    private int _taskCount;
    private int _inProgressCount;
    private int _doneCount;
    @FXML
    private Label taskCount;
    @FXML
    private Label inProgressCount;
    @FXML
    private Label doneCount;
    @FXML
    private Label workers;
    private Project activeProject;
    @FXML
    private VBox taskToDoList;
    @FXML
    private VBox taskInProgressList;
    @FXML
    private VBox taskDoneList;
    @FXML
    private Label dateAdded;
    @FXML
    private Label deadline;
    @FXML
    private Label author;
    @FXML
    private Label projectDescription;

    public void initialize() {
        if (activeProject != null) {
            projectDescription.setText(activeProject.getDescription());

            dateAdded.setText(activeProject.getCreateDate().format(dateFormatter));
            deadline.setText(activeProject.getDeadline().format(dateFormatter));
            author.setText(activeProject.getAuthor().getName());

            List<String> workerNames = new ArrayList<>();
            for (Integer i : activeProject.getAssignedUsers()) {
                workerNames.add(manager.getUser(i).getName());
            }

            workers.setText(String.join(", ", workerNames));

            setupDragAndDrop();
            updateTaskList();
        }
    }

    private void setupDragAndDrop() {
        setupDropTarget(taskToDoList, Status.TO_DO);
        setupDropTarget(taskInProgressList, Status.WORK_IN_PROGRESS);
        setupDropTarget(taskDoneList, Status.DONE);
    }

    private void setupDropTarget(VBox targetList, Status status) {
        targetList.setOnDragOver(event -> {
            if (event.getGestureSource() != targetList && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
                targetList.getParent().setStyle("-fx-background-color: #d0e0ff;");
            }
            event.consume();
        });

        targetList.setOnDragExited(event -> {
            targetList.getParent().setStyle("");
            event.consume();
        });

        targetList.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            if (db.hasString()) {
                int taskId = Integer.parseInt(db.getString());
                Task task = manager.getTask(taskId);
                if (task != null && task.getStatus() != status) {
                    manager.changeTaskStatus(taskId, status);
                    updateTaskList();
                    event.setDropCompleted(true);
                } else {
                    event.setDropCompleted(false);
                }
            } else {
                event.setDropCompleted(false);
            }
            event.consume();
        });
    }

    private void setupDragSource(Parent taskRoot, int taskId) {
        taskRoot.setOnDragDetected(event -> {
            Dragboard db = taskRoot.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(String.valueOf(taskId));
            db.setContent(content);

            SnapshotParameters snapshotParameters = new SnapshotParameters();
            snapshotParameters.setFill(Color.TRANSPARENT);
            WritableImage dragImage = taskRoot.snapshot(snapshotParameters, null);
            db.setDragView(dragImage);


            taskRoot.setOpacity(0.5);
            event.consume();
        });

        taskRoot.setOnDragDone(event -> {
            taskRoot.setOpacity(1.0);
            event.consume();
        });
    }

    private void updateTaskList() {
        _taskCount = 0;
        _inProgressCount = 0;
        _doneCount = 0;

        taskToDoList.getChildren().clear();
        taskInProgressList.getChildren().clear();
        taskDoneList.getChildren().clear();

        for (int taskId : activeProject.getTasks()) {
            loadTaskView(taskId);
        }
        taskCount.setText(String.valueOf(_taskCount));
        inProgressCount.setText(String.valueOf(_inProgressCount));
        doneCount.setText(String.valueOf(_doneCount));
    }

    private void loadTaskView(int taskId) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/task_view.fxml"));
            Parent taskRoot = loader.load();

            TaskViewController taskViewController = loader.getController();
            taskViewController.setTask(taskId);
            setupDragSource(taskRoot, taskId);

            Task task = Manager.getInstance().getTask(taskId);
            switch (task.getStatus()) {
                case TO_DO:
                    addToStatusList(taskToDoList, taskRoot);
                    _taskCount++;
                    break;
                case WORK_IN_PROGRESS:
                    addToStatusList(taskInProgressList, taskRoot);
                    _taskCount++;
                    _inProgressCount++;
                    break;
                case DONE:
                    addToStatusList(taskDoneList, taskRoot);
                    _taskCount++;
                    _doneCount++;
                    break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void addToStatusList(VBox statusList, Parent taskRoot) {
        statusList.getChildren().add(taskRoot);
    }

    public void setActiveProject(int projectId) {
        this.activeProject = manager.getProject(projectId);
        initialize();
    }

    public void showAddOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_task_overlay.fxml"));
            Parent root = loader.load();

            AddTaskOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);
            overlayController.setProject(activeProject);

            overlayController.setOnSaveCallback(this::createTask);

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Neue Aufgabe hinzufügen");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void createTask(String taskName, String taskDescription, LocalDate taskDeadline, Priority priority, List<Integer> userIds) {
        if (taskName == null || taskName.isEmpty() || taskDescription == null || taskDescription.isEmpty() || taskDeadline == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        LocalDate createDate = LocalDate.now();
        int taskId = manager.addTask(taskName, taskDescription, taskDeadline, createDate, Status.TO_DO, activeProject.getId(), manager.getCurrentUser(), priority);
        for (Integer userId : userIds) {
            manager.assignTask(taskId, userId);
        }
        updateTaskList();
    }
}

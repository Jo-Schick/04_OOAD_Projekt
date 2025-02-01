package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class TaskViewController {
    private Task task;

    private final Manager manager = Manager.getInstance();

    @FXML
    private VBox taskView;

    @FXML
    private Label taskTitle;

    @FXML
    private Label taskPrio;

    @FXML
    private Label taskParticipant;

    @FXML
    private Label taskDateAdded;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    //TODO: kleines "i" in der unteren rechten Ecke um description beim hovern nicht immer zu haben
    public void initialize() {
        updateTaskView();
    }

    private void setTaskParticipants() {
        List<String> participantsNames = new ArrayList<>();
        for (Integer i : task.getAssignedUsers()) {
            participantsNames.add(manager.getUser(i).getName());
        }

        taskParticipant.setText(String.join(", ", participantsNames));
    }

    private void setTaskPrio() {
        switch (task.getPriority()) {
            case Low:
                taskPrio.setText("Low");
                taskPrio.getStyleClass().clear();
                taskPrio.getStyleClass().add("prio-low");
                break;
            case Medium:
                taskPrio.setText("Medium");
                taskPrio.getStyleClass().clear();
                taskPrio.getStyleClass().add("prio-medium");
                break;
            case High:
                taskPrio.setText("High");
                taskPrio.getStyleClass().clear();
                taskPrio.getStyleClass().add("prio-high");
                break;
            default:
                //something went wrong TODO
        }
    }

    public void setTask(int taskId) {
        this.task = manager.getTask(taskId);
        updateTaskView();
    }

    public void updateTaskView() {
        if (task != null) {
            taskTitle.setText(task.getTitle());
            setTaskPrio();
            setTaskParticipants();
            taskDateAdded.setText(task.getCreateDate().format(dateFormatter));
            setContextMenu();
            setTaskTooltip();
        }
    }

    private void setContextMenu() {
        ContextMenu contextMenu = new ContextMenu();
        MenuItem edit_menuItem = new MenuItem("Edit");
        edit_menuItem.setOnAction(e -> showEditOverlay());
        contextMenu.getItems().add(edit_menuItem);

        //https://stackoverflow.com/questions/48654408/how-do-i-set-a-context-menu-around-a-whole-object  probably not needed?
        taskView.setOnContextMenuRequested(e ->
                contextMenu.show(taskView.getScene().getWindow(), e.getScreenX(), e.getScreenY()));
    }

    private void setTaskTooltip() {
        if (task.getDescription() == null || task.getDescription().isEmpty()) {
            return;
        }

        Tooltip tooltip = new Tooltip(task.getDescription());
        tooltip.setShowDelay(javafx.util.Duration.millis(200));
        tooltip.setWrapText(true);
        tooltip.setMaxWidth(300);

        Tooltip.install(taskView, tooltip);
    }

    public void showEditOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_task_overlay.fxml"));
            Parent root = loader.load();

            AddTaskOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);

            overlayController.setOnSaveCallback(this::editTask);

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Edit Task");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void editTask(String taskName, String taskDescription, LocalDate taskDate) {
        if (taskName == null || taskName.isEmpty() ||
                taskDescription == null || taskDescription.isEmpty() ||
                taskDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        task.setTitle(taskName);
        task.setDescription(taskDescription);
        taskTitle.setText(taskName);
        setTaskTooltip();
    }
}

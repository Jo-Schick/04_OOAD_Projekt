package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class TaskViewController {
    private Task task;

    @FXML
    private Label taskTitle;

    @FXML
    private Label taskPrio;

    @FXML
    private Label taskParticipant;

    @FXML
    private Label taskDateAdded;

    public TaskViewController() {}
    private void initialize() {
        if (task != null) {
            taskTitle.setText(task.getTitle());
            taskPrio.setText("not yet implemented"); //TODO
            taskPrio.setStyle(".prio-low");
            taskParticipant.setText("not yet implemented");//TODO
            taskDateAdded.setText(task.getCreateDate().toString());
        }
    }
    public void setTask(int taskId) {
        this.task = Manager.getInstance().getTask(taskId);
        initialize();
    }
}

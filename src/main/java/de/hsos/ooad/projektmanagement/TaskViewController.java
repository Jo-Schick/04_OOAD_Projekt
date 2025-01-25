package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class TaskViewController {
    //TODO Drag and Drop
    private Task task;

    @FXML
    private Label taskTitle;

    @FXML
    private Label taskPrio;

    @FXML
    private Label taskParticipant;

    @FXML
    private Label taskDateAdded;

    public void setTask(Task task) {
        this.task = task;
    }
}

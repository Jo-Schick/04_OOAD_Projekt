package de.hsos.ooad.projektmanagement;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.LocalDate;

public class AddTaskOverlayController {

    @FXML
    private TextField taskNameField;

    @FXML
    private TextArea taskDescriptionField;

    @FXML
    private DatePicker taskDatePicker;

    private Stage stage;
    private OnSaveCallback onSaveCallback;

    public interface OnSaveCallback {
        void onSave(String taskName, String taskDescription, LocalDate taskDate);
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    //TODO: Add priority selection and participants
    @FXML
    private void saveTask() {
        String taskName = taskNameField.getText();
        String taskDescription = taskDescriptionField.getText();
        LocalDate taskDate = taskDatePicker.getValue();

        if (taskName.isEmpty() || taskDescription.isEmpty() || taskDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        if (onSaveCallback != null) {
            onSaveCallback.onSave(taskName, taskDescription, taskDate);
        }

        if (stage != null) {
            stage.close();
        }
    }
}

package de.hsos.ooad.projektmanagement;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.LocalDate;

public class AddProjectOverlayController {

    @FXML
    private TextField projectNameField;

    @FXML
    private TextArea projectDescriptionField;

    @FXML
    private DatePicker projectDatePicker;

    private Stage stage;
    private OnSaveCallback onSaveCallback;

    public interface OnSaveCallback {
        void onSave(String projectName, String projectDescription, LocalDate projectDate);
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    private void saveProject() {
        String projectName = projectNameField.getText();
        String projectDescription = projectDescriptionField.getText();
        LocalDate projectDate = projectDatePicker.getValue();

        if (projectName.isEmpty() || projectDescription.isEmpty() || projectDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        if (onSaveCallback != null) {
            onSaveCallback.onSave(projectName, projectDescription, projectDate);
        }

        if (stage != null) {
            stage.close();
        }
    }
}

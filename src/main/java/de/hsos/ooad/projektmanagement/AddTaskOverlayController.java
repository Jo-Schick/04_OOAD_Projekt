package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AddTaskOverlayController {

    @FXML
    private TextField taskNameField;

    @FXML
    private TextArea taskDescriptionField;

    @FXML
    private DatePicker taskDatePicker;

    private Stage stage;
    private OnSaveCallback onSaveCallback;

    private final Manager manager = Manager.getInstance();

    @FXML
    private VBox userListVBox;

    private List<CheckBox> userCheckboxes = new ArrayList<>();

    public interface OnSaveCallback {
        void onSave(String projectName, String projectDescription, LocalDate projectDate, List<Integer> userIds);
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    public void initialize() {
        loadUsers();
    }

    private void loadUsers() {
        userListVBox.getChildren().clear();
        userCheckboxes.clear();

        Map<Integer, String> users = manager.getAllUsers();
        System.out.println("Lade Benutzer: " + users);

        if (users.isEmpty()) {
            System.out.println("Keine Benutzer gefunden!");
        }

        users.forEach((id, name) -> {
            if (!name.equals(manager.getCurrentUser().getName())) {
                CheckBox checkBox = new CheckBox(name);
                checkBox.setUserData(id);
                userCheckboxes.add(checkBox);
                userListVBox.getChildren().add(checkBox);
            }
        });

        userListVBox.requestLayout();
    }


    @FXML
    private void saveProject() {
        String taskName = taskNameField.getText();
        String taskDescription = taskDescriptionField.getText();
        LocalDate taskDate = taskDatePicker.getValue();

        if (taskName.isEmpty() || taskDescription.isEmpty() || taskDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        List<Integer> selectedUserIds = new ArrayList<>();
        for (CheckBox checkBox : userCheckboxes) {
            if (checkBox.isSelected()) {
                selectedUserIds.add((Integer) checkBox.getUserData());
            }
        }

        if (onSaveCallback != null) {
            onSaveCallback.onSave(taskName, taskDescription, taskDate, selectedUserIds);
        }

        if (stage != null) {
            stage.close();
        }
    }

    @FXML
    private void closeOverlay() {
        if (stage != null) {
            stage.close();
        }
    }
}

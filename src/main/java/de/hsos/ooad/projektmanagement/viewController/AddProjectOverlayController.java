package de.hsos.ooad.projektmanagement.viewController;

import de.hsos.ooad.projektmanagement.manager.Manager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AddProjectOverlayController {

    @FXML
    private TextField projectNameField;

    @FXML
    private TextArea projectDescriptionField;

    @FXML
    private DatePicker projectDeadlinePicker;

    @FXML
    private VBox userListVBox;

    private Stage stage;
    private OnSaveCallback onSaveCallback;
    private final Manager manager = Manager.getInstance();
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

    public void setProjectData(String projectName, String projectDescription, LocalDate projectDeadline, Set<Integer> userIds) {
        projectNameField.setText(projectName);
        projectDescriptionField.setText(projectDescription);
        projectDeadlinePicker.setValue(projectDeadline);

        for (CheckBox checkBox : userCheckboxes) {
            checkBox.setSelected(userIds.contains(checkBox.getUserData()));
        }
    }


    @FXML
    private void closeOverlay() {
        if (stage != null) {
            stage.close();
        }
    }

    @FXML
    private void saveProject() {
        String projectName = projectNameField.getText();
        String projectDescription = projectDescriptionField.getText();
        LocalDate projectDate = projectDeadlinePicker.getValue();

        if (projectName.isEmpty() || projectDescription.isEmpty() || projectDate == null) {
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
            onSaveCallback.onSave(projectName, projectDescription, projectDate, selectedUserIds);
        }

        if (stage != null) {
            stage.close();
        }
    }
}

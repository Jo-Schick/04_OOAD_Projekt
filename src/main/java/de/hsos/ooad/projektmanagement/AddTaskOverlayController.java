package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Priority;
import de.hsos.ooad.projektmanagement.tasks.Project;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AddTaskOverlayController {

    @FXML
    private TextField taskNameField;

    @FXML
    private TextArea taskDescriptionField;

    @FXML
    private DatePicker taskDeadlinePicker;

    @FXML
    private ComboBox<Priority> priorityComboBox;
    private Stage stage;
    private OnSaveCallback onSaveCallback;

    private final Manager manager = Manager.getInstance();

    @FXML
    private VBox userListVBox;

    private Project activeProject;

    private List<CheckBox> userCheckboxes = new ArrayList<>();

    public interface OnSaveCallback {
        void onSave(String projectName, String projectDescription, LocalDate projectDate, Priority priority, List<Integer> userIds);
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    public void initialize() {
        loadPriorities();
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
            if (!name.equals(manager.getCurrentUser().getName()) && activeProject.getAssignedUsers().contains(id)) {
                CheckBox checkBox = new CheckBox(name);
                checkBox.setUserData(id);
                userCheckboxes.add(checkBox);
                userListVBox.getChildren().add(checkBox);
            }
        });

        userListVBox.requestLayout();
    }

    private void loadPriorities() {
        priorityComboBox.getItems().setAll(Priority.values());
        priorityComboBox.setValue(Priority.Low);
    }

    public void setProject(Project project) {
        this.activeProject = project;
        loadUsers();
    }

    public void setTaskData(String taskName, String taskDescription, LocalDate taskDeadline, Set<Integer> userIds) {
        taskNameField.setText(taskName);
        taskDescriptionField.setText(taskDescription);
        taskDeadlinePicker.setValue(taskDeadline);

        for (CheckBox checkBox : userCheckboxes) {
            checkBox.setSelected(userIds.contains(checkBox.getUserData()));
        }
    }

    @FXML
    private void saveProject() {
        String taskName = taskNameField.getText();
        String taskDescription = taskDescriptionField.getText();
        LocalDate taskDate = taskDeadlinePicker.getValue();
        Priority priority = priorityComboBox.getValue();

        if (taskName.isEmpty() || taskDescription.isEmpty() || taskDate == null || priority == null) {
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
            onSaveCallback.onSave(taskName, taskDescription, taskDate, priority, selectedUserIds);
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

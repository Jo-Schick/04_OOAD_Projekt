package de.hsos.ooad.projektmanagement.viewController;

import de.hsos.ooad.projektmanagement.manager.Manager;
import de.hsos.ooad.projektmanagement.model.Priority;
import de.hsos.ooad.projektmanagement.model.Project;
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
    private VBox priorityVBox;
    private final ToggleGroup priorityToggleGroup = new ToggleGroup();
    private final List<RadioButton> priorityButtons = new ArrayList<>();
    private Stage stage;
    private OnSaveCallback onSaveCallback;

    private final Manager manager = Manager.getInstance();

    @FXML
    private VBox userListVBox;

    private Project activeProject;

    private final List<CheckBox> userCheckboxes = new ArrayList<>();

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
        priorityVBox.getChildren().clear();
        priorityButtons.clear();

        for (Priority priority : Priority.values()) {
            RadioButton button = new RadioButton(priority.name());
            button.setToggleGroup(priorityToggleGroup);
            button.setUserData(priority);
            priorityVBox.getChildren().add(button);
            priorityButtons.add(button);
        }

        if (!priorityButtons.isEmpty()) {
            priorityButtons.get(0).setSelected(true);
        }
    }

    public void setProject(Project project) {
        this.activeProject = project;
        loadUsers();
    }

    public void setTaskData(String taskName, String taskDescription, LocalDate taskDeadline, Set<Integer> userIds, Priority priority) {
        taskNameField.setText(taskName);
        taskDescriptionField.setText(taskDescription);
        taskDeadlinePicker.setValue(taskDeadline);

        for (RadioButton button : priorityButtons) {
            if (button.getUserData() == priority) {
                button.setSelected(true);
                break;
            }
        }

        for (CheckBox checkBox : userCheckboxes) {
            checkBox.setSelected(userIds.contains(checkBox.getUserData()));
        }
    }


    @FXML
    private void saveProject() {
        String taskName = taskNameField.getText();
        String taskDescription = taskDescriptionField.getText();
        LocalDate taskDate = taskDeadlinePicker.getValue();

        if (taskName.isEmpty() || taskDescription.isEmpty() || taskDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        RadioButton selectedRadio = (RadioButton) priorityToggleGroup.getSelectedToggle();
        Priority priority = selectedRadio != null ? (Priority) selectedRadio.getUserData() : null;

        if (priority == null) {
            System.out.println("Bitte eine Priorität auswählen!");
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

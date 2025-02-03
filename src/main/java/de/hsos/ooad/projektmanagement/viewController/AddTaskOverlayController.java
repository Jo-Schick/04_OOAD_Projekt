/**
 * Der AddTaskOverlayController verwaltet das Overlay-Fenster zur Erstellung oder Bearbeitung einer Aufgabe.
 *
 * Verantwortlich: Jonas Schick
 * Mitwirkend: Leon Vetterick, Marvin Runge
 */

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

    @FXML
    private VBox userListVBox;

    private final ToggleGroup priorityToggleGroup = new ToggleGroup();
    private final List<RadioButton> priorityButtons = new ArrayList<>();
    private final List<CheckBox> userCheckboxes = new ArrayList<>();

    private Stage stage;
    private OnSaveCallback onSaveCallback;
    private final Manager manager = Manager.getInstance();
    private Project activeProject;

    /**
     * Schnittstelle zur Definition eines Callbacks, der beim Speichern einer Aufgabe ausgeführt wird.
     */
    public interface OnSaveCallback {
        /**
         * Wird aufgerufen, wenn eine Aufgabe gespeichert wird.
         *
         * @param taskName        Der Name der Aufgabe.
         * @param taskDescription Die Beschreibung der Aufgabe.
         * @param taskDate        Das Fälligkeitsdatum der Aufgabe.
         * @param priority        Die Priorität der Aufgabe.
         * @param userIds         Die Liste der Benutzer-IDs, die der Aufgabe zugewiesen werden.
         */
        void onSave(String taskName, String taskDescription, LocalDate taskDate, Priority priority, List<Integer> userIds);
    }

    /**
     * Setzt das aktuelle Stage-Objekt für das Overlay-Fenster.
     *
     * @param stage Das JavaFX-Stage-Objekt des Fensters.
     */
    public void setStage(Stage stage) {
        this.stage = stage;
    }

    /**
     * Setzt den Callback, der beim Speichern einer Aufgabe aufgerufen wird.
     *
     * @param onSaveCallback Die Callback-Funktion für das Speichern.
     */
    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    /**
     * Wird aufgerufen, wenn das Overlay geladen wird.
     * Initialisiert die Prioritätsauswahl.
     */
    @FXML
    public void initialize() {
        loadPriorities();
    }

    /**
     * Lädt die Liste der Benutzer, die Teil des Projekts sind, und zeigt sie im UI an.
     * Benutzer, die bereits Teil des Projekts sind, werden vorausgewählt.
     */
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

    /**
     * Lädt die Prioritätsoptionen und fügt sie der UI hinzu.
     */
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

    /**
     * Setzt das aktuelle Projekt, um die Benutzerliste zu filtern.
     *
     * @param project Das aktuelle Projekt.
     */
    public void setProject(Project project) {
        this.activeProject = project;
        loadUsers();
    }

    /**
     * Setzt die Aufgabendaten im UI, wenn eine bestehende Aufgabe bearbeitet wird.
     *
     * @param taskName        Der Name der Aufgabe.
     * @param taskDescription Die Beschreibung der Aufgabe.
     * @param taskDeadline    Das Fälligkeitsdatum der Aufgabe.
     * @param userIds         Die Liste der Benutzer-IDs, die der Aufgabe zugewiesen sind.
     * @param priority        Die Priorität der Aufgabe.
     */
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

    /**
     * Speichert die Aufgabe mit den angegebenen Werten.
     * Falls nicht alle Felder ausgefüllt sind, wird eine Fehlermeldung ausgegeben.
     */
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

        closeOverlay();
    }

    /**
     * Schließt das Overlay-Fenster.
     */
    @FXML
    private void closeOverlay() {
        if (stage != null) {
            stage.close();
        }
    }
}

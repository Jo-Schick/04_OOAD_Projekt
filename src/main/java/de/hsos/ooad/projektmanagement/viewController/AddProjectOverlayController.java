/**
 * Der AddProjectOverlayController verwaltet das Overlay-Fenster zur Erstellung oder Bearbeitung eines Projekts.
 *
 * Verantwortlich: Jonas Schick
 * Mitwirkend: Leon Vetterick, Marvin Runge
 */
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

    /**
     * Schnittstelle zur Definition eines Callbacks, der beim Speichern eines Projekts ausgeführt wird.
     */
    public interface OnSaveCallback {
        /**
         * Wird aufgerufen, wenn ein Projekt gespeichert wird.
         *
         * @param projectName        Der Name des Projekts.
         * @param projectDescription Die Beschreibung des Projekts.
         * @param projectDate        Das Enddatum des Projekts.
         * @param userIds            Die Liste der Benutzer-IDs, die dem Projekt zugewiesen werden.
         */
        void onSave(String projectName, String projectDescription, LocalDate projectDate, List<Integer> userIds);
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
     * Setzt den Callback, der beim Speichern eines Projekts aufgerufen wird.
     *
     * @param onSaveCallback Die Callback-Funktion für das Speichern.
     */
    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    /**
     * Wird aufgerufen, wenn das Overlay geladen wird.
     * Initialisiert die Benutzerliste.
     */
    @FXML
    public void initialize() {
        loadUsers();
    }

    /**
     * Lädt die Benutzerliste und zeigt sie im UI an.
     * Benutzer, die bereits im Projekt enthalten sind, werden vorausgewählt.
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
            if (!name.equals(manager.getCurrentUser().getName())) {
                CheckBox checkBox = new CheckBox(name);
                checkBox.setUserData(id);
                userCheckboxes.add(checkBox);
                userListVBox.getChildren().add(checkBox);
            }
        });

        userListVBox.requestLayout();
    }

    /**
     * Setzt die Projektdaten im UI, wenn ein bestehendes Projekt bearbeitet wird.
     *
     * @param projectName        Der Name des Projekts.
     * @param projectDescription Die Beschreibung des Projekts.
     * @param projectDeadline    Das Enddatum des Projekts.
     * @param userIds            Die Liste der Benutzer-IDs, die bereits Teil des Projekts sind.
     */
    public void setProjectData(String projectName, String projectDescription, LocalDate projectDeadline, Set<Integer> userIds) {
        projectNameField.setText(projectName);
        projectDescriptionField.setText(projectDescription);
        projectDeadlinePicker.setValue(projectDeadline);

        for (CheckBox checkBox : userCheckboxes) {
            checkBox.setSelected(userIds.contains(checkBox.getUserData()));
        }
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

    /**
     * Speichert das Projekt mit den angegebenen Werten.
     * Falls nicht alle Felder ausgefüllt sind, wird eine Fehlermeldung ausgegeben.
     */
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

        closeOverlay();
    }
}

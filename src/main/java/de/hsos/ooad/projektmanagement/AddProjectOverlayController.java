package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AddProjectOverlayController {

    @FXML
    private TextField projectNameField;

    @FXML
    private TextArea projectDescriptionField;

    @FXML
    private DatePicker projectDatePicker;

    @FXML
    private VBox userListVBox;

    private Stage stage;
    private OnSaveCallback onSaveCallback;
    private final Manager manager = Manager.getInstance();
    private List<CheckBox> userCheckboxes = new ArrayList<>();

    private String currentUser;

    public void setCurrentUser(String currentUser) {
        this.currentUser = currentUser;
    }

    public interface OnSaveCallback {
        void onSave(String projectName, String projectDescription, LocalDate projectDate, List<Integer> userIds);
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setOnSaveCallback(OnSaveCallback onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    /**
     * Automatisch aufgerufen, wenn die FXML geladen wird.
     */
    @FXML
    public void initialize() {
        loadUsers();
    }

    /**
     * Lädt alle Benutzer aus dem Manager und zeigt sie mit Checkboxes an.
     * Der eigene Benutzer wird nicht angezeigt.
     */
    private void loadUsers() {
        userListVBox.getChildren().clear();
        userCheckboxes.clear(); // Sicherstellen, dass die Liste geleert wird

        Map<Integer, String> users = manager.getAllUsers();
        System.out.println("Lade Benutzer: " + users); // Debug-Ausgabe

        if (users.isEmpty()) {
            System.out.println("Keine Benutzer gefunden!");
        }

        users.forEach((id, name) -> {
            if (!name.equals(currentUser)) { // Aktuellen Benutzer ausblenden
                CheckBox checkBox = new CheckBox(name);
                checkBox.setUserData(id);
                userCheckboxes.add(checkBox);
                userListVBox.getChildren().add(checkBox);
            }
        });

        userListVBox.requestLayout(); // UI-Refresh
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
        LocalDate projectDate = projectDatePicker.getValue();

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

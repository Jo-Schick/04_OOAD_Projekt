/**
 * Der TaskViewController verwaltet die Anzeige und Bearbeitung von Aufgaben innerhalb eines Projekts.
 * Er ermöglicht das Anzeigen von Details, das Bearbeiten von Aufgaben sowie das Setzen von Prioritäten und Teilnehmern.
 *
 * Verantwortlich: Leon Vetterick
 * Mitwirkend: Jonas Schick, Marvin Runge
 */

package de.hsos.ooad.projektmanagement.viewController;

import de.hsos.ooad.projektmanagement.manager.Manager;
import de.hsos.ooad.projektmanagement.model.Priority;
import de.hsos.ooad.projektmanagement.model.Task;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TaskViewController {
    private Task task;

    private final Manager manager = Manager.getInstance();

    @FXML
    private VBox taskView;

    @FXML
    private Label taskTitle;

    @FXML
    private Label taskPrio;

    @FXML
    private Label taskAuthor;

    @FXML
    private Label taskParticipant;

    @FXML
    private Label taskDeadline;

    @FXML
    private Label taskDescription;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Initialisiert die UI und lädt die aktuellen Task-Daten.
     */
    public void initialize() {
        updateTaskView();
    }

    /**
     * Lädt die Teilnehmer der Aufgabe und setzt sie im UI.
     */
    private void setTaskParticipants() {
        List<String> participantsNames = new ArrayList<>();
        for (Integer i : task.getAssignedUsers()) {
            participantsNames.add(manager.getUser(i).getName());
        }
        taskParticipant.setText(String.join(", ", participantsNames));
    }

    /**
     * Setzt die Priorität der Aufgabe im UI basierend auf ihrem Status.
     */
    private void setTaskPrio() {
        switch (task.getPriority()) {
            case Low:
                taskPrio.setText("Low");
                taskPrio.getStyleClass().clear();
                taskPrio.getStyleClass().add("prio-low");
                break;
            case Medium:
                taskPrio.setText("Medium");
                taskPrio.getStyleClass().clear();
                taskPrio.getStyleClass().add("prio-medium");
                break;
            case High:
                taskPrio.setText("High");
                taskPrio.getStyleClass().clear();
                taskPrio.getStyleClass().add("prio-high");
                break;
        }
    }

    /**
     * Setzt eine Aufgabe zur Anzeige.
     *
     * @param taskId Die ID der zu ladenden Aufgabe.
     */
    public void setTask(int taskId) {
        this.task = manager.getTask(taskId);
        updateTaskView();
    }

    /**
     * Aktualisiert die Anzeige der Aufgabe mit ihren aktuellen Werten.
     */
    public void updateTaskView() {
        if (task != null) {
            taskTitle.setText(task.getTitle());
            setTaskPrio();
            taskAuthor.setText(task.getAuthor().getName());
            setTaskParticipants();
            taskDeadline.setText(task.getCreateDate().format(dateFormatter));
            setContextMenu();
            setTaskTooltip();
            setDoubleClickListener();
        }
    }

    /**
     * Fügt einen Doppelklick-Listener hinzu, um die Aufgabe direkt zu bearbeiten.
     */
    public void setDoubleClickListener() {
        taskView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                showEditOverlay();
            }
        });
    }

    /**
     * Erstellt ein Kontextmenü für die Aufgabe, das eine Bearbeitungsoption bietet.
     */
    private void setContextMenu() {
        ContextMenu contextMenu = new ContextMenu();
        MenuItem edit_menuItem = new MenuItem("Aufgabe bearbeiten");
        edit_menuItem.setOnAction(e -> showEditOverlay());
        contextMenu.getItems().add(edit_menuItem);

        taskView.setOnContextMenuRequested(e ->
                contextMenu.show(taskView.getScene().getWindow(), e.getScreenX(), e.getScreenY()));
    }

    /**
     * Erstellt ein Tooltip für die Aufgabenbeschreibung, falls vorhanden.
     */
    private void setTaskTooltip() {
        if (task.getDescription() == null || task.getDescription().isEmpty()) {
            return;
        }

        Tooltip tooltip = new Tooltip(task.getDescription());
        tooltip.setShowDelay(javafx.util.Duration.millis(200));
        tooltip.setWrapText(true);
        tooltip.setMaxWidth(300);

        Tooltip.install(taskDescription, tooltip);
    }

    /**
     * Öffnet ein Overlay zur Bearbeitung der aktuellen Aufgabe.
     */
    public void showEditOverlay() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_task_overlay.fxml"));
            Parent root = loader.load();

            AddTaskOverlayController overlayController = loader.getController();

            Stage overlayStage = new Stage();
            overlayController.setStage(overlayStage);

            overlayController.setOnSaveCallback(this::editTask);

            overlayController.setTaskData(task.getTitle(), task.getDescription(), task.getDeadline(), task.getAssignedUsers(), task.getPriority());

            overlayStage.initModality(Modality.APPLICATION_MODAL);
            overlayStage.setTitle("Aufgabe bearbeiten");

            Scene scene = new Scene(root);
            overlayStage.setScene(scene);

            overlayStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Bearbeitet eine Aufgabe mit den neuen Daten aus dem Overlay.
     *
     * @param taskName        Neuer Name der Aufgabe.
     * @param taskDescription Neue Beschreibung der Aufgabe.
     * @param taskDate        Neues Fälligkeitsdatum.
     * @param priority        Neue Priorität.
     * @param userIds         Neue Liste der Benutzer, die der Aufgabe zugewiesen sind.
     */
    public void editTask(String taskName, String taskDescription, LocalDate taskDate, Priority priority, List<Integer> userIds) {
        if (taskName == null || taskName.isEmpty() ||
                taskDescription == null || taskDescription.isEmpty() ||
                taskDate == null) {
            System.out.println("Bitte alle Felder ausfüllen!");
            return;
        }

        task.setTitle(taskName);
        task.setDescription(taskDescription);
        task.setDeadline(taskDate);
        task.setPriority(priority);

        // Entfernt Benutzer, die nicht mehr zugewiesen sind
        List<Integer> currentUsers = new ArrayList<>(task.getAssignedUsers());
        for (Integer userId : currentUsers) {
            if (!userIds.contains(userId)) {
                manager.unassignTask(task.getId(), userId);
            }
        }

        // Fügt neue Benutzer zur Aufgabe hinzu
        for (Integer userId : userIds) {
            if (!currentUsers.contains(userId)) {
                manager.assignTask(task.getId(), userId);
            }
        }

        updateTaskView();
    }
}

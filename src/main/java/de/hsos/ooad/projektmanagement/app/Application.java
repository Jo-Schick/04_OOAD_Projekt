package de.hsos.ooad.projektmanagement.app;
import de.hsos.ooad.projektmanagement.manager.Manager;
/**
 * Verantwortlich: Jonas Schick
 * Mitwirkend: Marvin Runge
 */

import de.hsos.ooad.projektmanagement.model.Priority;
import de.hsos.ooad.projektmanagement.model.Status;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.time.LocalDate;

public class Application extends javafx.application.Application {

    private final Manager manager = Manager.getInstance();

    @Override
    public void start(Stage primaryStage) throws Exception {
        initializeDummyData();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/app_view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        primaryStage.setTitle("Projektmanagement");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void initializeDummyData() {
        manager.addUser("Marvin", "marvin.runge@hs-osnabrueck.de");
        manager.addUser("Leon", "leon.vetterick@hs-osnabrueck.de");
        manager.addUser("Lia", "lia.siegbert@hs-osnabrueck.de");
        manager.addUser("Jonas", "jonas.schick@hs-osnabrueck.de");

        manager.addProject("Projekt 1", "Das ist das Dummy-Projekt 1", LocalDate.of(2025, 10, 5), LocalDate.now(), manager.getUser(0));
        manager.addProject("Projekt 2", "Das ist das Dummy-Projekt 1", LocalDate.of(2025, 10, 5), LocalDate.now(), manager.getUser(0));

        manager.assignProject(0, 2);
        manager.assignProject(0, 3);

        manager.addTask("Mach fertig", "Test", LocalDate.of(2025, 10, 5), LocalDate.of(2012, 1, 25), Status.TO_DO, 0, manager.getUser(0), Priority.Low);
        manager.addTask("Neue Aufgabe", "Test", LocalDate.of(2025, 10, 5), LocalDate.of(2025, 1, 25), Status.TO_DO, 0, manager.getUser(0), Priority.Low);
        manager.addTask("Noch eine", "Test", LocalDate.of(2025, 10, 5), LocalDate.of(2024, 1, 25), Status.DONE, 0, manager.getUser(0), Priority.High);
        manager.addTask("Mach fertig", "Test", LocalDate.of(2025, 10, 5), LocalDate.of(2035, 1, 25), Status.TO_DO, 0, manager.getUser(0), Priority.Medium);
        manager.addTask("Neue Aufgabe", "Test", LocalDate.of(2025, 10, 5), LocalDate.of(2010, 1, 25), Status.WORK_IN_PROGRESS, 0, manager.getUser(0), Priority.High);

        manager.assignTask(0, 2);
        manager.assignTask(1, 3);
        manager.assignTask(2, 1);
        manager.assignTask(3, 2);
        manager.assignTask(4, 3);
    }

    public static void main(String[] args) {
        launch(args);
    }

}

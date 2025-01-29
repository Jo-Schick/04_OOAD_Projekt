package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Date;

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

        manager.addProject("Projekt 1", "", new Date(2025, 10, 5), new Date(2025, 1, 25), new Color(1, 1, 1, 1));
        manager.addProject("Projekt 2", "", new Date(2025, 10, 5), new Date(2025, 1, 25), new Color(1, 1, 1, 1));

        manager.addTask("Mach fertig", "Test", new Date(2025, 10, 5), new Date(2012, 1, 25), Status.TO_DO, 0, manager.getUser(0), Priority.Low);
        manager.addTask("Neue Aufgabe", "Test", new Date(2025, 10, 5), new Date(2025, 1, 25), Status.TO_DO, 0, manager.getUser(0), Priority.Low);
        manager.addTask("Noch eine", "Test", new Date(2025, 10, 5), new Date(2024, 1, 25), Status.DONE, 0, manager.getUser(0), Priority.High);
        manager.addTask("Mach fertig", "Test", new Date(2025, 10, 5), new Date(2035, 1, 25), Status.TO_DO, 0, manager.getUser(0), Priority.Medium);
        manager.addTask("Neue Aufgabe", "Test", new Date(2025, 10, 5), new Date(2010, 1, 25), Status.WORK_IN_PROGRESS, 0, manager.getUser(0), Priority.High);

        manager.assignTask(manager.getTask(1).getId(), manager.getUser(2).getId());
        manager.assignTask(manager.getTask(2).getId(), manager.getUser(3).getId());
        manager.assignTask(manager.getTask(3).getId(), manager.getUser(1).getId());
        manager.assignTask(manager.getTask(4).getId(), manager.getUser(2).getId());
        manager.assignTask(manager.getTask(5).getId(), manager.getUser(3).getId());
    }

    public static void main(String[] args) {
        launch(args);
    }

}

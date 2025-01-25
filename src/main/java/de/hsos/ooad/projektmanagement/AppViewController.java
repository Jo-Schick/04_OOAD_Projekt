package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Project;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class AppViewController {
    //TODO Funktionen den UI-Elementen zuordnen
    //TODO Drag and Drop
    @FXML
    private VBox projectList;

    public void initialize() {

        // For each durch Liste von Projekten
        Manager manager = Manager.getInstance();

        Label label1 = new Label("Projekt 1");
        label1.getStyleClass().add("active-project");
        Label label2 = new Label("Projekt 2");
        Label label3 = new Label("Projekt 3");
        projectList.getChildren().addAll(label1, label2, label3);
    }
}

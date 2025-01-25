package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Project;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ContentViewController {

    private Project project;

    @FXML
    private Label projectName;

    public void initialize() {
        // Vermeide NullPointerException, falls das Projekt noch nicht gesetzt ist
        if (project != null) {
            projectName.setText(project.getName());
        }
    }

    public void setProject(int projectId) {
        // Hole das Projekt basierend auf der ID und setze es
        this.project = Manager.getInstance().getProject(projectId);
        projectName.setText(project.getName());
    }
}

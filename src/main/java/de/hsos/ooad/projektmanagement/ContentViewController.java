package de.hsos.ooad.projektmanagement;

import de.hsos.ooad.projektmanagement.tasks.Manager;
import de.hsos.ooad.projektmanagement.tasks.Project;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ContentViewController {

    private Project project;

    @FXML
    private Label projectName;

    @FXML
    private Label dateAdded;

    @FXML
    private Label deadline;

    public void initialize() {if (project != null) {
            projectName.setText(project.getName());
            dateAdded.setText(project.getCreateDate().toString());
            deadline.setText(project.getDeadline().toString());
        }
    }

    public void setProject(int projectId) {
        this.project = Manager.getInstance().getProject(projectId);
        initialize();
    }
}

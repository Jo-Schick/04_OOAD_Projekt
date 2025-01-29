package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class ProjectController implements Controller<Project> {
    private Map<Integer, Project> projects = new HashMap<>();
    private int counter = 0;

    public ProjectController() {}

    public int getCounter(){
        return counter;
    }

    public void add(Project project) {
        projects.put(project.getId(), project);
        counter++;
    }

    public void remove(int id) {
        projects.remove(id);
    }

    public Project get(int id) {
        return projects.get(id);
    }

    public HashSet<Integer> getTasksIDs(int projectId) {
        return projects.get(projectId).getTasks();
    }

    public void addTask(int projectId, int taskId) {
       projects.get(projectId).addTask(taskId);

    }

    public void changeProject(int taskId, int newProjectId, int oldProjectId) {
        projects.get(oldProjectId).removeTask(taskId);
        projects.get(newProjectId).addTask(taskId);
    }

    public Map<Integer, String> getAllProjects() {
        Map<Integer, String> map = new HashMap<>();
        for (Project project : projects.values()) {
            map.put(project.getId(), project.getName());
        }
        return map;
    }

}

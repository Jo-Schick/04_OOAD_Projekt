package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class ProjectController {
    private Map<Integer, Project> projects = new HashMap<>();
    private int counter = 0;

    public ProjectController() {}

    public void addProject(String name, String description, Date deadline, Date createDate, Color color) {
        projects.put(counter, new Project(counter, name, description, deadline, createDate, color));
        counter++;
    }

    public void removeProject(int id) {
        projects.remove(id);
    }

    public void setProject(int id) {
        Project project = projects.get(id);
    }

    public Project getProject(int id) {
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

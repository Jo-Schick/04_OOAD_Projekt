package de.hsos.ooad.projektmanagement.tasks;

import java.util.HashMap;
import java.util.Map;

public class User {
    private int id;
    private String name;
    private String email;
    private final Map<Integer, Task> assignedTasks = new HashMap<Integer, Task>();
    private final Map<Integer, Project> assignedProjects = new HashMap<Integer, Project>();

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void assignTask(Task task) {
        assignedTasks.put(task.getId(), task);
    }

    public void unassignTask(Task task) {
        assignedTasks.remove(task.getId());
    }

    public void assignProject(Project project) {
        assignedProjects.put(project.getId(), project);
    }

    public void unassignProject(Project project) {
        assignedProjects.remove(project.getId());
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

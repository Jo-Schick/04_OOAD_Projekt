package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.util.Date;
import java.util.HashSet;

public class Project {
    private int id;
    private String name;
    private String description;
    private Date deadline;
    private Date createDate;
    private Color color;     // TO_DO show color in frontend Task
    private HashSet<Integer> tasks = new HashSet<>();

    public Project(int id, String name, String description, Date deadline, Date createDate, Color color) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.deadline = deadline;
        this.createDate = createDate;
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void addTask(int id) {
        tasks.add(id);
    }

    public void removeTask(int id) {
        tasks.remove(id);
    }

    public HashSet<Integer> getTasks() {
        return tasks;
    }
    public Date getCreateDate() {
        return createDate;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }
}

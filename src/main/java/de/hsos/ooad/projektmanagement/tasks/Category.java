package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.util.HashSet;

public class Category {
    private int id;
    private String name;
    private Color color;     // TO_DO show color in frontend Task
    private HashSet<Integer> tasks = new HashSet<>();

    public Category(int id, String name, Color color) {
        this.id = id;
        this.name = name;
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
}

package de.hsos.ooad.projektmanagement.tasks;

import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class CategoryController {
    private Map<Integer, Category> categories = new HashMap<>();
    private int counter = 0;

    public CategoryController() {}

    public void addCategory(String name, Color color) {
        categories.put(counter, new Category(counter, name, color));
        counter++;
    }

    public void removeCategory(int id) {
        categories.remove(id);
    }

    public void getCategory(int id) {
        Category category = categories.get(id);
    }

    public HashSet<Integer> getTasksIDs(int categoryId) {
        return categories.get(categoryId).getTasks();
    }

    public void addTask(int categoryId, int taskId) {
       categories.get(categoryId).addTask(taskId);
    }

    public void changeCategory(int taskId, int newCategoryId, int oldCategoryId) {
        categories.get(oldCategoryId).removeTask(taskId);
        categories.get(newCategoryId).addTask(taskId);
    }

}

package tasks;

import javafx.scene.paint.Color;

import java.util.HashMap;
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

}

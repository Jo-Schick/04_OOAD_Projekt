package tasks;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Manager {
    private ArrayList<Category> categories = new ArrayList<>();
    private TaskController tc = new TaskController();
    private Map<Integer, User> users = new HashMap<>();

    public Manager() {}

    public void addCategory(Category category) {
        categories.add(category);
    }

    public void changeCategory(Task task, Category category) {
        tc.changeCategory(task.getId(), category);
    }

    public void removeCategory(Category category) {
        categories.remove(category);
    }

    public void addTask(Task task) {
        tc.addTask(task);
    }

    public void removeTask(int id) {
        tc.removeTask(id);
    }

   public void createUser(User user) {
        users.put(user.getId(), user);
   }

   public void removeUser(int id) {
        users.remove(id);
   }

   public void assignTask(Task task, User user) {
        user.assignTask(task);
        //haha
   }
}

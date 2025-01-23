package de.hsos.ooad.projektmanagement.tasks;

import java.util.HashMap;
import java.util.Map;

public class UserController {
    private Map<Integer, User> users = new HashMap<>();
    private int counter = 0;

    public UserController() {}

    public void addUser(String name, String email) {
        users.put(counter, new User(counter, name, email));
        counter++;
    }

    public void removeUser(int id) {
        users.remove(id);
    }

    public User getUser(int id) {
        return users.get(id);
    }
}

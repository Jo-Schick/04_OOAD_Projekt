package de.hsos.ooad.projektmanagement.tasks;

import java.util.HashMap;
import java.util.Map;

public class UserController implements Controller<User> {
    private Map<Integer, User> users = new HashMap<>();
    private int counter = 0;

    public UserController() {}

    public int getCounter() {
        return counter;
    }

    public void add(User user) {
        users.put(user.getId(), user);
        counter++;
    }

    public void remove(int id) {
        users.remove(id);
    }

    public User get(int id) {
        return users.get(id);
    }
}

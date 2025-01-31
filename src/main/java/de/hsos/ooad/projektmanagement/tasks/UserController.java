package de.hsos.ooad.projektmanagement.tasks;

import java.util.HashMap;
import java.util.Map;

public class UserController implements Controller<User> {
    private Map<Integer, User> users = new HashMap<>();
    private int counter = 0;

    /**
     * @return gibt counter zurück, benutzt um die id bei erstellung eines Users zu bestimmen
     */
    public int getCounter() {
        return counter;
    }

    /**
     * @param user User der hinzugefügt werden soll
     */
    public void add(User user) {
        users.put(user.getId(), user);
        counter++;
    }

    /**
     * @param id id des zu löschenden Users
     */
    public void remove(int id) {
        users.remove(id);
    }

    /**
     * @param id id des Users
     * @return gesuchter User
     */
    public User get(int id) {
        return users.get(id);
    }
}

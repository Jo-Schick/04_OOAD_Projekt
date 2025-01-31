package de.hsos.ooad.projektmanagement.tasks;

import java.util.HashMap;
import java.util.Map;

public class User {
    private int id;
    private String name;
    private String email;

    /**
     * @param id id des Users
     * @param name Name des Users
     * @param email Email des Users
     */
    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    /**
     * @return id des Users
     */
    public int getId() {
        return id;
    }

    /**
     * @return Name des Users
     */
    public String getName() {
        return name;
    }

    /**
     * @param name neuer Name des Users
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return EMail des Users
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email neue EMail des Users
     */
    public void setEmail(String email) {
        this.email = email;
    }
}

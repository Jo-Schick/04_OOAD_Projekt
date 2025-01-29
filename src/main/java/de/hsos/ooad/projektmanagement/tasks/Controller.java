package de.hsos.ooad.projektmanagement.tasks;

public interface Controller<T> {
    public void add(T o);
    public void remove(int id);
    public T get(int id);
}

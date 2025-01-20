package tasks;

import java.util.Date;

public class Task {
    private int id;
    private String title;
    private String description;
    private Date deadline;
    private Date createDate;
    private Status status;
    private int categoryID;
    private User author;

    public Task(int id, String title, String description, Date deadline, Date createDate, Status status, int categoryId, User author) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.createDate = createDate;
        this.status = status;
        this.categoryID = categoryID;
        this.author = author;
    }


    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Date getDeadline() {
        return deadline;
    }

    public void setDeadline(Date deadline) {
        this.deadline = deadline;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public User getAuthor() {
        return author;
    }
}

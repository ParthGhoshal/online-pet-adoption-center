package com.pawsconnect.model;

/** An adoption application made by a user for a pet. */
public class Application {
    private int id;
    private int userId;
    private int petId;
    private String message;
    private String status; // Pending / Approved / Rejected

    // extra fields only used for showing on the pages
    private String petName;
    private String userName;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getPetId() { return petId; }
    public void setPetId(int petId) { this.petId = petId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
}

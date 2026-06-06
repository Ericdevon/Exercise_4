package src.com.monitor.domain;

import java.util.UUID;

public class User {
    private UUID id;
    private String name;
    private String email;
    private String phoneNumber;

    // Default constructor
    public User() {
        this.id = UUID.randomUUID();
    }

    // Overloaded constructor to quickly set fields
    public User(String name, String email, String phoneNumber) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getters and Setters
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
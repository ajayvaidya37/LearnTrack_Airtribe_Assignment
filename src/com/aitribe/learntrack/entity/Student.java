package com.aitribe.learntrack.entity;

public class Student extends Person {
    private String email;
    private String batch;
    private boolean active;

    public Student() {
        super();
    }

    public Student(String email, String batch, boolean active) {
        this.email = email;
        this.batch = batch;
        this.active = active;
    }

    public Student(int id, String firstName, String lastName, String email, String batch, boolean active) {
        super(id, firstName, lastName,email);
        this.email = email;
        this.batch = batch;
        this.active = active;
    }
    public Student(int id, String firstName, String lastName, String batch, boolean active){
        super(id,firstName,lastName);
        this.batch = batch;
        this.active = active;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName(){
        String baseDisplayName = super.getDisplayName();
        return baseDisplayName + String.format("| Batch: %s | Active %s", this.batch, this.active);
    }

    @Override
    public String toString() {
        return "Student{" +
                "email='" + email + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                ", id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}


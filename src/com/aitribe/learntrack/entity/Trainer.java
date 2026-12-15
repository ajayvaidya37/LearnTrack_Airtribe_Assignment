package com.aitribe.learntrack.entity;

import java.util.List;

public class Trainer extends Person{
    private List<Course> courseList;

    public Trainer() {
    }

    public Trainer(int id, String firstName, String lastName, List<Course> courseList) {
        super(id, firstName, lastName);
        this.courseList = courseList;
    }

    public Trainer(int id, String firstName, String lastName, String email, List<Course> courseList) {
        super(id, firstName, lastName, email);
        this.courseList = courseList;
    }

}

package com.aitribe.learntrack.util;

public class IdGenerator {
    public static int studentIdCounter = 0;
    public static int courseIdCounter = 0;
    public static int enrollmentIdCounter = 0;

    public static int getNextStudentId(){
        studentIdCounter++;
        return studentIdCounter;
    }

    public static int getNextCourseId(){
        courseIdCounter++;
        return courseIdCounter;
    }

    public static int getNextEnrollmentId(){
        enrollmentIdCounter++;
        return  enrollmentIdCounter;
    }
}

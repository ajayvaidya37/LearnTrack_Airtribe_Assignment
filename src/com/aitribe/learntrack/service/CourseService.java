package com.aitribe.learntrack.service;

import com.aitribe.learntrack.entity.Course;
import com.aitribe.learntrack.exception.EntityNotFoundException;
import com.aitribe.learntrack.exception.InvalidInputException;
import com.aitribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private final List<Course> courseList = new ArrayList<>();

    private static  CourseService instance;

    private CourseService(){

    }

    public String addCourse(String courseName, String description, String durationInWeeks){
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id,courseName,description,durationInWeeks,true);
        courseList.add(course);
        return "Course added successfully with id: " + id;
    }

    public void displayALlCourses(){
        System.out.println("Displaying all courses:");
        for (Course c: courseList){
            System.out.println("Id: " + c.getId());
            System.out.println("Course Name: " + c.getCourseName());
            System.out.println("Course Description: "+c.getDescription());
            System.out.println("Duration In Weeks: "+  c.getDurationInWeeks());
            System.out.println("Active Status: " + c.isActive());
        }
    }

    public Course getCourseById(int id){
        try {
            if (courseList.get(id -1) != null){
                return courseList.get(id -1);
            }
        } catch (IndexOutOfBoundsException e){
            throw new EntityNotFoundException("No course found with id: "+ id);
        }
        return null;
    }

    public String activateDeactivateCourse(int courseId, boolean activeStatus){
        try {
            if (courseList.get(courseId - 1) == null){
                return "No course with id : "+ courseId + " found!";
            }
            Course course = courseList.get(courseId -1 );
            course.setActive(activeStatus);
            if (activeStatus){
                return  "Course with id: "+ courseId + " is successfully activated";
            } else {
                return "Course with id: "+ courseId + " is successfully deactivated";
            }
        } catch(IndexOutOfBoundsException e){
            throw new EntityNotFoundException("No course found with id: "+ courseId);
        }
    }

    public static CourseService getInstance(){
        if (instance == null){
            synchronized (CourseService.class){
                if(instance == null){
                    instance = new CourseService();
                }
            }
        }
        return instance;
    }

}

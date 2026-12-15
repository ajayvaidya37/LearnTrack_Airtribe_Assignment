package com.aitribe.learntrack.service;

import com.aitribe.learntrack.entity.Course;
import com.aitribe.learntrack.entity.CourseStatus;
import com.aitribe.learntrack.entity.Enrollment;
import com.aitribe.learntrack.entity.Student;
import com.aitribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentService {

    private final StudentService studentService = StudentService.getInstance();
    private final CourseService courseService = CourseService.getInstance();
    private final List<Enrollment> enrollmentList = new ArrayList<>();

    private static EnrollmentService instance;

    private EnrollmentService(){

    }

    public String enrollStudent(int studentId, int courseId, LocalDate enrollmentDate){
        int enrollmentId = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(enrollmentId,studentId,courseId,enrollmentDate, CourseStatus.ACTIVE);
        enrollmentList.add(enrollment);
        return "Enrollment of student with id: "+ studentId
                + " to the course with course id: " + courseId + " is successful!";
    }

    public void viewEnrollmentsForAStudent(int studentId){
        List<Enrollment> enrollmentsForTheStudent = enrollmentList.stream().filter(e -> e.getStudentId() == studentId).collect(Collectors.toList());
        Student currentStudent =  studentService.getStudentById(studentId);
        System.out.println("Displaying Enrollments of Student with id "+ currentStudent.getId() + "Name: " + currentStudent.getFirstName()
        + " " + currentStudent.getLastName());
        for (Enrollment e: enrollmentsForTheStudent){
            System.out.println("CourseId: "+ e.getCourseId());
            Course course = courseService.getCourseById(e.getCourseId());
            System.out.println("CourseName: "+ course.getCourseName());
            System.out.println("Enrollment Status: " + e.getStatus());
            System.out.println("==============");
        }
    }

    public String markEnrollments(int studentId, int courseId, CourseStatus courseStatus){
        List<Enrollment> enrollments = enrollmentList.stream().
                filter(e -> e.getCourseId() == courseId && e.getStudentId() == studentId).toList();

        Enrollment e = enrollments.getFirst();
        e.setStatus(courseStatus);
        return "Enrollment with studentId : " + studentId +
                " and courseId: "+ courseId + "with courseStatus "+ courseStatus;
    }

    public static EnrollmentService getInstance(){
        if (instance == null){
            synchronized (StudentService.class){
                if(instance == null){
                    instance = new EnrollmentService();
                }
            }
        }
        return instance;
    }

}

package com.aitribe.learntrack.ui;

import com.aitribe.learntrack.entity.CourseStatus;
import com.aitribe.learntrack.entity.Student;
import com.aitribe.learntrack.exception.EntityNotFoundException;
import com.aitribe.learntrack.exception.InvalidInputException;
import com.aitribe.learntrack.service.CourseService;
import com.aitribe.learntrack.service.EnrollmentService;
import com.aitribe.learntrack.service.StudentService;
import com.aitribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final StudentService studentService = StudentService.getInstance();
    private static final CourseService courseService = CourseService.getInstance();
    private static final EnrollmentService enrollmentService = EnrollmentService.getInstance();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\n ----- LearnTrack -------");
            System.out.println("1. Add a student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Deactivate a student");
            System.out.println("5. Add a course");
            System.out.println("6. View all courses");
            System.out.println("7. Activate/Deactivate a course");
            System.out.println("8. Enroll a student in a course");
            System.out.println("9. View enrollments for a student");
            System.out.println("10. Mark enrollment as completed/cancelled");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            try{
                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice < 0 || choice > 10) {
                    System.out.println("Invalid choice, try again.");
                }
                switch (choice) {
                    case 1:
                        System.out.println("Enter First Name: ");
                        String firstName = scanner.nextLine();
                        System.out.println("Enter Last Name: ");
                        String lastName = scanner.nextLine();
                        System.out.println("Enter Email: ");
                        String email = scanner.nextLine();
                        if (!InputValidator.isValidEmail(email)){
                            throw new InvalidInputException("Invalid Email!");
                        }
                        System.out.println("Enter Batch");
                        String batch = scanner.nextLine();
                        String result = studentService.addStudent(firstName,lastName,email,batch);
                        System.out.println(result);
                        break;
                    case 2:
                        studentService.listStudentList();
                        break;
                    case 3:
                        System.out.println("Enter Student Id: ");
                        int studentId = scanner.nextInt();
                        Student student = studentService.getStudentById(studentId);
                        if (student == null){
                            throw new EntityNotFoundException("Student doesn't exists in the records!");
                        }
                        System.out.println("Student First Name: "+student.getFirstName());
                        System.out.println("Student Last Name: "+student.getLastName());
                        System.out.println("Student Email ID: "+student.getEmail());
                        System.out.println("Student Batch: "+student.getBatch());
                        System.out.println("Student Active Status: "+ student.isActive());
                        break;
                    case 4:
                        System.out.println("Enter Student Id: ");
                        int studentIdToDeactivate = scanner.nextInt();
                        String resultOfDeactivateService = studentService.deactivateStudent(studentIdToDeactivate);
                        System.out.println(resultOfDeactivateService);
                        break;
                    case 5:
                        System.out.println("Enter Course Name");
                        String courseName = scanner.nextLine();
                        System.out.println("Enter Course Description");
                        String desc = scanner.nextLine();
                        System.out.println("Enter Duration In Weeks: ");
                        String duration = scanner.nextLine();
                        String resultOfAddCourse = courseService.addCourse(courseName,desc,duration);
                        System.out.println(resultOfAddCourse);
                        break;
                    case 6:
                        courseService.displayALlCourses();
                        break;
                    case 7:
                        System.out.println("Enter course id: ");
                        int courseId = scanner.nextInt();
                        System.out.println("Do you want activate or deactivate a course. Enter true for activation or false for deactivation");
                        boolean activeStatus = scanner.nextBoolean();
                        String resultOfActivateDeactiveCourse = courseService.activateDeactivateCourse(courseId,activeStatus);
                        System.out.println(resultOfActivateDeactiveCourse);
                        break;
                    case 8:
                        System.out.println("Enter student Id: ");
                        int studentIdForEnrollment = scanner.nextInt();
                        System.out.println("Enter course Id: ");
                        int courseIdForEnrollment =scanner.nextInt();
                        String addEnrollmentResult = enrollmentService.enrollStudent(studentIdForEnrollment,courseIdForEnrollment, LocalDate.now());
                        System.out.println(addEnrollmentResult);
                        break;
                    case 9:
                        System.out.println("Enter student Id: ");
                        int studentIdToViewEnrollments = scanner.nextInt();
                        enrollmentService.viewEnrollmentsForAStudent(studentIdToViewEnrollments);
                        break;
                    case 10:
                        System.out.println("Enter student id: ");
                        int markEnrollmentStudentId = scanner.nextInt();
                        System.out.println("Enter course id: ");
                        int markEnrollmentCourseId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Type the enrollment status to update: " +
                                "You can use only from ACTIVE, COMPLETED, CANCELLED");
                        String status = scanner.nextLine().trim().toUpperCase();
                        CourseStatus courseStatus = CourseStatus.valueOf(status);
                        String markEnrollmentResult = enrollmentService.markEnrollments(markEnrollmentStudentId,markEnrollmentCourseId,courseStatus);
                        System.out.println(markEnrollmentResult);
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                }
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e){
                System.out.println(e.getLocalizedMessage());
            }
            catch (InputMismatchException e){
                System.out.println("Input Mismatched Detected!");
                scanner.next();
            }
        } while (choice != 0);
    }
}
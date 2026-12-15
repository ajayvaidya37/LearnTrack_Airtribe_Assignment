package com.aitribe.learntrack.service;

import com.aitribe.learntrack.entity.Student;
import com.aitribe.learntrack.exception.EntityNotFoundException;
import com.aitribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {


    private static final List<Student> studentList = new ArrayList<>();

    private static  StudentService instance;

    private StudentService(){

    }

    public String addStudent(String firstName, String lastName, String email, String batch){
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id,firstName,lastName,email,batch,true);
        studentList.add(student);
        return "Student added successfully with id: " + id;
    }

    public String addStudent(String firstName, String lastName, String batch){
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id,firstName,lastName,batch,true);
        studentList.add(student);
        return "Student added successfully with id: " + id;
    }

    public String removeStudent(int id){
        Student student  = studentList.get(id -1);
        studentList.remove(student);
        return "Student removed successfully. The updated StudentList " + studentList;
    }

    public String updateStudent(int id, String updatedName, String updatedLastName, String updatedEmail,
                                String updatedBatch){
        Student student  = studentList.get(id -1);
        student.setFirstName(updatedName);
        student.setLastName(updatedLastName);
        student.setEmail(updatedEmail);
        student.setBatch(updatedBatch);
        return "Student with id "+ id + " successfully updated";
    }

    public String updateStudent(int id, String updatedName, String updatedLastName, String updatedBatch){
        Student student  = studentList.get(id -1);
        student.setFirstName(updatedName);
        student.setLastName(updatedLastName);
        student.setBatch(updatedBatch);
        return "Student with id "+ id + " successfully updated";
    }



    public void listStudentList(){
        System.out.println("Displaying all the students");
        for (Student student: studentList){
            System.out.println("Id: " + student.getId());
            System.out.println("FirstName: " + student.getFirstName());
            System.out.println("LastName: " + student.getLastName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Active Status: " + student.isActive());

        }
    }

    public Student getStudentById(int id){
        try {
            if (studentList.get(id -1 ) != null){
                return studentList.get(id -1);
            }
        } catch (IndexOutOfBoundsException e){
            throw new EntityNotFoundException("Invalid Id!");
        }
        return null;
    }

    public String deactivateStudent(int id){
        try {
            if (studentList.get(id -1) == null){
                return "No Student with id: " + id  + " found!";
            }
        } catch (IndexOutOfBoundsException e) {
            throw new EntityNotFoundException("Invalid id!");
        }
        Student student = studentList.get(id -1);
        student.setActive(false);
        return "Student with id: "+ id + " is deactivated successfully!";

    }

    public static StudentService getInstance(){
        if (instance == null){
            synchronized (StudentService.class){
                if(instance == null){
                    instance = new StudentService();
                }
            }
        }
        return instance;
    }
}

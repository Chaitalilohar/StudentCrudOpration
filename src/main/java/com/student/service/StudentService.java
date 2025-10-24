package com.student.service;

import java.util.List;
import com.student.dao.StudentDao;
import com.student.entity.Student;

public class StudentService {

    private StudentDao dao = new StudentDao();

    // Create
    public void addStudent(String name, int age, double marks) {
        Student st = new Student(name, age, marks);
        dao.saveStudent(st);
        System.out.println("Student Added Successfully!");
    }

    // Update
    public void updateStudentMarks(int id, double marks) {
        dao.updateStudent(id, marks);
        System.out.println("Student Marks Updated Successfully!");
    }

    // Delete
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
        System.out.println("Student Deleted Successfully!");
    }

    // Read (By ID)
    public void getStudentById(int id) {
        Student s = dao.getStudentById(id);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // Projection: Average Marks
    public void showAverageMarks() {
        Double avg = dao.getAvgMarks();
        System.out.println("Average Marks: " + avg);
    }

    // Projection: Count Students
    public void showStudentCount() {
        Long count = dao.getCountStudent();
        System.out.println("Total Students: " + count);
    }

    // Projection: List by Descending Marks
    public void showStudentsDescByMarks() {
        List<Student> list = dao.getStudentListDescByMarks();
        System.out.println("Students Sorted by Marks (Descending):");
        list.forEach(System.out::println);
    }

    // Display all students
    public void showAllStudents() {
        List<Student> list = dao.getAllStudents();
        System.out.println("All Students:");
        list.forEach(System.out::println);
    }
}

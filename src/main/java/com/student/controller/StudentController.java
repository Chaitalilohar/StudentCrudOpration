package com.student.controller;

import java.util.Scanner;
import com.student.service.StudentService;

public class StudentController {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {
            System.out.println("\n==== Student Management Menu ====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student Marks");
            System.out.println("3. Delete Student");
            System.out.println("4. Get Student By ID");
            System.out.println("5. Get Average Marks");
            System.out.println("6. Get Student Count");
            System.out.println("7. Get Students Descending by Marks");
            System.out.println("8. Display All Students");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    service.addStudent(name, age, marks);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();
                    service.updateStudentMarks(id, newMarks);
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int did = sc.nextInt();
                    service.deleteStudent(did);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int gid = sc.nextInt();
                    service.getStudentById(gid);
                    break;

                case 5:
                    service.showAverageMarks();
                    break;

                case 6:
                    service.showStudentCount();
                    break;

                case 7:
                    service.showStudentsDescByMarks();
                    break;

                case 8:
                    service.showAllStudents();
                    break;

                case 9:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice! Try again.");
            }
        }
    }
}

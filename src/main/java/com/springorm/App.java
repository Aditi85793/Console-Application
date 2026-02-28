package com.springorm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springorm.Dao.StudentDao;
import com.springorm.entities.Student;

public class App {

    public static void main(String[] args) throws Exception {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        StudentDao studentDao =
                context.getBean("studentDao", StudentDao.class);

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        while (true) {

            System.out.println("PRESS 1 for add new student");
            System.out.println("PRESS 2 for display all students");
            System.out.println("PRESS 3 for get detail of single student");
            System.out.println("PRESS 4 for delete student");
            System.out.println("PRESS 5 for update student");
            System.out.println("PRESS 6 for exit");

            int choice = 0;
            try {
                choice = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("Enter Student ID:");
                    int id = Integer.parseInt(br.readLine());

                    System.out.println("Enter Student Name:");
                    String name = br.readLine();

                    System.out.println("Enter Student City:");
                    String city = br.readLine();

                    Student student = new Student(id, name, city);
                    studentDao.insert(student);
                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    List<Student> students = studentDao.getAllStudents();
                    for (Student s : students) {
                        System.out.println("ID: " + s.getStudentId());
                        System.out.println("Name: " + s.getStudentName());
                        System.out.println("City: " + s.getStudentCity());
                        System.out.println("---------------------------");
                    }
                    break;

                case 3:
                    System.out.println("Enter Student ID:");
                    int studentId = Integer.parseInt(br.readLine());
                    Student s = studentDao.getStudent(studentId);
                    System.out.println("ID: " + s.getStudentId());
                    System.out.println("Name: " + s.getStudentName());
                    System.out.println("City: " + s.getStudentCity());
                    break;

                case 4:
                    System.out.println("Enter Student ID to delete:");
                    int deleteId = Integer.parseInt(br.readLine());
                    studentDao.deleteStudent(deleteId);
                    System.out.println("Student Deleted Successfully!");
                    break;

                case 5:
                    System.out.println("Enter Student ID to update:");
                    int updateId = Integer.parseInt(br.readLine());

                    Student updateStudent = studentDao.getStudent(updateId);

                    System.out.println("Enter New Name:");
                    updateStudent.setStudentName(br.readLine());

                    System.out.println("Enter New City:");
                    updateStudent.setStudentCity(br.readLine());

                    studentDao.updateStudent(updateStudent);
                    System.out.println("Student Updated Successfully!");
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
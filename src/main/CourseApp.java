package main;

import java.util.Scanner;

import dao.StudentDAO;
import dao.CourseDAO;
import dao.EnrollmentDAO;
import model.Student;
import model.Course;
import model.Enrollment;

public class CourseApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        EnrollmentDAO enrollDAO = new EnrollmentDAO();

        while(true){

            System.out.println("\n1 Add Student");
            System.out.println("2 View Students");
            System.out.println("3 Add Course");
            System.out.println("4 View Courses");
            System.out.println("5 Enroll Student");
            System.out.println("6 View Enrollments");
            System.out.println("7 Exit");

            int choice=sc.nextInt();

            switch(choice){

            case 1:

                System.out.println("Enter ID");
                int sid=sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Name");
                String name=sc.nextLine();

                System.out.println("Enter Email");
                String email=sc.nextLine();

                studentDAO.addStudent(new Student(sid,name,email));
                break;

            case 2:
                studentDAO.viewStudents();
                break;

            case 3:

                System.out.println("Enter Course ID");
                int cid=sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Title");
                String title=sc.nextLine();

                System.out.println("Enter Duration");
                String duration=sc.nextLine();

                courseDAO.addCourse(new Course(cid,title,duration));
                break;

            case 4:
                courseDAO.viewCourses();
                break;

            case 5:

                System.out.println("Enter Student ID");
                int st=sc.nextInt();

                System.out.println("Enter Course ID");
                int co=sc.nextInt();

                enrollDAO.enrollStudent(new Enrollment(st,co));
                break;

            case 6:
                enrollDAO.viewEnrollments();
                break;

            case 7:
                System.exit(0);
            }

        }

    }
}
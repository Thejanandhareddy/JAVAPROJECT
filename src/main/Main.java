package main;

import dao.AttendanceDAO;
import dao.CourseDAO;
import dao.StudentDAO;
import dao.MarksDAO;

import dashboard.DashboardView;

import modal.AttendanceRecord;
import modal.Course;
import modal.Student;
import modal.Marks;

import service.AttendanceService;
import service.PerformanceService;
import service.MarksService;

import utils.FileFormatException;
import utils.FileReadException;
import utils.InvalidDataException;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

       
        System.out.println("==============================================");
        System.out.println("   WELCOME TO DIGITAL ATTENDANCE DASHBOARD");
        System.out.println("==============================================");

        Scanner scanner = new Scanner(System.in);

        try {
            // Base path for CSV files
            String basePath = System.getProperty("user.dir") + "/data/";

            System.out.println("Current Directory: " + System.getProperty("user.dir"));

            System.out.print("Enter students file name (ex: students.csv): ");
            String studentsFile = basePath + scanner.nextLine().trim();

            System.out.print("Enter courses file name (ex: courses.csv): ");
            String coursesFile = basePath + scanner.nextLine().trim();

            System.out.print("Enter attendance file name (ex: attendance.csv): ");
            String attendanceFile = basePath + scanner.nextLine().trim();

            System.out.print("Enter marks file name (ex: marks.csv): ");
            String marksFile = basePath + scanner.nextLine().trim();

            // DAO layer
            StudentDAO studentDAO = new StudentDAO(studentsFile);
            CourseDAO courseDAO = new CourseDAO(coursesFile);
            AttendanceDAO attendanceDAO = new AttendanceDAO(attendanceFile);
            MarksDAO marksDAO = new MarksDAO(marksFile);

            // Load data
            List<Student> students = studentDAO.loadStudents();
            List<Course> courses = courseDAO.loadCourses();
            List<AttendanceRecord> records = attendanceDAO.loadAttendanceRecords();
            List<Marks> marksList = marksDAO.loadMarks();

            // Service layer
            AttendanceService attendanceService =
                    new AttendanceService(students, courses, records);

            PerformanceService performanceService = new PerformanceService();
            MarksService marksService = new MarksService(marksList);

            // Dashboard
            DashboardView view =
                    new DashboardView(
                            attendanceService,
                            performanceService,
                            marksService,
                            scanner
                    );

            view.showMenuLoop();

        } catch (FileReadException | FileFormatException | InvalidDataException e) {
            System.out.println("\nData Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\nUnexpected Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

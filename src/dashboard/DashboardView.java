package dashboard;

import modal.AttendanceSummary;
import modal.Marks;

import service.AttendanceService;
import service.PerformanceService;
import service.MarksService;

import java.util.List;
import java.util.Scanner;

public class DashboardView {

    private final AttendanceService attendanceService;
    private final PerformanceService performanceService;
    private final MarksService marksService;
    private final Scanner scanner;

    public DashboardView(AttendanceService attendanceService,
                         PerformanceService performanceService,
                         MarksService marksService,
                         Scanner scanner) {

        this.attendanceService = attendanceService;
        this.performanceService = performanceService;
        this.marksService = marksService;
        this.scanner = scanner;
    }

    public void showMenuLoop() {
        int choice = -1;

        while (choice != 0) {
            printHeader();
            printMenu();
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        showAllSummaries();
                        break;
                    case 2:
                        showLowAttendance();
                        break;
                    case 3:
                        showTopAndBottom();
                        break;
                    case 4:
                        searchStudentByNameOrId();
                        break;
                    case 0:
                        System.out.println("\nThank you! Exiting Dashboard...");
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nPlease enter a valid number.");
            }

            if (choice != 0) {
                System.out.println("\nPress ENTER to continue...");
                scanner.nextLine();
            }
        }
    }

    private void printHeader() {
        System.out.println("\n==============================================");
        System.out.println("      DIGITAL ATTENDANCE PERFORMANCE DASHBOARD");
        System.out.println("==============================================");
    }

    private void printMenu() {
        System.out.println("\n1. View All Attendance Summaries");
        System.out.println("2. View Low Attendance (< 75%)");
        System.out.println("3. View Best & Worst Performer + Average");
        System.out.println("4. Search Student by Name or ID (Full Report)");
        System.out.println("0. Exit");
        System.out.println("----------------------------------------------");
    }

    private void showAllSummaries() {
        List<AttendanceSummary> list = attendanceService.getAllSummaries();
        printSummaryTable(list);
    }

    private void showLowAttendance() {
        List<AttendanceSummary> list = attendanceService.getLowAttendance(75.0);
        printSummaryTable(list);
    }

    private void showTopAndBottom() {
        List<AttendanceSummary> list = attendanceService.getAllSummaries();

        AttendanceSummary best = performanceService.findBest(list);
        AttendanceSummary worst = performanceService.findWorst(list);
        double avg = performanceService.computeAveragePercentage(list);

        System.out.println("\n----- Overall Performance -----");

        if (best != null) {
            System.out.printf("Best  : %s (%s) - %.2f%%%n",
                    best.getStudentName(),
                    best.getStudentId(),
                    best.getPercentage());
        }

        if (worst != null) {
            System.out.printf("Worst : %s (%s) - %.2f%%%n",
                    worst.getStudentName(),
                    worst.getStudentId(),
                    worst.getPercentage());
        }

        System.out.printf("Average Attendance: %.2f%%%n", avg);
    }

    // 🔥 FULL REPORT: Attendance + Marks + Rank
    private void searchStudentByNameOrId() {

        System.out.print("\nEnter Student Name or ID: ");
        String input = scanner.nextLine().trim();

        List<AttendanceSummary> list = attendanceService.getAllSummaries();
        boolean found = false;

        System.out.println("\n----- Student Full Performance Report -----");

        for (AttendanceSummary s : list) {

            if (s.getStudentId().equalsIgnoreCase(input)
                    || s.getStudentName().equalsIgnoreCase(input)) {

                found = true;

                double attendance = s.getPercentage();
                String status = (attendance < 75) ? "RISK" : "SAFE";

                Marks m = marksService.getMarks(
                        s.getStudentId(),
                        s.getCourseName()
                );

                String marksDisplay;
                String rankDisplay;

                if (m != null) {
                    marksDisplay = String.valueOf(m.getMarks());
                    rankDisplay = String.valueOf(marksService.getRank(m));
                } else {
                    marksDisplay = "Not Provided";
                    rankDisplay = "Not Available";
                }

                System.out.println(
                        "Student ID   : " + s.getStudentId() +
                        "\nStudent Name : " + s.getStudentName() +
                        "\nSubject      : " + s.getCourseName() +
                        "\nAttendance   : " + String.format("%.2f", attendance) + "%" +
                        "\nStatus       : " + status +
                        "\nMarks        : " + marksDisplay +
                        "\nMarks Rank   : " + rankDisplay
                );
 }
        }

        if (!found) {
            System.out.println("No student found with Name or ID: " + input);
        }
    }

    private void printSummaryTable(List<AttendanceSummary> list) {
        System.out.printf("%-10s %-20s %-10s %-15s %10s%n",
                "Stud-ID", "Student Name", "Course", "Course Name", "Percent");

        for (AttendanceSummary s : list) {
            System.out.printf("%-10s %-20s %-10s %-15s %9.2f%%%n",
                    s.getStudentId(),
                    s.getStudentName(),
                    s.getCourseId(),
                    s.getCourseName(),
                    s.getPercentage());
        }
    }
}

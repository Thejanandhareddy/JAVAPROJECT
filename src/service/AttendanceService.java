package service;

import modal.*;
import utils.InvalidDataException;

import java.util.*;

import modal.AttendanceRecord;
import modal.AttendanceSummary;
import modal.Course;

public class AttendanceService {

    private final List<Student> students;
    private final List<Course> courses;
    private final List<AttendanceRecord> records;
    private final List<AttendanceSummary> summaries;

    public AttendanceService(List<Student> students,
                             List<Course> courses,
                             List<AttendanceRecord> records) throws InvalidDataException {
        this.students = students;
        this.courses = courses;
        this.records = records;
        this.summaries = calculateSummaries();
    }

    private List<AttendanceSummary> calculateSummaries() throws InvalidDataException {
        Map<String, Student> studentMap = new HashMap<>();
        for (Student s : students) {
            studentMap.put(s.getId(), s);
        }

        Map<String, Course> courseMap = new HashMap<>();
        for (Course c : courses) {
            courseMap.put(c.getId(), c);
        }

        List<AttendanceSummary> list = new ArrayList<>();

        for (AttendanceRecord rec : records) {
            if (rec.getTotalClasses() <= 0) {
                throw new InvalidDataException(
                    "Total classes must be > 0 for student " + rec.getStudentId()
                            + " in course " + rec.getCourseId()
                );
            }

            Student s = studentMap.get(rec.getStudentId());
            Course c = courseMap.get(rec.getCourseId());

            if (s == null || c == null) {
                throw new InvalidDataException("Unknown student or course in attendance record.");
            }

            double percentage =
                    (rec.getAttendedClasses() * 100.0) / rec.getTotalClasses();

            AttendanceSummary summary = new AttendanceSummary(
                    s.getId(),
                    s.getName(),
                    c.getId(),
                    c.getName(),
                    percentage
            );
            list.add(summary);
        }

        return list;
    }

    public List<AttendanceSummary> getAllSummaries() {
        return summaries;
    }

    public List<AttendanceSummary> getLowAttendance(double threshold) {
        List<AttendanceSummary> result = new ArrayList<>();
        for (AttendanceSummary s : summaries) {
            if (s.getPercentage() < threshold) {
                result.add(s);
            }
        }
        return result;
    }

    public List<AttendanceSummary> getHighAttendance(double threshold) {
        List<AttendanceSummary> result = new ArrayList<>();
        for (AttendanceSummary s : summaries) {
            if (s.getPercentage() >= threshold) {
                result.add(s);
            }
        }
        return result;
    }
}

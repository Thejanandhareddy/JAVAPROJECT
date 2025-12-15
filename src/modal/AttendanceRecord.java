package modal;

public class AttendanceRecord {
     String studentId;
     String courseId;
     int attendedClasses;
     int totalClasses;

    public AttendanceRecord(String studentId, String courseId, int attendedClasses, int totalClasses) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.attendedClasses = attendedClasses;
        this.totalClasses = totalClasses;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public int getAttendedClasses() {
        return attendedClasses;
    }

    public int getTotalClasses() {
        return totalClasses;
    }
}

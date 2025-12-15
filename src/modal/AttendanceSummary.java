package modal;

public class AttendanceSummary {
     String studentId;
     String studentName;
     String courseId;
     String courseName;
     double percentage;

    public AttendanceSummary(String studentId, String studentName,
                             String courseId, String courseName,
                             double percentage) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseId = courseId;
        this.courseName = courseName;
        this.percentage = percentage;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getPercentage() {
        return percentage;
    }
}

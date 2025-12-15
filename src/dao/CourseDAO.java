package dao;

import modal.Course;
import utils.CSVReader;
import utils.FileReadException;
import utils.FileFormatException;

import java.util.*;

public class CourseDAO {

    private final String filePath;

    public CourseDAO(String filePath) {
        this.filePath = filePath;
    }

    public List<Course> loadCourses() throws FileReadException, FileFormatException {
        List<Course> courses = new ArrayList<>();
        List<String[]> rows = CSVReader.readCSV(filePath);

        for (String[] row : rows) {
            if (row.length != 2) {
                throw new FileFormatException("Invalid course row: " + String.join(",", row));
            }
            String id = row[0].trim();
            String name = row[1].trim();
            courses.add(new Course(id, name));
        }

        return courses;
    }
}

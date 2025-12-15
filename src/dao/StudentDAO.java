package dao;


import modal.Student;
import utils.CSVReader;
import utils.FileReadException;
import utils.FileFormatException;

import java.util.*;

public class StudentDAO {

    private final String filePath;

    public StudentDAO(String filePath) {
        this.filePath = filePath;
    }

    public List<Student> loadStudents() throws FileReadException, FileFormatException {
        List<Student> students = new ArrayList<>();
        List<String[]> rows = CSVReader.readCSV(filePath);

        for (String[] row : rows) {
            if (row.length != 3) {
                throw new FileFormatException("Invalid student row: " + String.join(",", row));
            }
            String id = row[0].trim();
            String name = row[1].trim();
            String dept = row[2].trim();
            students.add(new Student(id, name, dept));
        }

        return students;
    }
}

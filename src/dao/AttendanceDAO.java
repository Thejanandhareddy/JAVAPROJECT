package dao;

import modal.AttendanceRecord;
import utils.CSVReader;
import utils.FileReadException;
import utils.FileFormatException;

import java.util.*;

public class AttendanceDAO {

    private final String filePath;

    public AttendanceDAO(String filePath) {
        this.filePath = filePath;
    }

    public List<AttendanceRecord> loadAttendanceRecords()
            throws FileReadException, FileFormatException {

        List<AttendanceRecord> records = new ArrayList<>();
        List<String[]> rows = CSVReader.readCSV(filePath);

        for (String[] row : rows) {
            if (row.length != 4) {
                throw new FileFormatException("Invalid attendance row: " + String.join(",", row));
            }

            String studentId = row[0].trim();
            String courseId = row[1].trim();
            int attended;
            int total;

            try {
                attended = Integer.parseInt(row[2].trim());
                total = Integer.parseInt(row[3].trim());
            } catch (NumberFormatException e) {
                throw new FileFormatException("Invalid number in attendance row: " + String.join(",", row));
            }

            records.add(new AttendanceRecord(studentId, courseId, attended, total));
        }

        return records;
    }
}

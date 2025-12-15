package dao;

import modal.Marks;
import utils.CSVReader;
import utils.FileFormatException;
import utils.FileReadException;

import java.util.ArrayList;
import java.util.List;

public class MarksDAO{

    private String filePath;

    public MarksDAO(String filePath) {
        this.filePath = filePath;
    }

    public List<Marks> loadMarks()
            throws FileReadException, FileFormatException {

        List<Marks> list = new ArrayList<>();
        List<String[]> rows = CSVReader.readCSV(filePath);

        for (String[] row : rows) {

            if (row.length != 4) {
                throw new FileFormatException("Invalid marks row");
            }

            String studentId = row[0].trim();
            String subject = row[2].trim();
            int marks = Integer.parseInt(row[3].trim());

            list.add(new Marks(studentId, subject, marks));
        }

        return list;
    }
}

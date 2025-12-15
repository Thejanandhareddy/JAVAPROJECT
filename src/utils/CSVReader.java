package utils;

import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<String[]> readCSV(String filePath) throws FileReadException {
        List<String[]> rows = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;                 }
                String[] parts = line.split(",");
                rows.add(parts);
            }
        } catch (IOException e) {
            throw new FileReadException("Unable to read file: " + filePath);
        }

        return rows;
    }
}

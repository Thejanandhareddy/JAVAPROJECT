package service;

import modal.Marks;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MarksService {

    private final List<Marks> marksList;

    public MarksService(List<Marks> marksList) {
        this.marksList = marksList;
    }

    public int getRank(Marks target) {

        List<Marks> sorted = new ArrayList<>(marksList);

        sorted.sort(Comparator.comparingInt(Marks::getMarks).reversed());

        for (int i = 0; i < sorted.size(); i++) {
            Marks m = sorted.get(i);
            if (m.getStudentId().equals(target.getStudentId())
                    && m.getSubject().equals(target.getSubject())) {
                return i + 1;
            }
        }
        return -1;
    }

    public Marks getMarks(String studentId, String subject) {
        for (Marks m : marksList) {
            if (m.getStudentId().equals(studentId)
                    && m.getSubject().equalsIgnoreCase(subject)) {
                return m;
            }
        }
        return null;
    }
}

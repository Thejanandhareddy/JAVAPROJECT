package service;

import modal.AttendanceSummary;

import java.util.*;

public class PerformanceService {

    public AttendanceSummary findBest(List<AttendanceSummary> summaries) {
        if (summaries.isEmpty()) return null;
        AttendanceSummary best = summaries.get(0);
        for (AttendanceSummary s : summaries) {
            if (s.getPercentage() > best.getPercentage()) {
                best = s;
            }
        }
        return best;
    }

    public AttendanceSummary findWorst(List<AttendanceSummary> summaries) {
        if (summaries.isEmpty()) return null;
        AttendanceSummary worst = summaries.get(0);
        for (AttendanceSummary s : summaries) {
            if (s.getPercentage() < worst.getPercentage()) {
                worst = s;
            }
        }
        return worst;
    }

    public double computeAveragePercentage(List<AttendanceSummary> summaries) {
        if (summaries.isEmpty()) return 0.0;
        double sum = 0.0;
        for (AttendanceSummary s : summaries) {
            sum += s.getPercentage();
        }
        return sum / summaries.size();
    }
}

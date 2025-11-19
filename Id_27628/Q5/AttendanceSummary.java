package Id_27628.Q5;

import java.time.LocalDate;

public final class AttendanceSummary extends Entity {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, int totalPresent, int totalAbsent) throws AttendanceDataException {
        super(id);
        setTotalPresent(totalPresent);
        setTotalAbsent(totalAbsent);
        this.reportDate = LocalDate.now();
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public int getTotalPresent() {
        return totalPresent;
    }

    public void setTotalPresent(int totalPresent) throws AttendanceDataException {
        if (totalPresent < 0) {
            throw new AttendanceDataException("Total present cannot be negative");
        }
        this.totalPresent = totalPresent;
    }

    public int getTotalAbsent() {
        return totalAbsent;
    }

    public void setTotalAbsent(int totalAbsent) throws AttendanceDataException {
        if (totalAbsent < 0) {
            throw new AttendanceDataException("Total absent cannot be negative");
        }
        this.totalAbsent = totalAbsent;
    }

    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        if (totalSessions == 0) {
            return 0.0;
        }
        return (double) totalPresent / totalSessions * 100;
    }
}
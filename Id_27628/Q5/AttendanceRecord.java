package Id_27628.Q5;

public class AttendanceRecord {
    private int id;
    private String studentID;
    private int sessionID;
    private String status; // "Present" or "Absent"

    public AttendanceRecord(int id, String studentID, int sessionID, String status) throws AttendanceDataException {
        this.id = id;
        this.studentID = studentID;
        this.sessionID = sessionID;
        setStatus(status);
    }

    public int getId() {
        return id;
    }

    public String getStudentID() {
        return studentID;
    }

    public int getSessionID() {
        return sessionID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) throws AttendanceDataException {
        if (status == null) {
            throw new AttendanceDataException("Status cannot be null");
        }
        String normalized = status.trim();
        if (normalized.equalsIgnoreCase("Present") || normalized.equalsIgnoreCase("Absent")) {
            this.status = normalized;
        } else {
            throw new AttendanceDataException("Status must be 'Present' or 'Absent'");
        }
    }
}

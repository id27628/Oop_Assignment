package Id_27628.Q5;

import java.time.LocalDate;

public class LeaveRequest extends Entity {
    private LocalDate requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, LocalDate requestDate, String reason, boolean approved) throws AttendanceDataException {
        super(id);
        setRequestDate(requestDate);
        setReason(reason);
        setApproved(approved);
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) throws AttendanceDataException {
        if (requestDate == null) {
            throw new AttendanceDataException("Request date cannot be null");
        }
        this.requestDate = requestDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) throws AttendanceDataException {
        if (reason == null || reason.trim().isEmpty()) {
            throw new AttendanceDataException("Reason cannot be empty");
        }
        this.reason = reason.trim();
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) throws AttendanceDataException {
        this.approved = approved;
    }
}

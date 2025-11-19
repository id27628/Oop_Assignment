package Id_27628.Q5;

import java.time.LocalDate;

public class ClassSession extends Entity {
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, LocalDate sessionDate, String topic) throws AttendanceDataException {
        super(id);
        setSessionDate(sessionDate);
        setTopic(topic);
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDate sessionDate) throws AttendanceDataException {
        if (sessionDate == null) {
            throw new AttendanceDataException("Session date cannot be null");
        }
        this.sessionDate = sessionDate;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) throws AttendanceDataException {
        if (topic == null || topic.trim().isEmpty()) {
            throw new AttendanceDataException("Topic cannot be empty");
        }
        this.topic = topic.trim();
    }
}
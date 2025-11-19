package Id_27628.Q5;

import java.util.regex.Pattern;

public class Instructor extends Entity {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, String instructorName, String email, String phone) throws AttendanceDataException {
        super(id);
        setInstructorName(instructorName);
        setEmail(email);
        setPhone(phone);
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) throws AttendanceDataException {
        if (instructorName == null || instructorName.trim().isEmpty()) {
            throw new AttendanceDataException("Instructor name cannot be empty");
        }
        this.instructorName = instructorName.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws AttendanceDataException {
        if (email == null || !isValidEmail(email.trim())) {
            throw new AttendanceDataException("Please enter a valid email");
        }
        this.email = email.trim();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) throws AttendanceDataException {
        if (phone == null || !isValidPhone(phone.trim())) {
            throw new AttendanceDataException("Phone must be exactly 10 digits");
        }
        this.phone = phone.trim();
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                           "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(emailRegex, email);
    }

    private boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }
}

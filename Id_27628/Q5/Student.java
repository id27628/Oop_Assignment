package Id_27628.Q5;

public class Student extends Entity {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, String studentName, String studentID, int age) throws AttendanceDataException {
        super(id);
        setStudentName(studentName);
        setStudentID(studentID);
        setAge(age);
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) throws AttendanceDataException {
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new AttendanceDataException("Student name cannot be empty");
        }
        this.studentName = studentName.trim();
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) throws AttendanceDataException {
        if (studentID == null || studentID.trim().isEmpty()) {
            throw new AttendanceDataException("Student ID cannot be empty");
        }
        this.studentID = studentID.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws AttendanceDataException {
        if (age <= 0) {
            throw new AttendanceDataException("Age must be greater than 0");
        }
        this.age = age;
    }
}

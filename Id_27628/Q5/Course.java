package Id_27628.Q5;

public class Course extends Entity {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, String courseName, String courseCode, int credits) throws AttendanceDataException {
        super(id);
        setCourseName(courseName);
        setCourseCode(courseCode);
        setCredits(credits);
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) throws AttendanceDataException {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new AttendanceDataException("Course name cannot be empty");
        }
        this.courseName = courseName.trim();
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) throws AttendanceDataException {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new AttendanceDataException("Course code cannot be empty");
        }
        this.courseCode = courseCode.trim();
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) throws AttendanceDataException {
        if (credits <= 0) {
            throw new AttendanceDataException("Credits must be greater than 0");
        }
        this.credits = credits;
    }
}

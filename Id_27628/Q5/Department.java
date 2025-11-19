package Id_27628.Q5;

public class Department extends Entity {
    private String departmentName;
    private String departmentHead;

    public Department(int id, String departmentName, String departmentHead) throws AttendanceDataException {
        super(id);
        setDepartmentName(departmentName);
        setDepartmentHead(departmentHead);
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) throws AttendanceDataException {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new AttendanceDataException("Department name cannot be empty");
        }
        this.departmentName = departmentName.trim();
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) throws AttendanceDataException {
        if (departmentHead == null || departmentHead.trim().isEmpty()) {
            throw new AttendanceDataException("Department head cannot be empty");
        }
        this.departmentHead = departmentHead.trim();
    }
}

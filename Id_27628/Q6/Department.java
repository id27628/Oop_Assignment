package Id_27628.Q6;

public class Department extends Entity {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, String deptName, String deptCode, String managerName) throws PayrollDataException {
        super(id);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManagerName(managerName);
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) throws PayrollDataException {
        if (deptName == null || deptName.trim().isEmpty()) {
            throw new PayrollDataException("Department name cannot be empty");
        }
        this.deptName = deptName.trim();
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) throws PayrollDataException {
        if (deptCode == null || deptCode.trim().length() < 3) {
            throw new PayrollDataException("Code must be at least 3 characters");
        }
        this.deptCode = deptCode.trim();
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) throws PayrollDataException {
        if (managerName == null) {
            throw new PayrollDataException("Manager name cannot be null");
        }
        this.managerName = managerName.trim();
    }
}

package Id_27628.Q4;

public class Department extends Entity {
    private String deptName;
    private String deptCode;

    public Department(int id, String deptName, String deptCode) throws ProcurementDataException {
        super(id);
        setDeptName(deptName);
        setDeptCode(deptCode);
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) throws ProcurementDataException {
        if (deptName == null || deptName.trim().isEmpty()) {
            throw new ProcurementDataException("Department name cannot be empty");
        }
        this.deptName = deptName.trim();
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) throws ProcurementDataException {
        if (deptCode == null || !isValidCode(deptCode.trim())) {
            throw new ProcurementDataException("Code must be alphanumeric and at least 3 characters");
        }
        this.deptCode = deptCode.trim();
    }

    private boolean isValidCode(String code) {
        return code.length() >= 3 && code.matches("^[a-zA-Z0-9]+$");
    }
}

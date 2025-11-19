package Id_27628.Q6;

public class Employee extends Entity {
    private String employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, String employeeID, String fullName, String position, 
                   double baseSalary, boolean rssbRegistered) throws PayrollDataException {
        super(id);
        setEmployeeID(employeeID);
        setFullName(fullName);
        setPosition(position);
        setBaseSalary(baseSalary);
        setRssbRegistered(rssbRegistered);
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) throws PayrollDataException {
        if (employeeID == null || !isValidEmployeeID(employeeID.trim())) {
            throw new PayrollDataException("Employee ID must be at least 1000");
        }
        this.employeeID = employeeID.trim();
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) throws PayrollDataException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new PayrollDataException("Full name cannot be empty");
        }
        this.fullName = fullName.trim();
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) throws PayrollDataException {
        if (position == null || position.trim().isEmpty()) {
            throw new PayrollDataException("Position cannot be empty");
        }
        this.position = position.trim();
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) throws PayrollDataException {
        if (baseSalary <= 0) {
            throw new PayrollDataException("Base salary must be greater than 0");
        }
        this.baseSalary = baseSalary;
    }

    public boolean isRssbRegistered() {
        return rssbRegistered;
    }

    public void setRssbRegistered(boolean rssbRegistered) throws PayrollDataException {
        this.rssbRegistered = rssbRegistered;
    }

    private boolean isValidEmployeeID(String employeeID) {
        try {
            int id = Integer.parseInt(employeeID);
            return id >= 1000;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

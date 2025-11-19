package Id_27628.Q3;

public class Employee extends Taxpayer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, String tin, String taxpayerName, String address, 
                   String employeeName, double salary, String employeeTIN) throws TaxDataException {
        super(id, tin, taxpayerName, address);
        setEmployeeName(employeeName);
        setSalary(salary);
        setEmployeeTIN(employeeTIN);
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) throws TaxDataException {
        if (employeeName == null || employeeName.trim().isEmpty()) {
            throw new TaxDataException("Employee name cannot be empty");
        }
        this.employeeName = employeeName.trim();
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) throws TaxDataException {
        if (salary <= 0) {
            throw new TaxDataException("Salary must be greater than 0");
        }
        this.salary = salary;
    }

    public String getEmployeeTIN() {
        return employeeTIN;
    }

    public void setEmployeeTIN(String employeeTIN) throws TaxDataException {
        if (employeeTIN == null || !isValidTIN(employeeTIN.trim())) {
            throw new TaxDataException("Employee TIN must be exactly 9 digits");
        }
        this.employeeTIN = employeeTIN.trim();
    }

    private boolean isValidTIN(String tin) {
        return tin.matches("\\d{9}");
    }
}

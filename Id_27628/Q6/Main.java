package Id_27628.Q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27628";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== PAYROLL MANAGEMENT SYSTEM (RSSB) ===");
        
        try {
            // Create Organization
            Organization organization = createOrganization();
            
            // Create Department
            Department department = createDepartment();
            
            // Create Employee
            Employee employee = createEmployee();
            
            // Create Payroll Period
            PayrollPeriod payrollPeriod = createPayrollPeriod();
            
            // Create Salary Structure
            SalaryStructure salaryStructure = createSalaryStructure();
            
            // Create Deduction
            Deduction deduction = createDeduction(salaryStructure.getBasicPay());
            
            // Create Allowance
            Allowance allowance = createAllowance();
            
            // Calculate Payroll
            Payroll payroll = calculatePayroll(salaryStructure, allowance, deduction);
            
            // Create Payslip and generate
            PaySlip payslip = createPayslip();
            double netSalary = payslip.generatePayslip(salaryStructure.getBasicPay(), 
                                                     deduction.getPayeTax(), 
                                                     deduction.getLoanDeduction());
            
            // Display final report
            displayFinalReport(organization, department, employee, payrollPeriod, 
                             salaryStructure, deduction, allowance, payroll, 
                             payslip, netSalary);
            
        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        }
    }

    private static Organization createOrganization() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Organization ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Organization Name: ");
        String orgName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Organization Code: ");
        String orgCode = getStringInput();
        
        String rssbNumber;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter RSSB Number (8 digits): ");
            rssbNumber = getStringInput();
            try {
                Organization temp = new Organization(id, orgName, orgCode, rssbNumber, "temp@email.com");
                temp.setRssbNumber(rssbNumber);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        String contactEmail;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Contact Email: ");
            contactEmail = getStringInput();
            try {
                Organization temp = new Organization(id, orgName, orgCode, rssbNumber, contactEmail);
                temp.setContactEmail(contactEmail);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Organization(id, orgName, orgCode, rssbNumber, contactEmail);
    }

    private static Department createDepartment() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Department ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Department Name: ");
        String deptName = getStringInput();
        
        String deptCode;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Department Code (at least 3 characters): ");
            deptCode = getStringInput();
            try {
                Department temp = new Department(id, deptName, deptCode, "TEMP");
                temp.setDeptCode(deptCode);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Manager Name: ");
        String managerName = getStringInput();
        
        return new Department(id, deptName, deptCode, managerName);
    }

    private static Employee createEmployee() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Employee ID: ");
        int id = getIntInput();
        
        String employeeID;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Employee ID (at least 1000): ");
            employeeID = getStringInput();
            try {
                Employee temp = new Employee(id, employeeID, "TEMP", "TEMP", 1000.0, true);
                temp.setEmployeeID(employeeID);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Full Name: ");
        String fullName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Position: ");
        String position = getStringInput();
        
        double baseSalary;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Base Salary: ");
            baseSalary = getDoubleInput();
            try {
                Employee temp = new Employee(id, employeeID, fullName, position, baseSalary, true);
                temp.setBaseSalary(baseSalary);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter RSSB Registered (true/false): ");
        boolean rssbRegistered = getBooleanInput();
        
        return new Employee(id, employeeID, fullName, position, baseSalary, rssbRegistered);
    }

    private static PayrollPeriod createPayrollPeriod() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Payroll Period ID: ");
        int id = getIntInput();
        
        int month;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Month (1-12): ");
            month = getIntInput();
            try {
                PayrollPeriod temp = new PayrollPeriod(id, month, 2025, LocalDate.now(), LocalDate.now());
                temp.setMonth(month);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        int year;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Year (2000 or greater): ");
            year = getIntInput();
            try {
                PayrollPeriod temp = new PayrollPeriod(id, month, year, LocalDate.now(), LocalDate.now());
                temp.setYear(year);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new PayrollPeriod(id, month, year, LocalDate.now(), LocalDate.now());
    }

    private static SalaryStructure createSalaryStructure() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Salary Structure ID: ");
        int id = getIntInput();
        
        double basicPay;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Basic Pay: ");
            basicPay = getDoubleInput();
            try {
                SalaryStructure temp = new SalaryStructure(id, basicPay, 0, 0);
                temp.setBasicPay(basicPay);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        double transportAllowance;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Transport Allowance: ");
            transportAllowance = getDoubleInput();
            try {
                SalaryStructure temp = new SalaryStructure(id, basicPay, transportAllowance, 0);
                temp.setTransportAllowance(transportAllowance);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        double housingAllowance;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Housing Allowance: ");
            housingAllowance = getDoubleInput();
            try {
                SalaryStructure temp = new SalaryStructure(id, basicPay, transportAllowance, housingAllowance);
                temp.setHousingAllowance(housingAllowance);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new SalaryStructure(id, basicPay, transportAllowance, housingAllowance);
    }

    private static Deduction createDeduction(double basicPay) throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Deduction ID: ");
        int id = getIntInput();
        
        double rssbContribution = basicPay * 0.05; // 5% of basic pay
        
        double payeTax;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter PAYE Tax: ");
            payeTax = getDoubleInput();
            try {
                Deduction temp = new Deduction(id, basicPay, payeTax, 0);
                temp.setPayeTax(payeTax);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        double loanDeduction;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Loan Deduction: ");
            loanDeduction = getDoubleInput();
            try {
                Deduction temp = new Deduction(id, basicPay, payeTax, loanDeduction);
                temp.setLoanDeduction(loanDeduction);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Deduction(id, basicPay, payeTax, loanDeduction);
    }

    private static Allowance createAllowance() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Allowance ID: ");
        int id = getIntInput();
        
        double overtimeHours;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Overtime Hours: ");
            overtimeHours = getDoubleInput();
            try {
                Allowance temp = new Allowance(id, overtimeHours, 0, 0);
                temp.setOvertimeHours(overtimeHours);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        double overtimeRate;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Overtime Rate: ");
            overtimeRate = getDoubleInput();
            try {
                Allowance temp = new Allowance(id, overtimeHours, overtimeRate, 0);
                temp.setOvertimeRate(overtimeRate);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        double bonus;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Bonus: ");
            bonus = getDoubleInput();
            try {
                Allowance temp = new Allowance(id, overtimeHours, overtimeRate, bonus);
                temp.setBonus(bonus);
                break;
            } catch (PayrollDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Allowance(id, overtimeHours, overtimeRate, bonus);
    }

    private static Payroll calculatePayroll(SalaryStructure salaryStructure, Allowance allowance, Deduction deduction) throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Payroll ID: ");
        int id = getIntInput();
        
        double grossSalary = salaryStructure.getBasicPay() + 
                           salaryStructure.getTransportAllowance() + 
                           salaryStructure.getHousingAllowance() + 
                           (allowance.getOvertimeHours() * allowance.getOvertimeRate()) + 
                           allowance.getBonus();
        
        double totalDeductions = deduction.getRssbContribution() + 
                               deduction.getPayeTax() + 
                               deduction.getLoanDeduction();
        
        double netSalary = grossSalary - totalDeductions;
        
        return new Payroll(id, grossSalary, totalDeductions, netSalary);
    }

    private static PaySlip createPayslip() throws PayrollDataException {
        System.out.print(STUDENT_ID + " - Enter Payslip ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Payslip Number: ");
        String payslipNumber = getStringInput();
        
        return new PaySlip(id, payslipNumber);
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(STUDENT_ID + " - Error: Please enter a valid integer");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(STUDENT_ID + " - Error: Please enter a valid number");
            }
        }
    }

    private static String getStringInput() {
        return scanner.nextLine().trim();
    }

    private static boolean getBooleanInput() {
        while (true) {
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true") || input.equals("1") || input.equals("yes")) {
                return true;
            } else if (input.equals("false") || input.equals("0") || input.equals("no")) {
                return false;
            } else {
                System.out.println(STUDENT_ID + " - Error: Please enter true/false");
            }
        }
    }

    private static void displayFinalReport(Organization organization, Department department, 
                                         Employee employee, PayrollPeriod payrollPeriod, 
                                         SalaryStructure salaryStructure, Deduction deduction, 
                                         Allowance allowance, Payroll payroll, 
                                         PaySlip payslip, double netSalary) {
        System.out.println(STUDENT_ID + " - === INPUT SUMMARY ===");
        System.out.println(STUDENT_ID + " - Organization ID: " + organization.getId());
        System.out.println(STUDENT_ID + " - Organization Name: " + organization.getOrgName());
        System.out.println(STUDENT_ID + " - Organization Code: " + organization.getOrgCode());
        System.out.println(STUDENT_ID + " - RSSB Number: " + organization.getRssbNumber());
        System.out.println(STUDENT_ID + " - Contact Email: " + organization.getContactEmail());
        
        System.out.println(STUDENT_ID + " - Department ID: " + department.getId());
        System.out.println(STUDENT_ID + " - Department Name: " + department.getDeptName());
        System.out.println(STUDENT_ID + " - Department Code: " + department.getDeptCode());
        System.out.println(STUDENT_ID + " - Manager Name: " + department.getManagerName());
        
        System.out.println(STUDENT_ID + " - Employee ID: " + employee.getId());
        System.out.println(STUDENT_ID + " - Employee ID: " + employee.getEmployeeID());
        System.out.println(STUDENT_ID + " - Full Name: " + employee.getFullName());
        System.out.println(STUDENT_ID + " - Position: " + employee.getPosition());
        System.out.println(STUDENT_ID + " - Base Salary: " + employee.getBaseSalary());
        System.out.println(STUDENT_ID + " - RSSB Registered: " + employee.isRssbRegistered());
        
        System.out.println(STUDENT_ID + " - Payroll Period ID: " + payrollPeriod.getId());
        System.out.println(STUDENT_ID + " - Month: " + payrollPeriod.getMonth());
        System.out.println(STUDENT_ID + " - Year: " + payrollPeriod.getYear());
        System.out.println(STUDENT_ID + " - Start Date: " + payrollPeriod.getStartDate());
        System.out.println(STUDENT_ID + " - End Date: " + payrollPeriod.getEndDate());
        
        System.out.println(STUDENT_ID + " - Salary Structure ID: " + salaryStructure.getId());
        System.out.println(STUDENT_ID + " - Basic Pay: " + salaryStructure.getBasicPay());
        System.out.println(STUDENT_ID + " - Transport Allowance: " + salaryStructure.getTransportAllowance());
        System.out.println(STUDENT_ID + " - Housing Allowance: " + salaryStructure.getHousingAllowance());
        
        System.out.println(STUDENT_ID + " - Deduction ID: " + deduction.getId());
        System.out.println(STUDENT_ID + " - RSSB Contribution: " + deduction.getRssbContribution());
        System.out.println(STUDENT_ID + " - PAYE Tax: " + deduction.getPayeTax());
        System.out.println(STUDENT_ID + " - Loan Deduction: " + deduction.getLoanDeduction());
        
        System.out.println(STUDENT_ID + " - Allowance ID: " + allowance.getId());
        System.out.println(STUDENT_ID + " - Overtime Hours: " + allowance.getOvertimeHours());
        System.out.println(STUDENT_ID + " - Overtime Rate: " + allowance.getOvertimeRate());
        System.out.println(STUDENT_ID + " - Bonus: " + allowance.getBonus());
        
        System.out.println(STUDENT_ID + " - Payroll ID: " + payroll.getId());
        System.out.println(STUDENT_ID + " - Gross Salary: " + payroll.getGrossSalary());
        System.out.println(STUDENT_ID + " - Total Deductions: " + payroll.getTotalDeductions());
        System.out.println(STUDENT_ID + " - Net Salary: " + payroll.getNetSalary());
        
        System.out.println(STUDENT_ID + " - Payslip ID: " + payslip.getId());
        System.out.println(STUDENT_ID + " - Payslip Number: " + payslip.getPayslipNumber());
        System.out.println(STUDENT_ID + " - Issue Date: " + payslip.getIssueDate());
        System.out.println(STUDENT_ID + " - Calculated Net Salary: " + netSalary);
        
        System.out.println(STUDENT_ID + " - =========================");
        System.out.println(STUDENT_ID + " - Organization created: " + organization.getOrgName() + " (" + organization.getOrgCode() + ")");
        System.out.println(STUDENT_ID + " - Department created: " + department.getDeptName() + " - Manager: " + department.getManagerName());
        System.out.println(STUDENT_ID + " - Employee created: " + employee.getFullName() + " - Position: " + employee.getPosition());
        System.out.println(STUDENT_ID + " - Payroll Period created: " + payrollPeriod.getMonth() + "/" + payrollPeriod.getYear());
        System.out.println(STUDENT_ID + " - Salary Structure created - Basic: $" + salaryStructure.getBasicPay());
        System.out.println(STUDENT_ID + " - Deduction calculated - RSSB: $" + deduction.getRssbContribution());
        System.out.println(STUDENT_ID + " - Allowance calculated - Total: $" + (allowance.getOvertimeHours() * allowance.getOvertimeRate() + allowance.getBonus()));
        System.out.println(STUDENT_ID + " - Payroll processed - Gross: $" + payroll.getGrossSalary() + ", Net: $" + netSalary);
        System.out.println(STUDENT_ID + " - Payslip generated - Number: " + payslip.getPayslipNumber());
    }
}

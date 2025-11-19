package Id_27628.Q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27628";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== TAX ADMINISTRATION SYSTEM ===");
        
        try {
            // Create Tax Authority
            TaxAuthority taxAuthority = createTaxAuthority();
            
            // Create Tax Category
            TaxCategory taxCategory = createTaxCategory();
            
            // Create Employee
            Employee employee = createEmployee();
            
            // Create Employer
            Employer employer = createEmployer();
            
            // Create Tax Declaration
            TaxDeclaration taxDeclaration = createTaxDeclaration();
            
            // Create Tax Assessment
            TaxAssessment taxAssessment = createTaxAssessment();
            
            // Create Payment
            Payment payment = createPayment();
            
            // Create Tax Record and compute tax
            TaxRecord taxRecord = createTaxRecord();
            double computedTax = taxRecord.computeTax(employee.getSalary(), taxCategory.getRate(), 0.0);
            
            // Display final report
            displayFinalReport(taxAuthority, taxCategory, employee, employer, 
                             taxDeclaration, taxAssessment, payment, taxRecord, computedTax);
            
        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        }
    }

    private static TaxAuthority createTaxAuthority() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Tax Authority ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Authority Name: ");
        String authorityName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Region: ");
        String region = getStringInput();
        
        String email;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Email: ");
            email = getStringInput();
            try {
                TaxAuthority temp = new TaxAuthority(id, authorityName, region, email);
                temp.setEmail(email);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new TaxAuthority(id, authorityName, region, email);
    }

    private static TaxCategory createTaxCategory() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Tax Category ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Category Name: ");
        String categoryName = getStringInput();
        
        double rate;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Tax Rate: ");
            rate = getDoubleInput();
            try {
                TaxCategory temp = new TaxCategory(id, categoryName, rate, "TEMP");
                temp.setRate(rate);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        String code;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Category Code (at least 3 characters): ");
            code = getStringInput();
            try {
                TaxCategory temp = new TaxCategory(id, categoryName, rate, code);
                temp.setCode(code);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new TaxCategory(id, categoryName, rate, code);
    }

    private static Employee createEmployee() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Employee ID: ");
        int id = getIntInput();
        
        String tin;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Employee TIN (9 digits): ");
            tin = getStringInput();
            try {
                Employee temp = new Employee(id, tin, "TEMP", "TEMP", "TEMP", 1000.0, tin);
                temp.setTin(tin);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Employee Name: ");
        String employeeName = getStringInput();
        
        double salary;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Salary: ");
            salary = getDoubleInput();
            try {
                Employee temp = new Employee(id, tin, employeeName, "TEMP", employeeName, salary, tin);
                temp.setSalary(salary);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        String employeeTIN;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Employee TIN for verification (9 digits): ");
            employeeTIN = getStringInput();
            try {
                Employee temp = new Employee(id, tin, employeeName, "TEMP", employeeName, salary, employeeTIN);
                temp.setEmployeeTIN(employeeTIN);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Employee Address: ");
        String address = getStringInput();
        
        return new Employee(id, tin, employeeName, address, employeeName, salary, employeeTIN);
    }

    private static Employer createEmployer() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Employer ID: ");
        int id = getIntInput();
        
        String tin;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Employer TIN (9 digits): ");
            tin = getStringInput();
            try {
                Employer temp = new Employer(id, tin, "TEMP", "TEMP", "TEMP", tin, "1234567890");
                temp.setTin(tin);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Employer Name: ");
        String employerName = getStringInput();
        
        String employerTIN;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Employer TIN (9 digits): ");
            employerTIN = getStringInput();
            try {
                Employer temp = new Employer(id, tin, employerName, "TEMP", employerName, employerTIN, "1234567890");
                temp.setEmployerTIN(employerTIN);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        String contact;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Contact Number (10 digits): ");
            contact = getStringInput();
            try {
                Employer temp = new Employer(id, tin, employerName, "TEMP", employerName, employerTIN, contact);
                temp.setContact(contact);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Employer Address: ");
        String address = getStringInput();
        
        return new Employer(id, tin, employerName, address, employerName, employerTIN, contact);
    }

    private static TaxDeclaration createTaxDeclaration() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Tax Declaration ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Declaration Month: ");
        String declarationMonth = getStringInput();
        
        double totalIncome;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Total Income: ");
            totalIncome = getDoubleInput();
            try {
                TaxDeclaration temp = new TaxDeclaration(id, declarationMonth, totalIncome);
                temp.setTotalIncome(totalIncome);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new TaxDeclaration(id, declarationMonth, totalIncome);
    }

    private static TaxAssessment createTaxAssessment() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Tax Assessment ID: ");
        int id = getIntInput();
        
        double assessedTax;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Assessed Tax: ");
            assessedTax = getDoubleInput();
            try {
                TaxAssessment temp = new TaxAssessment(id, LocalDate.now(), assessedTax);
                temp.setAssessedTax(assessedTax);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new TaxAssessment(id, LocalDate.now(), assessedTax);
    }

    private static Payment createPayment() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Payment ID: ");
        int id = getIntInput();
        
        double paymentAmount;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Payment Amount: ");
            paymentAmount = getDoubleInput();
            try {
                Payment temp = new Payment(id, LocalDate.now(), paymentAmount);
                temp.setPaymentAmount(paymentAmount);
                break;
            } catch (TaxDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Payment(id, LocalDate.now(), paymentAmount);
    }

    private static TaxRecord createTaxRecord() throws TaxDataException {
        System.out.print(STUDENT_ID + " - Enter Tax Record ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Receipt Number: ");
        String receiptNo = getStringInput();
        
        return new TaxRecord(id, receiptNo);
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

    private static void displayFinalReport(TaxAuthority taxAuthority, TaxCategory taxCategory, 
                                         Employee employee, Employer employer, 
                                         TaxDeclaration taxDeclaration, 
                                         TaxAssessment taxAssessment, 
                                         Payment payment, TaxRecord taxRecord, 
                                         double computedTax) {
        System.out.println(STUDENT_ID + " - === INPUT SUMMARY ===");
        System.out.println(STUDENT_ID + " - Tax Authority ID: " + taxAuthority.getId());
        System.out.println(STUDENT_ID + " - Authority Name: " + taxAuthority.getAuthorityName());
        System.out.println(STUDENT_ID + " - Region: " + taxAuthority.getRegion());
        System.out.println(STUDENT_ID + " - Email: " + taxAuthority.getEmail());
        
        System.out.println(STUDENT_ID + " - Tax Category ID: " + taxCategory.getId());
        System.out.println(STUDENT_ID + " - Category Name: " + taxCategory.getCategoryName());
        System.out.println(STUDENT_ID + " - Rate: " + taxCategory.getRate());
        System.out.println(STUDENT_ID + " - Code: " + taxCategory.getCode());
        
        System.out.println(STUDENT_ID + " - Employee ID: " + employee.getId());
        System.out.println(STUDENT_ID + " - Employee Name: " + employee.getEmployeeName());
        System.out.println(STUDENT_ID + " - Employee TIN: " + employee.getTin());
        System.out.println(STUDENT_ID + " - Salary: " + employee.getSalary());
        System.out.println(STUDENT_ID + " - Employee Address: " + employee.getAddress());
        
        System.out.println(STUDENT_ID + " - Employer ID: " + employer.getId());
        System.out.println(STUDENT_ID + " - Employer Name: " + employer.getEmployerName());
        System.out.println(STUDENT_ID + " - Employer TIN: " + employer.getEmployerTIN());
        System.out.println(STUDENT_ID + " - Employer Contact: " + employer.getContact());
        System.out.println(STUDENT_ID + " - Employer Address: " + employer.getAddress());
        
        System.out.println(STUDENT_ID + " - Tax Declaration ID: " + taxDeclaration.getId());
        System.out.println(STUDENT_ID + " - Declaration Month: " + taxDeclaration.getDeclarationMonth());
        System.out.println(STUDENT_ID + " - Total Income: " + taxDeclaration.getTotalIncome());
        
        System.out.println(STUDENT_ID + " - Tax Assessment ID: " + taxAssessment.getId());
        System.out.println(STUDENT_ID + " - Assessment Date: " + taxAssessment.getAssessmentDate());
        System.out.println(STUDENT_ID + " - Assessed Tax: " + taxAssessment.getAssessedTax());
        
        System.out.println(STUDENT_ID + " - Payment ID: " + payment.getId());
        System.out.println(STUDENT_ID + " - Payment Amount: " + payment.getPaymentAmount());
        System.out.println(STUDENT_ID + " - Payment Date: " + payment.getPaymentDate());
        
        System.out.println(STUDENT_ID + " - Tax Record ID: " + taxRecord.getId());
        System.out.println(STUDENT_ID + " - Receipt Number: " + taxRecord.getReceiptNo());
        System.out.println(STUDENT_ID + " - Computed Tax: " + computedTax);
        
        System.out.println(STUDENT_ID + " - =========================");
        System.out.println(STUDENT_ID + " - Tax Authority created: " + taxAuthority.getAuthorityName());
        System.out.println(STUDENT_ID + " - Tax Category created: " + taxCategory.getCategoryName() + " (" + taxCategory.getCode() + ")");
        System.out.println(STUDENT_ID + " - Employee created: " + employee.getEmployeeName() + " - TIN: " + employee.getTin());
        System.out.println(STUDENT_ID + " - Employer created: " + employer.getEmployerName() + " - TIN: " + employer.getTin());
        System.out.println(STUDENT_ID + " - Tax Declaration created for: " + taxDeclaration.getDeclarationMonth());
        System.out.println(STUDENT_ID + " - Tax Assessment created - Amount: $" + taxAssessment.getAssessedTax());
        System.out.println(STUDENT_ID + " - Payment recorded: $" + payment.getPaymentAmount());
        System.out.println(STUDENT_ID + " - Tax Record created with receipt: " + taxRecord.getReceiptNo());
        System.out.println(STUDENT_ID + " - Tax computed successfully: $" + computedTax);
    }
}

package Id_27628.Q3;

import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class TaxAdministrationSystem {
    public static void main(String[] args) {
        System.out.println(Entity.STUDENT_ID + " - === TAX ADMINISTRATION SYSTEM ===");
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println(Entity.STUDENT_ID + " - Enter Tax Authority details:");
            int id = readInt(scanner, "ID (int>0): ", 1);
            String authorityName = readNonEmpty(scanner, "Authority name: ");
            String region = readNonEmpty(scanner, "Region: ");
            String email = readRegex(scanner, "Contact email: ", "^[A-Za-z0-9+_.-]+@(.+)$", "Invalid email");

            System.out.println(Entity.STUDENT_ID + " - Enter Tax Category details:");
            String categoryName = readNonEmpty(scanner, "Category name: ");
            double rate = readDouble(scanner, "Rate (percentage, >0): ", 0.0001);
            String code = readRegex(scanner, "Category code (>=3 chars): ", ".{3,}", "Code must be at least 3 characters");

            System.out.println(Entity.STUDENT_ID + " - Enter Taxpayer details:");
            String tin = readRegex(scanner, "TIN (9 digits): ", "^\\d{9}$", "TIN must be 9 digits");
            String taxpayerName = readNonEmpty(scanner, "Taxpayer name: ");
            String address = readNonEmpty(scanner, "Address: ");

            System.out.println(Entity.STUDENT_ID + " - Enter Employer details:");
            String employerName = readNonEmpty(scanner, "Employer name: ");
            String employerTIN = readRegex(scanner, "Employer TIN (9 digits): ", "^\\d{9}$", "Employer TIN must be 9 digits");
            String contact = readRegex(scanner, "Contact phone (10 digits): ", "^\\d{10}$", "Contact must be 10 digits");

            System.out.println(Entity.STUDENT_ID + " - Enter Employee details:");
            String employeeName = readNonEmpty(scanner, "Employee name: ");
            double salary = readDouble(scanner, "Salary (>0): ", 0.01);
            String employeeTIN = readRegex(scanner, "Employee TIN (9 digits): ", "^\\d{9}$", "Employee TIN must be 9 digits");

            System.out.println(Entity.STUDENT_ID + " - Enter Declaration details:");
            String declarationMonth = readNonEmpty(scanner, "Declaration month (e.g., 2025-11): ");
            double totalIncome = readDouble(scanner, "Total income (>=0): ", 0.0);

            System.out.println(Entity.STUDENT_ID + " - Enter Assessment details:");
            String assessmentDateStr = readNonEmpty(scanner, "Assessment date (yyyy-MM-dd): ");
            Date assessmentDate = parseDate(scanner, assessmentDateStr);
            double assessedTax = readDouble(scanner, "Assessed tax (>=0): ", 0.0);

            System.out.println(Entity.STUDENT_ID + " - Enter Payment details:");
            String paymentDateStr = readNonEmpty(scanner, "Payment date (yyyy-MM-dd): ");
            Date paymentDate = parseDate(scanner, paymentDateStr);
            double paymentAmount = readDouble(scanner, "Payment amount (>0): ", 0.01);

            System.out.println(Entity.STUDENT_ID + " - Enter Tax Record details:");
            String receiptNo = readNonEmpty(scanner, "Receipt number: ");

                double credits = readDouble(scanner, "Credits (>=0): ", 0.0);

                // compute tax first (rate provided as percentage)
                double computed = salary * (rate/100.0) - credits;
                if (computed < 0) computed = 0;

                // create a simple TaxRecord (current implementation stores receipt and totalTax)
                TaxRecord record = new TaxRecord(id, receiptNo);
                // compute and store total tax using the record
                record.computeTax(salary, rate/100.0, credits);

                System.out.println(Entity.STUDENT_ID + " - === COMPUTING TAX ===");
                System.out.println(Entity.STUDENT_ID + " - Computed tax: RWF " + String.format("%,.0f", record.getTotalTax()));
                System.out.println(Entity.STUDENT_ID + " - Final payable tax: RWF " + String.format("%,.0f", record.getTotalTax()));

                System.out.println(Entity.STUDENT_ID + " - === FULL RECORD ===");
                SimpleDateFormat outFmt = new SimpleDateFormat("yyyy-MM-dd");
                String assessmentDateFmt = outFmt.format(assessmentDate);
                String paymentDateFmt = outFmt.format(paymentDate);
                StringBuilder report = new StringBuilder();
                report.append(Entity.STUDENT_ID + " - Authority: " + authorityName + " (" + region + ") - " + email + "\n");
                report.append(Entity.STUDENT_ID + " - Category: " + categoryName + " (" + code + ") - Rate: " + rate + "%\n");
                report.append(Entity.STUDENT_ID + " - Taxpayer: " + taxpayerName + " - TIN: " + tin + " - Address: " + address + "\n");
                report.append(Entity.STUDENT_ID + " - Employer: " + employerName + " - TIN: " + employerTIN + " - Contact: " + contact + "\n");
                report.append(Entity.STUDENT_ID + " - Employee: " + employeeName + " - TIN: " + employeeTIN + " - Salary: RWF " + String.format("%,.0f", salary) + "\n");
                report.append(Entity.STUDENT_ID + " - Declaration Month: " + declarationMonth + " - Total Income: RWF " + String.format("%,.0f", totalIncome) + "\n");
                report.append(Entity.STUDENT_ID + " - Assessment Date: " + assessmentDateFmt + " - Assessed Tax: RWF " + String.format("%,.0f", assessedTax) + "\n");
                report.append(Entity.STUDENT_ID + " - Payment Date: " + paymentDateFmt + " - Payment Amount: RWF " + String.format("%,.0f", paymentAmount) + "\n");
                report.append(Entity.STUDENT_ID + " - Receipt No: " + receiptNo + "\n");
                report.append(Entity.STUDENT_ID + " - Final payable tax: RWF " + String.format("%,.0f", computed) + "\n");

                // save report to file
                saveReport(receiptNo, report.toString());

        } catch (TaxDataException e) {
            System.err.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static int readInt(Scanner scanner, String prompt, int minInclusive) throws TaxDataException {
        System.out.print(prompt);
        String line = scanner.nextLine();
        try {
            int v = Integer.parseInt(line.trim());
            if (v < minInclusive) throw new TaxDataException(Entity.STUDENT_ID + " - Error: must be >= " + minInclusive);
            return v;
        } catch (NumberFormatException e) {
            throw new TaxDataException(Entity.STUDENT_ID + " - Error: enter valid integer");
        }
    }

    private static double readDouble(Scanner scanner, String prompt, double minInclusive) throws TaxDataException {
        System.out.print(prompt);
        String line = scanner.nextLine();
        try {
            double v = Double.parseDouble(line.trim());
            if (v < minInclusive) throw new TaxDataException(Entity.STUDENT_ID + " - Error: must be >= " + minInclusive);
            return v;
        } catch (NumberFormatException e) {
            throw new TaxDataException(Entity.STUDENT_ID + " - Error: enter valid number");
        }
    }

    private static String readNonEmpty(Scanner scanner, String prompt) throws TaxDataException {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        if (s.isEmpty()) throw new TaxDataException(Entity.STUDENT_ID + " - Error: cannot be empty");
        return s;
    }

    private static String readRegex(Scanner scanner, String prompt, String regex, String errMsg) throws TaxDataException {
        System.out.print(prompt);
        String s = scanner.nextLine().trim();
        if (!s.matches(regex)) throw new TaxDataException(Entity.STUDENT_ID + " - Error: " + errMsg);
        return s;
    }

    private static Date parseDate(Scanner scanner, String initial) throws TaxDataException {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        fmt.setLenient(false);
        try {
            return fmt.parse(initial);
        } catch (ParseException e) {
            throw new TaxDataException(Entity.STUDENT_ID + " - Error: invalid date format, expected yyyy-MM-dd");
        }
    }

    private static void saveReport(String receiptNo, String report) {
        String path = "Id_27628\\Q3\\report-" + receiptNo + ".txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write(report);
            System.out.println(Entity.STUDENT_ID + " - Report saved to " + path);
        } catch (IOException e) {
            System.err.println(Entity.STUDENT_ID + " - Failed to save report: " + e.getMessage());
        }
    }
}

package Id_27628.Q6;

import java.time.LocalDate;

public final class PaySlip extends Entity {
    private String payslipNumber;
    private LocalDate issueDate;

    public PaySlip(int id, String payslipNumber) throws PayrollDataException {
        super(id);
        setPayslipNumber(payslipNumber);
        this.issueDate = LocalDate.now();
    }

    public String getPayslipNumber() {
        return payslipNumber;
    }

    public void setPayslipNumber(String payslipNumber) throws PayrollDataException {
        if (payslipNumber == null || payslipNumber.trim().isEmpty()) {
            throw new PayrollDataException("Payslip number cannot be empty");
        }
        this.payslipNumber = payslipNumber.trim();
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public double generatePayslip(double basicPay, double payeTax, double loanDeduction) {
        double rssbContribution = basicPay * 0.05; // 5% of basic pay
        double totalDeductions = rssbContribution + payeTax + loanDeduction;
        double netSalary = basicPay - totalDeductions;
        
        return netSalary;
    }
}

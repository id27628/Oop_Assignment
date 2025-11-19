package Id_27628.Q6;

public class Deduction extends Entity {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, double basicPay, double payeTax, double loanDeduction) throws PayrollDataException {
        super(id);
        setRssbContribution(basicPay * 0.05); // 5% of basic pay
        setPayeTax(payeTax);
        setLoanDeduction(loanDeduction);
    }

    public double getRssbContribution() {
        return rssbContribution;
    }

    public void setRssbContribution(double rssbContribution) throws PayrollDataException {
        if (rssbContribution < 0) {
            throw new PayrollDataException("RSSB contribution must be non-negative");
        }
        this.rssbContribution = rssbContribution;
    }

    public double getPayeTax() {
        return payeTax;
    }

    public void setPayeTax(double payeTax) throws PayrollDataException {
        if (payeTax < 0) {
            throw new PayrollDataException("PAYE tax must be non-negative");
        }
        this.payeTax = payeTax;
    }

    public double getLoanDeduction() {
        return loanDeduction;
    }

    public void setLoanDeduction(double loanDeduction) throws PayrollDataException {
        if (loanDeduction < 0) {
            throw new PayrollDataException("Loan deduction must be non-negative");
        }
        this.loanDeduction = loanDeduction;
    }
}
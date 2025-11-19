package Id_27628.Q6;

public final class Payroll extends Entity {
	private double grossSalary;
	private double totalDeductions;
	private double netSalary;

	public Payroll(int id, double grossSalary, double totalDeductions, double netSalary) throws PayrollDataException {
		super(id);
		setGrossSalary(grossSalary);
		setTotalDeductions(totalDeductions);
		setNetSalary(netSalary);
	}

	public double getGrossSalary() {
		return grossSalary;
	}

	public void setGrossSalary(double grossSalary) throws PayrollDataException {
		if (grossSalary < 0) throw new PayrollDataException("Gross salary cannot be negative");
		this.grossSalary = grossSalary;
	}

	public double getTotalDeductions() {
		return totalDeductions;
	}

	public void setTotalDeductions(double totalDeductions) throws PayrollDataException {
		if (totalDeductions < 0) throw new PayrollDataException("Total deductions cannot be negative");
		this.totalDeductions = totalDeductions;
	}

	public double getNetSalary() {
		return netSalary;
	}

	public void setNetSalary(double netSalary) throws PayrollDataException {
		if (netSalary < 0) throw new PayrollDataException("Net salary cannot be negative");
		this.netSalary = netSalary;
	}
}


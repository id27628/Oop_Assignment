package Id_27628.Q6;

public class Allowance extends Entity {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, double overtimeHours, double overtimeRate, double bonus) throws PayrollDataException {
        super(id);
        setOvertimeHours(overtimeHours);
        setOvertimeRate(overtimeRate);
        setBonus(bonus);
    }

    public double getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(double overtimeHours) throws PayrollDataException {
        if (overtimeHours < 0) {
            throw new PayrollDataException("Overtime hours must be non-negative");
        }
        this.overtimeHours = overtimeHours;
    }

    public double getOvertimeRate() {
        return overtimeRate;
    }

    public void setOvertimeRate(double overtimeRate) throws PayrollDataException {
        if (overtimeRate < 0) {
            throw new PayrollDataException("Overtime rate must be non-negative");
        }
        this.overtimeRate = overtimeRate;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) throws PayrollDataException {
        if (bonus < 0) {
            throw new PayrollDataException("Bonus must be non-negative");
        }
        this.bonus = bonus;
    }
}

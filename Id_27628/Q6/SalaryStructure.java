package Id_27628.Q6;

public class SalaryStructure extends Entity {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, double basicPay, double transportAllowance, double housingAllowance) throws PayrollDataException {
        super(id);
        setBasicPay(basicPay);
        setTransportAllowance(transportAllowance);
        setHousingAllowance(housingAllowance);
    }

    public double getBasicPay() {
        return basicPay;
    }

    public void setBasicPay(double basicPay) throws PayrollDataException {
        if (basicPay < 0) {
            throw new PayrollDataException("Basic pay must be non-negative");
        }
        this.basicPay = basicPay;
    }

    public double getTransportAllowance() {
        return transportAllowance;
    }

    public void setTransportAllowance(double transportAllowance) throws PayrollDataException {
        if (transportAllowance < 0) {
            throw new PayrollDataException("Transport allowance must be non-negative");
        }
        this.transportAllowance = transportAllowance;
    }

    public double getHousingAllowance() {
        return housingAllowance;
    }

    public void setHousingAllowance(double housingAllowance) throws PayrollDataException {
        if (housingAllowance < 0) {
            throw new PayrollDataException("Housing allowance must be non-negative");
        }
        this.housingAllowance = housingAllowance;
    }
}
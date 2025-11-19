package Id_27628.Q3;

import java.time.LocalDate;

public class Payment extends Entity {
    private LocalDate paymentDate;
    private double paymentAmount;

    public Payment(int id, LocalDate paymentDate, double paymentAmount) throws TaxDataException {
        super(id);
        setPaymentDate(paymentDate);
        setPaymentAmount(paymentAmount);
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) throws TaxDataException {
        if (paymentDate == null) {
            throw new TaxDataException("Payment date cannot be null");
        }
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) throws TaxDataException {
        if (paymentAmount <= 0) {
            throw new TaxDataException("Payment amount must be greater than 0");
        }
        this.paymentAmount = paymentAmount;
    }
}

package Id_27628.Q3;

public final class TaxRecord extends Entity {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, String receiptNo) throws TaxDataException {
        super(id);
        setReceiptNo(receiptNo);
        this.totalTax = 0.0;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) throws TaxDataException {
        if (receiptNo == null || receiptNo.trim().isEmpty()) {
            throw new TaxDataException("Receipt number cannot be empty");
        }
        this.receiptNo = receiptNo.trim();
    }

    public double getTotalTax() {
        return totalTax;
    }

    public double computeTax(double salary, double rate, double credits) {
        this.totalTax = (salary * rate) - credits;
        if (this.totalTax < 0) {
            this.totalTax = 0;
        }
        return this.totalTax;
    }
}

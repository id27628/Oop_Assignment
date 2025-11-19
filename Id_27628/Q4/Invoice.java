package Id_27628.Q4;

public class Invoice extends Entity {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, String invoiceNo, double invoiceAmount) throws ProcurementDataException {
        super(id);
        setInvoiceNo(invoiceNo);
        setInvoiceAmount(invoiceAmount);
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) throws ProcurementDataException {
        if (invoiceNo == null || invoiceNo.trim().isEmpty()) {
            throw new ProcurementDataException("Invoice number cannot be empty");
        }
        this.invoiceNo = invoiceNo.trim();
    }

    public double getInvoiceAmount() {
        return invoiceAmount;
    }

    public void setInvoiceAmount(double invoiceAmount) throws ProcurementDataException {
        if (invoiceAmount <= 0) {
            throw new ProcurementDataException("Invoice amount must be greater than 0");
        }
        this.invoiceAmount = invoiceAmount;
    }
}

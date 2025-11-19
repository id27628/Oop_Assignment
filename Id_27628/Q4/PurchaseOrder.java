package Id_27628.Q4;

import java.time.LocalDate;

public class PurchaseOrder extends Entity {
    private String poNumber;
    private LocalDate orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, String poNumber, LocalDate orderDate, double totalAmount) throws ProcurementDataException {
        super(id);
        setPoNumber(poNumber);
        setOrderDate(orderDate);
        setTotalAmount(totalAmount);
    }

    public String getPoNumber() {
        return poNumber;
    }

    public void setPoNumber(String poNumber) throws ProcurementDataException {
        if (poNumber == null || poNumber.trim().isEmpty()) {
            throw new ProcurementDataException("PO number cannot be empty");
        }
        this.poNumber = poNumber.trim();
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) throws ProcurementDataException {
        if (orderDate == null) {
            throw new ProcurementDataException("Order date cannot be null");
        }
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) throws ProcurementDataException {
        if (totalAmount <= 0) {
            throw new ProcurementDataException("Total amount must be greater than 0");
        }
        this.totalAmount = totalAmount;
    }
}

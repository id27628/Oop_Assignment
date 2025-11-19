package Id_27628.Q4;

import java.time.LocalDate;

public class Delivery extends Entity {
    private LocalDate deliveryDate;
    private String deliveredBy;

    public Delivery(int id, LocalDate deliveryDate, String deliveredBy) throws ProcurementDataException {
        super(id);
        setDeliveryDate(deliveryDate);
        setDeliveredBy(deliveredBy);
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDate deliveryDate) throws ProcurementDataException {
        if (deliveryDate == null) {
            throw new ProcurementDataException("Delivery date cannot be null");
        }
        this.deliveryDate = deliveryDate;
    }

    public String getDeliveredBy() {
        return deliveredBy;
    }

    public void setDeliveredBy(String deliveredBy) throws ProcurementDataException {
        if (deliveredBy == null || deliveredBy.trim().isEmpty()) {
            throw new ProcurementDataException("Delivered by cannot be empty");
        }
        this.deliveredBy = deliveredBy.trim();
    }
}

package Id_27628.Q2;

import java.util.Date;

public class Payment extends Entity {
    private Date paymentDate;
    private String paymentMethod;
    private double amountPaid;
    
    public Payment(int id, Date paymentDate, String paymentMethod, double amountPaid) {
        super(id);
        
        if (paymentDate == null) {
            System.out.println(Entity.STUDENT_ID + " - Error: Payment date cannot be null");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Payment date cannot be null");
        }
        
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Payment method cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Payment method cannot be empty");
        }
        
        if (amountPaid <= 0) {
            System.out.println(Entity.STUDENT_ID + " - Error: Amount paid must be greater than 0");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Amount paid must be greater than 0");
        }
        
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        System.out.println(Entity.STUDENT_ID + " - Payment created: " + paymentMethod + " - RWF " + String.format("%,.0f", amountPaid) + " on " + paymentDate);
    }
    
    public Date getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
}

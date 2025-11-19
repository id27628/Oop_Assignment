package Id_27628.Q2;

import java.util.Date;

public class Booking extends Entity {
    private Date bookingDate;
    private String seatNumber;
    private String travelClass;
    
    public Booking(int id, Date bookingDate, String seatNumber, String travelClass) {
        super(id);
        
        if (bookingDate == null) {
            System.out.println(Entity.STUDENT_ID + " - Error: Booking date cannot be null");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Booking date cannot be null");
        }
        
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Seat number cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Seat number cannot be empty");
        }
        
        if (!travelClass.equals("Economy") && !travelClass.equals("Business") && !travelClass.equals("First")) {
            System.out.println(Entity.STUDENT_ID + " - Error: Travel class must be Economy, Business, or First");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Travel class must be Economy, Business, or First");
        }
        
        this.bookingDate = bookingDate;
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
        System.out.println(Entity.STUDENT_ID + " - Booking created: " + travelClass + " class, Seat " + seatNumber + " on " + bookingDate);
    }
    
    public Date getBookingDate() { return bookingDate; }
    public String getSeatNumber() { return seatNumber; }
    public String getTravelClass() { return travelClass; }
}

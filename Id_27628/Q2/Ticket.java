package Id_27628.Q2;

import java.util.Date;

public final class Ticket extends Entity {
    private String ticketNumber;
    private Date issueDate;
    private Flight flight;
    private Passenger passenger;
    private Booking booking;
    private Payment payment;
    
    public Ticket(int id, String ticketNumber, Date issueDate, Flight flight, 
                  Passenger passenger, Booking booking, Payment payment) {
        super(id);
        
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Ticket number cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Ticket number cannot be empty");
        }
        
        if (issueDate == null) {
            System.out.println(Entity.STUDENT_ID + " - Error: Issue date cannot be null");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Issue date cannot be null");
        }
        
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
        this.flight = flight;
        this.passenger = passenger;
        this.booking = booking;
        this.payment = payment;
        System.out.println(Entity.STUDENT_ID + " - Ticket created: " + ticketNumber + " for " + passenger.getPassengerName());
    }
    
    public double calculateFare() {
        double baseFare = flight.getBaseFare();
        double tax = baseFare * 0.18;
        double discount = 0;
        
        switch (booking.getTravelClass()) {
            case "Business":
                discount = baseFare * 0.10;
                break;
            case "First":
                discount = baseFare * 0.15;
                break;
            default:
                discount = baseFare * 0.05;
        }
        
        double finalFare = baseFare + tax - discount;
        
        System.out.println(Entity.STUDENT_ID + " - Calculating fare for ticket: " + ticketNumber);
        System.out.println(Entity.STUDENT_ID + " - Base Fare: RWF " + String.format("%,.0f", baseFare));
        System.out.println(Entity.STUDENT_ID + " - Tax (18%): RWF " + String.format("%,.0f", tax));
        System.out.println(Entity.STUDENT_ID + " - Discount: RWF " + String.format("%,.0f", discount));
        System.out.println(Entity.STUDENT_ID + " - Final Fare: RWF " + String.format("%,.0f", finalFare));
        
        return finalFare;
    }
    
    public void printTicket() {
        System.out.println(Entity.STUDENT_ID + " - === FLIGHT TICKET ===");
        System.out.println(Entity.STUDENT_ID + " - Ticket Number: " + ticketNumber);
        System.out.println(Entity.STUDENT_ID + " - Issue Date: " + issueDate);
        System.out.println(Entity.STUDENT_ID + " - Passenger: " + passenger.getPassengerName());
        System.out.println(Entity.STUDENT_ID + " - Flight: " + flight.getFlightNumber());
        System.out.println(Entity.STUDENT_ID + " - Route: " + flight.getDeparture().getCode() + " → " + flight.getDestination().getCode());
        System.out.println(Entity.STUDENT_ID + " - Class: " + booking.getTravelClass());
        System.out.println(Entity.STUDENT_ID + " - Seat: " + booking.getSeatNumber());
        System.out.println(Entity.STUDENT_ID + " - --------------------");
        calculateFare();
        System.out.println(Entity.STUDENT_ID + " - =====================");
    }
    
    public String getTicketNumber() { return ticketNumber; }
    public Date getIssueDate() { return issueDate; }
    public Flight getFlight() { return flight; }
    public Passenger getPassenger() { return passenger; }
    public Booking getBooking() { return booking; }
    public Payment getPayment() { return payment; }
}

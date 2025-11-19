package Id_27628.Q2;

public class Flight extends Entity {
    private String flightNumber;
    private Airport departure;
    private Airport destination;
    private double baseFare;
    
    public Flight(int id, String flightNumber, Airport departure, Airport destination, double baseFare) {
        super(id);
        
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Flight number cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Flight number cannot be empty");
        }
        
        if (departure == null || destination == null) {
            System.out.println(Entity.STUDENT_ID + " - Error: Departure and destination cannot be null");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Departure and destination cannot be null");
        }
        
        if (baseFare <= 0) {
            System.out.println(Entity.STUDENT_ID + " - Error: Base fare must be greater than 0");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Base fare must be greater than 0");
        }
        
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
        System.out.println(Entity.STUDENT_ID + " - Flight created: " + flightNumber + " from " + departure.getCode() + " to " + destination.getCode() + " - Base Fare: RWF " + baseFare);
    }
    
    public String getFlightNumber() { return flightNumber; }
    public Airport getDeparture() { return departure; }
    public Airport getDestination() { return destination; }
    public double getBaseFare() { return baseFare; }
}

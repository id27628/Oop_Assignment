package Id_27628.Q2;

public class Airline extends Entity {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;
    
    public Airline(int id, String airlineName, String airlineCode, String contactEmail) {
        super(id);
        
        if (airlineName == null || airlineName.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Airline name cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Airline name cannot be empty");
        }
        
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) {
            System.out.println(Entity.STUDENT_ID + " - Error: Airline code must be 2-4 letters");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Airline code must be 2-4 letters");
        }
        
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println(Entity.STUDENT_ID + " - Error: Please enter a valid email");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Please enter a valid email");
        }
        
        this.airlineName = airlineName;
        this.airlineCode = airlineCode.toUpperCase();
        this.contactEmail = contactEmail;
        System.out.println(Entity.STUDENT_ID + " - Airline created: " + airlineName + " (" + airlineCode + ") - " + contactEmail);
    }
    
    public String getAirlineName() { return airlineName; }
    public String getAirlineCode() { return airlineCode; }
    public String getContactEmail() { return contactEmail; }
}

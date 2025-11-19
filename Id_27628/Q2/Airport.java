package Id_27628.Q2;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;
    
    public Airport(int id, String airportName, String code, String location) {
        super(id);
        
        if (airportName == null || airportName.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Airport name cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Airport name cannot be empty");
        }
        
        if (code == null || !code.matches("[A-Z]{3}")) {
            System.out.println(Entity.STUDENT_ID + " - Error: Airport code must be 3 uppercase letters");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Airport code must be 3 uppercase letters");
        }
        
        if (location == null || location.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Location cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Location cannot be empty");
        }
        
        this.airportName = airportName;
        this.code = code;
        this.location = location;
        System.out.println(Entity.STUDENT_ID + " - Airport created: " + airportName + " (" + code + ") at " + location);
    }
    
    public String getAirportName() { return airportName; }
    public String getCode() { return code; }
    public String getLocation() { return location; }
}

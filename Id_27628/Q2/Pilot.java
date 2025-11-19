package Id_27628.Q2;

public class Pilot extends Entity {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;
    
    public Pilot(int id, String pilotName, String licenseNumber, int experienceYears) {
        super(id);
        
        if (pilotName == null || pilotName.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Pilot name cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Pilot name cannot be empty");
        }
        
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: License number cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: License number cannot be empty");
        }
        
        if (experienceYears < 2) {
            System.out.println(Entity.STUDENT_ID + " - Error: Pilot must have at least 2 years experience");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Pilot must have at least 2 years experience");
        }
        
        this.pilotName = pilotName;
        this.licenseNumber = licenseNumber;
        this.experienceYears = experienceYears;
        System.out.println(Entity.STUDENT_ID + " - Pilot created: " + pilotName + " (License: " + licenseNumber + ", Experience: " + experienceYears + " years)");
    }
    
    public String getPilotName() { return pilotName; }
    public String getLicenseNumber() { return licenseNumber; }
    public int getExperienceYears() { return experienceYears; }
}

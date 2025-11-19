package Id_27628.Q2;

public class CabinCrew extends Entity {
    private String crewName;
    private String role;
    private String shift;
    
    public CabinCrew(int id, String crewName, String role, String shift) {
        super(id);
        
        if (crewName == null || crewName.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Crew name cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Crew name cannot be empty");
        }
        
        if (role == null || role.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Role cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Role cannot be empty");
        }
        
        if (!shift.equals("Day") && !shift.equals("Night")) {
            System.out.println(Entity.STUDENT_ID + " - Error: Shift must be 'Day' or 'Night'");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Shift must be 'Day' or 'Night'");
        }
        
        this.crewName = crewName;
        this.role = role;
        this.shift = shift;
        System.out.println(Entity.STUDENT_ID + " - Cabin Crew created: " + crewName + " - " + role + " (" + shift + " shift)");
    }
    
    public String getCrewName() { return crewName; }
    public String getRole() { return role; }
    public String getShift() { return shift; }
}
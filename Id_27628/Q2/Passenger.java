package Id_27628.Q2;

public class Passenger extends Entity {
    private String passengerName;
    private int age;
    private String gender;
    private String contact;
    
    public Passenger(int id, String passengerName, int age, String gender, String contact) {
        super(id);
        
        if (passengerName == null || passengerName.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Passenger name cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Passenger name cannot be empty");
        }
        
        if (age <= 0) {
            System.out.println(Entity.STUDENT_ID + " - Error: Age must be greater than 0");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Age must be greater than 0");
        }
        
        if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other")) {
            System.out.println(Entity.STUDENT_ID + " - Error: Gender must be Male, Female, or Other");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Gender must be Male, Female, or Other");
        }
        
        if (contact == null || contact.trim().isEmpty()) {
            System.out.println(Entity.STUDENT_ID + " - Error: Contact information cannot be empty");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Contact information cannot be empty");
        }
        
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        System.out.println(Entity.STUDENT_ID + " - Passenger created: " + passengerName + " (" + age + " years, " + gender + ") - Contact: " + contact);
    }
    
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContact() { return contact; }
}

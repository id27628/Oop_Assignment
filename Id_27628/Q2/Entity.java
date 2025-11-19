package Id_27628.Q2;

import java.util.Date;

public class Entity {
    public static final String STUDENT_ID = "27628";
    private int id;
    private Date createdDate;
    private Date updatedDate;
    
    public Entity(int id) {
        if (id <= 0) {
            System.out.println(Entity.STUDENT_ID + " - Error: ID must be greater than 0");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: ID must be greater than 0");
        }
        this.id = id;
        this.createdDate = new Date();
        this.updatedDate = new Date();
        System.out.println(Entity.STUDENT_ID + " - Entity created with ID: " + id);
    }
    
    public int getId() { return id; }
    public Date getCreatedDate() { return createdDate; }
    public Date getUpdatedDate() { return updatedDate; }
    
    public void setUpdatedDate(Date updatedDate) {
        if (updatedDate == null) {
            System.out.println(Entity.STUDENT_ID + " - Error: Updated date cannot be null");
            throw new IllegalArgumentException(Entity.STUDENT_ID + " - Error: Updated date cannot be null");
        }
        this.updatedDate = updatedDate;
    }
}

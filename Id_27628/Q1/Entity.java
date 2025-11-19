package Id_27628.Q1;
import java.util.Date;

public class Entity {
    private int id;
    private Date createdDate;
    private Date updatedDate;
    
    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) throw new IllegalArgumentException("27628 - Error: ID must be greater than 0");
        if (createdDate == null || updatedDate == null) throw new IllegalArgumentException("27628 - Error: Dates cannot be null");
        
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        System.out.println("27628 - Entity created with ID: " + id);
    }
    
    public int getId() { return id; }
    public Date getCreatedDate() { return createdDate; }
    public Date getUpdatedDate() { return updatedDate; }
}
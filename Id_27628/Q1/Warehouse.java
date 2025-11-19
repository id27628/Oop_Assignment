package Id_27628.Q1;
import java.util.Date;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;
    
    public Warehouse(int id, Date createdDate, Date updatedDate, 
                    String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        
        if (contactNumber == null || !contactNumber.matches("\\d{10}")) 
            throw new IllegalArgumentException("27628 - Error: Contact number must be exactly 10 digits");
        
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
        System.out.println("27628 - Warehouse created: " + warehouseName);
    }
    
    public String getWarehouseName() { return warehouseName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }
}
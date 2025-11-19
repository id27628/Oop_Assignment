  package Id_27628.Q1;
import java.util.Date;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;
    
    public Category(int id, Date createdDate, Date updatedDate, 
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        
        if (categoryCode == null || categoryCode.length() < 3) 
            throw new IllegalArgumentException("27628 - Error: Category code must be at least 3 characters");
        if (!categoryCode.matches("^[a-zA-Z0-9]*$")) 
            throw new IllegalArgumentException("27628 - Error: Category code must be alphanumeric");
        
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
        System.out.println("27628 - Category created: " + categoryName + " (" + categoryCode + ")");
    }
    
    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }
}
package Id_27628.Q1;
import java.util.Date;

public class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;
    
    public StockItem(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit);
        
        if (quantityAvailable < 0) throw new IllegalArgumentException("27628 - Error: Quantity available cannot be negative");
        if (reorderLevel < 0) throw new IllegalArgumentException("27628 - Error: Reorder level cannot be negative");
        
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
        System.out.println("27628 - StockItem created - Available: " + quantityAvailable + ", Reorder at: " + reorderLevel);
    }
    
    public int getQuantityAvailable() { return quantityAvailable; }
    public int getReorderLevel() { return reorderLevel; }
}
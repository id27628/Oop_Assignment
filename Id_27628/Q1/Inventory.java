package Id_27628.Q1;
import java.util.Date;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;
    
    public Inventory(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    Date purchaseDate, int purchasedQuantity, String purchaseSupplier,
                    Date saleDate, int soldQuantity, String customerName,
                    int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
              purchaseDate, purchasedQuantity, purchaseSupplier, saleDate, soldQuantity, customerName);
        
        if (totalItems < 0) throw new IllegalArgumentException("27628 - Error: Total items cannot be negative");
        if (stockValue < 0) throw new IllegalArgumentException("27628 - Error: Stock value cannot be negative");
        
        this.totalItems = totalItems;
        this.stockValue = stockValue;
        System.out.println("27628 - Inventory updated - Total items: " + totalItems + ", Value: $" + stockValue);
    }
    
    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }
}
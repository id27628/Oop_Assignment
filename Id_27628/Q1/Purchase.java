package Id_27628.Q1;
import java.util.Date;

public class Purchase extends StockItem {
    private Date purchaseDate;
    private int purchasedQuantity;
    private String purchaseSupplier;
    
    public Purchase(int id, Date createdDate, Date updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit,
                   int quantityAvailable, int reorderLevel,
                   Date purchaseDate, int purchasedQuantity, String purchaseSupplier) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        
        if (purchaseDate == null) throw new IllegalArgumentException("27628 - Error: Purchase date cannot be null");
        if (purchasedQuantity <= 0) throw new IllegalArgumentException("27628 - Error: Purchased quantity must be greater than 0");
        
        this.purchaseDate = purchaseDate;
        this.purchasedQuantity = purchasedQuantity;
        this.purchaseSupplier = purchaseSupplier;
        System.out.println("27628 - Purchase recorded: " + purchasedQuantity + " items");
    }
    
    public Date getPurchaseDate() { return purchaseDate; }
    public int getPurchasedQuantity() { return purchasedQuantity; }
    public String getPurchaseSupplier() { return purchaseSupplier; }
}
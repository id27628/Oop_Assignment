package Id_27628.Q1;
import java.util.Date;

public class Sale extends Purchase {
    private Date saleDate;
    private int soldQuantity;
    private String customerName;
    
    public Sale(int id, Date createdDate, Date updatedDate,
               String warehouseName, String location, String contactNumber,
               String categoryName, String categoryCode,
               String supplierName, String supplierEmail, String supplierPhone,
               String productName, double unitPrice, int stockLimit,
               int quantityAvailable, int reorderLevel,
               Date purchaseDate, int purchasedQuantity, String purchaseSupplier,
               Date saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
              purchaseDate, purchasedQuantity, purchaseSupplier);
        
        if (saleDate == null) throw new IllegalArgumentException("27628 - Error: Sale date cannot be null");
        if (soldQuantity <= 0) throw new IllegalArgumentException("27628 - Error: Sold quantity must be greater than 0");
        
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
        System.out.println("27628 - Sale recorded: " + soldQuantity + " items to " + customerName);
    }
    
    public Date getSaleDate() { return saleDate; }
    public int getSoldQuantity() { return soldQuantity; }
    public String getCustomerName() { return customerName; }
}
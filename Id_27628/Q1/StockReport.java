package Id_27628.Q1;
import java.util.Date;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class StockReport extends Inventory {
    private Date reportDate;
    private String remarks;
    
    public StockReport(int id, Date createdDate, Date updatedDate,
                      String warehouseName, String location, String contactNumber,
                      String categoryName, String categoryCode,
                      String supplierName, String supplierEmail, String supplierPhone,
                      String productName, double unitPrice, int stockLimit,
                      int quantityAvailable, int reorderLevel,
                      Date purchaseDate, int purchasedQuantity, String purchaseSupplier,
                      Date saleDate, int soldQuantity, String customerName,
                      int totalItems, double stockValue,
                      Date reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
              purchaseDate, purchasedQuantity, purchaseSupplier, saleDate, soldQuantity, customerName,
              totalItems, stockValue);
        
        this.reportDate = reportDate;
        this.remarks = remarks;
    }
    
    public void generateReport() {
        StringBuilder out = new StringBuilder();
        out.append("27628 - === STOCK MANAGEMENT REPORT ===\n");
        out.append("27628 - Report Date: " + reportDate + "\n");
        out.append("27628 - Warehouse: " + getWarehouseName() + ", Location: " + getLocation() + "\n");
        out.append("27628 - Product: " + getProductName() + ", Category: " + getCategoryName() + "\n");
        out.append("27628 - Supplier: " + getSupplierName() + "\n");
        out.append("27628 - Unit Price: $" + getUnitPrice() + "\n");
        out.append("27628 - Available: " + getQuantityAvailable() + ", Reorder Level: " + getReorderLevel() + "\n");
        out.append("27628 - Purchased: " + getPurchasedQuantity() + ", Sold: " + getSoldQuantity() + "\n");
        out.append("27628 - Total Items: " + getTotalItems() + ", Stock Value: $" + getStockValue() + "\n");
        out.append("27628 - Remarks: " + remarks + "\n");
        out.append("27628 - ===================================\n");

        // print to console
        System.out.print(out.toString());

        // save to file
        String path = "Id_27628\\Q1\\stock-report-" + getId() + ".txt";
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write(out.toString());
            System.out.println("27628 - Report saved to " + path);
        } catch (IOException e) {
            System.err.println("27628 - Failed to save report: " + e.getMessage());
        }
    }
    
    public Date getReportDate() { return reportDate; }
    public String getRemarks() { return remarks; }
}
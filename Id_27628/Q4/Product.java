package Id_27628.Q4;

public class Product extends Entity {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, String productName, double unitPrice, int quantity) throws ProcurementDataException {
        super(id);
        setProductName(productName);
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) throws ProcurementDataException {
        if (productName == null || productName.trim().isEmpty()) {
            throw new ProcurementDataException("Product name cannot be empty");
        }
        this.productName = productName.trim();
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) throws ProcurementDataException {
        if (unitPrice <= 0) {
            throw new ProcurementDataException("Unit price must be greater than 0");
        }
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) throws ProcurementDataException {
        if (quantity < 0) {
            throw new ProcurementDataException("Quantity must be non-negative");
        }
        this.quantity = quantity;
    }
}

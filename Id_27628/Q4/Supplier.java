package Id_27628.Q4;

public class Supplier extends Entity {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, String supplierName, String supplierTIN, String contact) throws ProcurementDataException {
        super(id);
        setSupplierName(supplierName);
        setSupplierTIN(supplierTIN);
        setContact(contact);
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) throws ProcurementDataException {
        if (supplierName == null || supplierName.trim().isEmpty()) {
            throw new ProcurementDataException("Supplier name cannot be empty");
        }
        this.supplierName = supplierName.trim();
    }

    public String getSupplierTIN() {
        return supplierTIN;
    }

    public void setSupplierTIN(String supplierTIN) throws ProcurementDataException {
        if (supplierTIN == null || !isValidTIN(supplierTIN.trim())) {
            throw new ProcurementDataException("Supplier TIN must be exactly 9 digits");
        }
        this.supplierTIN = supplierTIN.trim();
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) throws ProcurementDataException {
        if (contact == null || !isValidPhone(contact.trim())) {
            throw new ProcurementDataException("Phone must be exactly 10 digits");
        }
        this.contact = contact.trim();
    }

    private boolean isValidTIN(String tin) {
        return tin.matches("\\d{9}");
    }

    private boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }
}

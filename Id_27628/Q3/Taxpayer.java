package Id_27628.Q3;

public class Taxpayer extends Entity {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, String tin, String taxpayerName, String address) throws TaxDataException {
        super(id);
        setTin(tin);
        setTaxpayerName(taxpayerName);
        setAddress(address);
    }

    public String getTin() {
        return tin;
    }

    public void setTin(String tin) throws TaxDataException {
        if (tin == null || !isValidTIN(tin.trim())) {
            throw new TaxDataException("TIN must be exactly 9 digits");
        }
        this.tin = tin.trim();
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public void setTaxpayerName(String taxpayerName) throws TaxDataException {
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) {
            throw new TaxDataException("Taxpayer name cannot be empty");
        }
        this.taxpayerName = taxpayerName.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) throws TaxDataException {
        if (address == null || address.trim().isEmpty()) {
            throw new TaxDataException("Address cannot be empty");
        }
        this.address = address.trim();
    }

    private boolean isValidTIN(String tin) {
        return tin.matches("\\d{9}");
    }
}

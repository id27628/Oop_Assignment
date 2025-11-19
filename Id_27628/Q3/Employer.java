package Id_27628.Q3;

public class Employer extends Taxpayer {
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, String tin, String taxpayerName, String address, 
                   String employerName, String employerTIN, String contact) throws TaxDataException {
        super(id, tin, taxpayerName, address);
        setEmployerName(employerName);
        setEmployerTIN(employerTIN);
        setContact(contact);
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) throws TaxDataException {
        if (employerName == null || employerName.trim().isEmpty()) {
            throw new TaxDataException("Employer name cannot be empty");
        }
        this.employerName = employerName.trim();
    }

    public String getEmployerTIN() {
        return employerTIN;
    }

    public void setEmployerTIN(String employerTIN) throws TaxDataException {
        if (employerTIN == null || !isValidTIN(employerTIN.trim())) {
            throw new TaxDataException("Employer TIN must be exactly 9 digits");
        }
        this.employerTIN = employerTIN.trim();
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) throws TaxDataException {
        if (contact == null || !isValidPhone(contact.trim())) {
            throw new TaxDataException("Phone must be exactly 10 digits");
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

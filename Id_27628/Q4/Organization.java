package Id_27628.Q4;

import java.util.regex.Pattern;

public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, String orgName, String address, String contactEmail) throws ProcurementDataException {
        super(id);
        setOrgName(orgName);
        setAddress(address);
        setContactEmail(contactEmail);
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) throws ProcurementDataException {
        if (orgName == null || orgName.trim().isEmpty()) {
            throw new ProcurementDataException("Organization name cannot be empty");
        }
        this.orgName = orgName.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) throws ProcurementDataException {
        if (address == null || address.trim().isEmpty()) {
            throw new ProcurementDataException("Address cannot be empty");
        }
        this.address = address.trim();
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) throws ProcurementDataException {
        if (contactEmail == null || !isValidEmail(contactEmail.trim())) {
            throw new ProcurementDataException("Please enter a valid email");
        }
        this.contactEmail = contactEmail.trim();
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                           "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(emailRegex, email);
    }
}

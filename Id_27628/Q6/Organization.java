package Id_27628.Q6;

import java.util.regex.Pattern;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, String orgName, String orgCode, String rssbNumber, String contactEmail) throws PayrollDataException {
        super(id);
        setOrgName(orgName);
        setOrgCode(orgCode);
        setRssbNumber(rssbNumber);
        setContactEmail(contactEmail);
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) throws PayrollDataException {
        if (orgName == null || orgName.trim().isEmpty()) {
            throw new PayrollDataException("Organization name cannot be empty");
        }
        this.orgName = orgName.trim();
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setOrgCode(String orgCode) throws PayrollDataException {
        if (orgCode == null || orgCode.trim().isEmpty()) {
            throw new PayrollDataException("Organization code cannot be empty");
        }
        this.orgCode = orgCode.trim();
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public void setRssbNumber(String rssbNumber) throws PayrollDataException {
        if (rssbNumber == null || !isValidRssbNumber(rssbNumber.trim())) {
            throw new PayrollDataException("RSSB number must be exactly 8 digits");
        }
        this.rssbNumber = rssbNumber.trim();
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) throws PayrollDataException {
        if (contactEmail == null || !isValidEmail(contactEmail.trim())) {
            throw new PayrollDataException("Please enter a valid email");
        }
        this.contactEmail = contactEmail.trim();
    }

    private boolean isValidRssbNumber(String rssbNumber) {
        return rssbNumber.matches("\\d{8}");
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                           "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(emailRegex, email);
    }
}

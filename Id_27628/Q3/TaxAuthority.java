package Id_27628.Q3;

import java.util.regex.Pattern;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, String authorityName, String region, String email) throws TaxDataException {
        super(id);
        setAuthorityName(authorityName);
        setRegion(region);
        setEmail(email);
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public void setAuthorityName(String authorityName) throws TaxDataException {
        if (authorityName == null || authorityName.trim().isEmpty()) {
            throw new TaxDataException("Authority name cannot be empty");
        }
        this.authorityName = authorityName.trim();
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) throws TaxDataException {
        if (region == null || region.trim().isEmpty()) {
            throw new TaxDataException("Region cannot be empty");
        }
        this.region = region.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws TaxDataException {
        if (email == null || !isValidEmail(email.trim())) {
            throw new TaxDataException("Please enter a valid email");
        }
        this.email = email.trim();
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                           "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(emailRegex, email);
    }
}

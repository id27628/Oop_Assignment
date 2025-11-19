package Id_27628.Q3;

public class TaxCategory extends Entity {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, String categoryName, double rate, String code) throws TaxDataException {
        super(id);
        setCategoryName(categoryName);
        setRate(rate);
        setCode(code);
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) throws TaxDataException {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new TaxDataException("Category name cannot be empty");
        }
        this.categoryName = categoryName.trim();
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) throws TaxDataException {
        if (rate <= 0) {
            throw new TaxDataException("Rate must be greater than 0");
        }
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) throws TaxDataException {
        if (code == null || code.trim().length() < 3) {
            throw new TaxDataException("Code must be at least 3 characters");
        }
        this.code = code.trim();
    }
}
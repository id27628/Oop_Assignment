package Id_27628.Q3;

public class TaxDeclaration extends Entity {
    private String declarationMonth;
    private double totalIncome;

    public TaxDeclaration(int id, String declarationMonth, double totalIncome) throws TaxDataException {
        super(id);
        setDeclarationMonth(declarationMonth);
        setTotalIncome(totalIncome);
    }

    public String getDeclarationMonth() {
        return declarationMonth;
    }

    public void setDeclarationMonth(String declarationMonth) throws TaxDataException {
        if (declarationMonth == null || declarationMonth.trim().isEmpty()) {
            throw new TaxDataException("Declaration month cannot be empty");
        }
        this.declarationMonth = declarationMonth.trim();
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(double totalIncome) throws TaxDataException {
        if (totalIncome < 0) {
            throw new TaxDataException("Total income must be non-negative");
        }
        this.totalIncome = totalIncome;
    }
}

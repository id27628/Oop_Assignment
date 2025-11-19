package Id_27628.Q3;

import java.time.LocalDate;

public class TaxAssessment extends Entity {
    private LocalDate assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, LocalDate assessmentDate, double assessedTax) throws TaxDataException {
        super(id);
        setAssessmentDate(assessmentDate);
        setAssessedTax(assessedTax);
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) throws TaxDataException {
        if (assessmentDate == null) {
            throw new TaxDataException("Assessment date cannot be null");
        }
        this.assessmentDate = assessmentDate;
    }

    public double getAssessedTax() {
        return assessedTax;
    }

    public void setAssessedTax(double assessedTax) throws TaxDataException {
        if (assessedTax < 0) {
            throw new TaxDataException("Assessed tax must be non-negative");
        }
        this.assessedTax = assessedTax;
    }
}

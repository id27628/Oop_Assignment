package Id_27628.Q6;

import java.time.LocalDate;

public class PayrollPeriod extends Entity {
    private int month;
    private int year;
    private LocalDate startDate;
    private LocalDate endDate;

    public PayrollPeriod(int id, int month, int year, LocalDate startDate, LocalDate endDate) throws PayrollDataException {
        super(id);
        setMonth(month);
        setYear(year);
        setStartDate(startDate);
        setEndDate(endDate);
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) throws PayrollDataException {
        if (month < 1 || month > 12) {
            throw new PayrollDataException("Month must be between 1 and 12");
        }
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) throws PayrollDataException {
        if (year < 2000) {
            throw new PayrollDataException("Year must be 2000 or greater");
        }
        this.year = year;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) throws PayrollDataException {
        if (startDate == null) {
            throw new PayrollDataException("Start date cannot be null");
        }
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) throws PayrollDataException {
        if (endDate == null) {
            throw new PayrollDataException("End date cannot be null");
        }
        this.endDate = endDate;
    }
}
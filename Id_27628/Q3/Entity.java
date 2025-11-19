package Id_27628.Q3;

import java.time.LocalDate;

public class Entity {
    public static final String STUDENT_ID = "27628";
    protected int id;
    protected LocalDate createdDate;
    protected LocalDate updatedDate;

    public Entity(int id) throws TaxDataException {
        if (id <= 0) {
            throw new TaxDataException("ID must be greater than 0");
        }
        this.id = id;
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) throws TaxDataException {
        if (id <= 0) {
            throw new TaxDataException("ID must be greater than 0");
        }
        this.id = id;
        this.updatedDate = LocalDate.now();
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }
}
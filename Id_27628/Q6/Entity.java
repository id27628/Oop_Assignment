package Id_27628.Q6;

import java.time.LocalDate;

public class Entity {
    protected int id;
    protected LocalDate createdDate;
    protected LocalDate updatedDate;

    public Entity(int id) throws PayrollDataException {
        if (id <= 0) {
            throw new PayrollDataException("ID must be greater than 0");
        }
        this.id = id;
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) throws PayrollDataException {
        if (id <= 0) {
            throw new PayrollDataException("ID must be greater than 0");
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

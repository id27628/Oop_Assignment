package Id_27628.Q4;

import java.time.LocalDate;

public class Entity {
    protected int id;
    protected LocalDate createdDate;
    protected LocalDate updatedDate;

    public Entity(int id) throws ProcurementDataException {
        if (id <= 0) {
            throw new ProcurementDataException("ID must be greater than 0");
        }
        this.id = id;
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) throws ProcurementDataException {
        if (id <= 0) {
            throw new ProcurementDataException("ID must be greater than 0");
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

package Id_27628.Q4;

public class Inspection extends Entity {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(int id, String inspectorName, String status, String remarks) throws ProcurementDataException {
        super(id);
        setInspectorName(inspectorName);
        setStatus(status);
        setRemarks(remarks);
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public void setInspectorName(String inspectorName) throws ProcurementDataException {
        if (inspectorName == null || inspectorName.trim().isEmpty()) {
            throw new ProcurementDataException("Inspector name cannot be empty");
        }
        this.inspectorName = inspectorName.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) throws ProcurementDataException {
        if (status == null || (!status.equalsIgnoreCase("Passed") && !status.equalsIgnoreCase("Failed"))) {
            throw new ProcurementDataException("Status must be 'Passed' or 'Failed'");
        }
        this.status = status.trim();
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) throws ProcurementDataException {
        if (remarks == null) {
            throw new ProcurementDataException("Remarks cannot be null");
        }
        this.remarks = remarks.trim();
    }
}

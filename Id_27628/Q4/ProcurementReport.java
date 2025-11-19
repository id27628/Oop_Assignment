package Id_27628.Q4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class ProcurementReport extends Entity {
    private LocalDate reportDate;
    private String summary;
    private List<Invoice> invoices;

    public ProcurementReport(int id, String summary) throws ProcurementDataException {
        super(id);
        setSummary(summary);
        this.reportDate = LocalDate.now();
        this.invoices = new ArrayList<>();
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) throws ProcurementDataException {
        if (summary == null) {
            throw new ProcurementDataException("Summary cannot be null");
        }
        this.summary = summary.trim();
    }

    public void addInvoice(Invoice invoice) {
        this.invoices.add(invoice);
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Invoice invoice : invoices) {
            total += invoice.getInvoiceAmount();
        }
        return total;
    }

    public List<Invoice> getInvoices() {
        return new ArrayList<>(invoices);
    }
}

package Id_27628.Q4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String STUDENT_ID = "27628";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== PROCUREMENT MANAGEMENT SYSTEM ===");
        
        try {
            // Create Organization
            Organization organization = createOrganization();
            
            // Create Department
            Department department = createDepartment();
            
            // Create Supplier
            Supplier supplier = createSupplier();
            
            // Create Product
            Product product = createProduct();
            
            // Create Purchase Order
            PurchaseOrder purchaseOrder = createPurchaseOrder();
            
            // Create Delivery
            Delivery delivery = createDelivery();
            
            // Create Inspection
            Inspection inspection = createInspection();
            
            // Create Invoice
            Invoice invoice = createInvoice();
            
            // Create Procurement Report and add invoice
            ProcurementReport procurementReport = createProcurementReport();
            procurementReport.addInvoice(invoice);
            
            // Calculate total from report
            double totalAmount = procurementReport.calculateTotal();
            
            // Display final report
            displayFinalReport(organization, department, supplier, product, 
                             purchaseOrder, delivery, inspection, invoice, 
                             procurementReport, totalAmount);
            
        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        }
    }

    private static Organization createOrganization() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Organization ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Organization Name: ");
        String orgName = getStringInput();
        
        System.out.print(STUDENT_ID + " - Enter Organization Address: ");
        String address = getStringInput();
        
        String contactEmail;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Contact Email: ");
            contactEmail = getStringInput();
            try {
                Organization temp = new Organization(id, orgName, address, contactEmail);
                temp.setContactEmail(contactEmail);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Organization(id, orgName, address, contactEmail);
    }

    private static Department createDepartment() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Department ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Department Name: ");
        String deptName = getStringInput();
        
        String deptCode;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Department Code (alphanumeric, at least 3 chars): ");
            deptCode = getStringInput();
            try {
                Department temp = new Department(id, deptName, deptCode);
                temp.setDeptCode(deptCode);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Department(id, deptName, deptCode);
    }

    private static Supplier createSupplier() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Supplier ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Supplier Name: ");
        String supplierName = getStringInput();
        
        String supplierTIN;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Supplier TIN (9 digits): ");
            supplierTIN = getStringInput();
            try {
                Supplier temp = new Supplier(id, supplierName, supplierTIN, "1234567890");
                temp.setSupplierTIN(supplierTIN);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        String contact;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Contact Number (10 digits): ");
            contact = getStringInput();
            try {
                Supplier temp = new Supplier(id, supplierName, supplierTIN, contact);
                temp.setContact(contact);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Supplier(id, supplierName, supplierTIN, contact);
    }

    private static Product createProduct() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Product ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Product Name: ");
        String productName = getStringInput();
        
        double unitPrice;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Unit Price: ");
            unitPrice = getDoubleInput();
            try {
                Product temp = new Product(id, productName, unitPrice, 10);
                temp.setUnitPrice(unitPrice);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        int quantity;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Quantity: ");
            quantity = getIntInput();
            try {
                Product temp = new Product(id, productName, unitPrice, quantity);
                temp.setQuantity(quantity);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Product(id, productName, unitPrice, quantity);
    }

    private static PurchaseOrder createPurchaseOrder() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Purchase Order ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter PO Number: ");
        String poNumber = getStringInput();
        
        double totalAmount;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Total Amount: ");
            totalAmount = getDoubleInput();
            try {
                PurchaseOrder temp = new PurchaseOrder(id, poNumber, LocalDate.now(), totalAmount);
                temp.setTotalAmount(totalAmount);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new PurchaseOrder(id, poNumber, LocalDate.now(), totalAmount);
    }

    private static Delivery createDelivery() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Delivery ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Delivered By: ");
        String deliveredBy = getStringInput();
        
        return new Delivery(id, LocalDate.now(), deliveredBy);
    }

    private static Inspection createInspection() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Inspection ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Inspector Name: ");
        String inspectorName = getStringInput();
        
        String status;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Status (Passed/Failed): ");
            status = getStringInput();
            try {
                Inspection temp = new Inspection(id, inspectorName, status, "Good condition");
                temp.setStatus(status);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        System.out.print(STUDENT_ID + " - Enter Remarks: ");
        String remarks = getStringInput();
        
        return new Inspection(id, inspectorName, status, remarks);
    }

    private static Invoice createInvoice() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Invoice ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Invoice Number: ");
        String invoiceNo = getStringInput();
        
        double invoiceAmount;
        while (true) {
            System.out.print(STUDENT_ID + " - Enter Invoice Amount: ");
            invoiceAmount = getDoubleInput();
            try {
                Invoice temp = new Invoice(id, invoiceNo, invoiceAmount);
                temp.setInvoiceAmount(invoiceAmount);
                break;
            } catch (ProcurementDataException e) {
                System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            }
        }
        
        return new Invoice(id, invoiceNo, invoiceAmount);
    }

    private static ProcurementReport createProcurementReport() throws ProcurementDataException {
        System.out.print(STUDENT_ID + " - Enter Procurement Report ID: ");
        int id = getIntInput();
        
        System.out.print(STUDENT_ID + " - Enter Summary: ");
        String summary = getStringInput();
        
        return new ProcurementReport(id, summary);
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(STUDENT_ID + " - Error: Please enter a valid integer");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(STUDENT_ID + " - Error: Please enter a valid number");
            }
        }
    }

    private static String getStringInput() {
        return scanner.nextLine().trim();
    }

    private static void displayFinalReport(Organization organization, Department department, 
                                         Supplier supplier, Product product, 
                                         PurchaseOrder purchaseOrder, Delivery delivery, 
                                         Inspection inspection, Invoice invoice, 
                                         ProcurementReport procurementReport, 
                                         double totalAmount) {
        System.out.println(STUDENT_ID + " - === INPUT SUMMARY ===");
        System.out.println(STUDENT_ID + " - Organization ID: " + organization.getId());
        System.out.println(STUDENT_ID + " - Organization Name: " + organization.getOrgName());
        System.out.println(STUDENT_ID + " - Organization Address: " + organization.getAddress());
        System.out.println(STUDENT_ID + " - Contact Email: " + organization.getContactEmail());
        
        System.out.println(STUDENT_ID + " - Department ID: " + department.getId());
        System.out.println(STUDENT_ID + " - Department Name: " + department.getDeptName());
        System.out.println(STUDENT_ID + " - Department Code: " + department.getDeptCode());
        
        System.out.println(STUDENT_ID + " - Supplier ID: " + supplier.getId());
        System.out.println(STUDENT_ID + " - Supplier Name: " + supplier.getSupplierName());
        System.out.println(STUDENT_ID + " - Supplier TIN: " + supplier.getSupplierTIN());
        System.out.println(STUDENT_ID + " - Contact: " + supplier.getContact());
        
        System.out.println(STUDENT_ID + " - Product ID: " + product.getId());
        System.out.println(STUDENT_ID + " - Product Name: " + product.getProductName());
        System.out.println(STUDENT_ID + " - Unit Price: " + product.getUnitPrice());
        System.out.println(STUDENT_ID + " - Quantity: " + product.getQuantity());
        
        System.out.println(STUDENT_ID + " - Purchase Order ID: " + purchaseOrder.getId());
        System.out.println(STUDENT_ID + " - PO Number: " + purchaseOrder.getPoNumber());
        System.out.println(STUDENT_ID + " - Order Date: " + purchaseOrder.getOrderDate());
        System.out.println(STUDENT_ID + " - Total Amount: " + purchaseOrder.getTotalAmount());
        
        System.out.println(STUDENT_ID + " - Delivery ID: " + delivery.getId());
        System.out.println(STUDENT_ID + " - Delivery Date: " + delivery.getDeliveryDate());
        System.out.println(STUDENT_ID + " - Delivered By: " + delivery.getDeliveredBy());
        
        System.out.println(STUDENT_ID + " - Inspection ID: " + inspection.getId());
        System.out.println(STUDENT_ID + " - Inspector Name: " + inspection.getInspectorName());
        System.out.println(STUDENT_ID + " - Status: " + inspection.getStatus());
        System.out.println(STUDENT_ID + " - Remarks: " + inspection.getRemarks());
        
        System.out.println(STUDENT_ID + " - Invoice ID: " + invoice.getId());
        System.out.println(STUDENT_ID + " - Invoice Number: " + invoice.getInvoiceNo());
        System.out.println(STUDENT_ID + " - Invoice Amount: " + invoice.getInvoiceAmount());
        
        System.out.println(STUDENT_ID + " - Procurement Report ID: " + procurementReport.getId());
        System.out.println(STUDENT_ID + " - Report Date: " + procurementReport.getReportDate());
        System.out.println(STUDENT_ID + " - Summary: " + procurementReport.getSummary());
        System.out.println(STUDENT_ID + " - Calculated Total: " + totalAmount);
        
        System.out.println(STUDENT_ID + " - =========================");
        System.out.println(STUDENT_ID + " - Organization created: " + organization.getOrgName());
        System.out.println(STUDENT_ID + " - Department created: " + department.getDeptName() + " (" + department.getDeptCode() + ")");
        System.out.println(STUDENT_ID + " - Supplier created: " + supplier.getSupplierName() + " - TIN: " + supplier.getSupplierTIN());
        System.out.println(STUDENT_ID + " - Product created: " + product.getProductName() + " - Price: $" + product.getUnitPrice());
        System.out.println(STUDENT_ID + " - Purchase Order created: " + purchaseOrder.getPoNumber() + " - Amount: $" + purchaseOrder.getTotalAmount());
        System.out.println(STUDENT_ID + " - Delivery created: Delivered by " + delivery.getDeliveredBy());
        System.out.println(STUDENT_ID + " - Inspection created: " + inspection.getInspectorName() + " - Status: " + inspection.getStatus());
        System.out.println(STUDENT_ID + " - Invoice created: " + invoice.getInvoiceNo() + " - Amount: $" + invoice.getInvoiceAmount());
        System.out.println(STUDENT_ID + " - Procurement Report created - Total: $" + totalAmount);
    }
}
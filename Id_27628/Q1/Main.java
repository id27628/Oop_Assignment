package Id_27628.Q1;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Date currentDate = new Date();
        
        System.out.println("27628 - === STOCK MANAGEMENT SYSTEM ===");
        
        // Get user input with validation loops to avoid exceptions
        int id = readInt(scanner, "27628 - Enter Product ID: ", 1);

        System.out.print("27628" + ""+"- Enter Warehouse Name: ");
        String warehouseName = scanner.nextLine();

        System.out.print("27628 - Enter Location: ");
        String location = scanner.nextLine();

        String contactNumber = readPhone(scanner, "27628 - Enter Contact Number (10 digits): ");

        System.out.print("27628 - Enter Category Name: ");
        String categoryName = scanner.nextLine();

        String categoryCode = readCategoryCode(scanner, "27628 - Enter Category Code: ");

        System.out.print("27628 - Enter Supplier Name: ");
        String supplierName = scanner.nextLine();

        String supplierEmail = readEmail(scanner, "27628 - Enter Supplier Email: ");

        String supplierPhone = readPhone(scanner, "27628 - Enter Supplier Phone: ");

        System.out.print("27628 - Enter Product Name: ");
        String productName = scanner.nextLine();

        double unitPrice = readDouble(scanner, "27628 - Enter Unit Price: ", 0.01);

        int stockLimit = readInt(scanner, "27628 - Enter Stock Limit: ", 0);

        int quantityAvailable = readInt(scanner, "27628 - Enter Quantity Available: ", 0);

        int reorderLevel = readInt(scanner, "27628 - Enter Reorder Level: ", 0);

        int purchasedQuantity = readInt(scanner, "27628 - Enter Purchased Quantity: ", 1);

        System.out.print("27628 - Enter Customer Name: ");
        String customerName = scanner.nextLine();

        int soldQuantity = readInt(scanner, "27628 - Enter Sold Quantity: ", 1);

        int totalItems = readInt(scanner, "27628 - Enter Total Items: ", 0);

        double stockValue = readDouble(scanner, "27628 - Enter Stock Value: ", 0.0);

        System.out.print("27628 - Enter Remarks: ");
        String remarks = scanner.nextLine();
        
        // Display a full summary of the inputs the user provided
        StringBuilder inputSummary = new StringBuilder();
        inputSummary.append("27628 - === INPUT SUMMARY ===\n");
        inputSummary.append("27628 - Product ID: " + id + "\n");
        inputSummary.append("27628 - Warehouse Name: " + warehouseName + "\n");
        inputSummary.append("27628 - Location: " + location + "\n");
        inputSummary.append("27628 - Warehouse Contact: " + contactNumber + "\n");
        inputSummary.append("27628 - Category Name: " + categoryName + "\n");
        inputSummary.append("27628 - Category Code: " + categoryCode + "\n");
        inputSummary.append("27628 - Supplier Name: " + supplierName + "\n");
        inputSummary.append("27628 - Supplier Email: " + supplierEmail + "\n");
        inputSummary.append("27628 - Supplier Phone: " + supplierPhone + "\n");
        inputSummary.append("27628 - Product Name: " + productName + "\n");
        inputSummary.append("27628 - Unit Price: " + unitPrice + "\n");
        inputSummary.append("27628 - Stock Limit: " + stockLimit + "\n");
        inputSummary.append("27628 - Quantity Available: " + quantityAvailable + "\n");
        inputSummary.append("27628 - Reorder Level: " + reorderLevel + "\n");
        inputSummary.append("27628 - Purchased Quantity: " + purchasedQuantity + "\n");
        inputSummary.append("27628 - Customer Name: " + customerName + "\n");
        inputSummary.append("27628 - Sold Quantity: " + soldQuantity + "\n");
        inputSummary.append("27628 - Total Items: " + totalItems + "\n");
        inputSummary.append("27628 - Stock Value: " + stockValue + "\n");
        inputSummary.append("27628 - Remarks: " + remarks + "\n");
        inputSummary.append("27628 - =========================\n");
        System.out.print(inputSummary.toString());

        // Create StockReport
        StockReport report = new StockReport(
            id, currentDate, currentDate,
            warehouseName, location, contactNumber,
            categoryName, categoryCode,
            supplierName, supplierEmail, supplierPhone,
            productName, unitPrice, stockLimit,
            quantityAvailable, reorderLevel,
            currentDate, purchasedQuantity, supplierName,
            currentDate, soldQuantity, customerName,
            totalItems, stockValue,
            currentDate, remarks
        );
        
        // Generate report
        System.out.println("\n27628 - === GENERATING FINAL REPORT ===");
        report.generateReport();
        
        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt, int minInclusive) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine();
                value = Integer.parseInt(line.trim());
                if (value < minInclusive) {
                    System.out.println("27628 - Error: value must be >= " + minInclusive);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("27628 - Error: please enter a valid integer");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt, double minExclusiveOrInclusive) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine();
                value = Double.parseDouble(line.trim());
                if (value < minExclusiveOrInclusive) {
                    System.out.println("27628 - Error: value must be >= " + minExclusiveOrInclusive);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("27628 - Error: please enter a valid number");
            }
        }
    }

    private static String readPhone(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String val = scanner.nextLine().trim();
            if (val.matches("\\d{10}")) return val;
            System.out.println("27628 - Error: phone must be exactly 10 digits");
        }
    }

    private static String readEmail(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String val = scanner.nextLine().trim();
            if (val.contains("@") && val.indexOf('@') > 0 && val.indexOf('@') < val.length()-1) return val;
            System.out.println("27628 - Error: please enter a valid email");
        }
    }

    private static String readCategoryCode(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String val = scanner.nextLine().trim();
            if (val.length() >= 3 && val.matches("^[a-zA-Z0-9]*$")) return val;
            System.out.println("27628 - Error: Category code must be alphanumeric and at least 3 characters");
        }
    }
}
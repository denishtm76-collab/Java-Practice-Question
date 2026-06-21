package Question15;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

class PayrollSystem {
    private final ArrayList<Employee> staffList;

    PayrollSystem() {
        staffList = new ArrayList<>();
    }

    public void addEmployee(Employee emp) {
        staffList.add(emp);
    }

    public void exportPayrollReport(String targetFileName) {
        // Try-with-resources handles opening and safe closing of text file streams
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(targetFileName))) {

            writer.write("================================================"); writer.newLine();
            writer.write("         OFFICIAL SYSTEM PAYROLL REPORT         "); writer.newLine();
            writer.write("================================================"); writer.newLine();
            writer.write(String.format("%-8s | %-15s | %-12s | %-10s%n", "ID", "Name", "Type", "Net Pay"));
            writer.write("------------------------------------------------"); writer.newLine();

            double totalCompanyExpense = 0.0;

            // Iterate across the list polymorphically
            for (Employee emp : staffList) {
                double netPay = emp.calculatePay();
                totalCompanyExpense += netPay;

                String profileType = emp.getClass().getSimpleName().equals("FullTimeEmployee") ? "Full-Time" : "Contractor";

                // Format the data cleanly into columns
                writer.write(String.format("%-8s | %-15s | %-12s | $%,10.2f%n",
                        emp.getEmployeeId(), emp.getName(), profileType, netPay));
            }

            writer.write("------------------------------------------------"); writer.newLine();
            writer.write(String.format("TOTAL DISBURSED PAYROLL CAPITAL: $%,.2f%n", totalCompanyExpense));

            System.out.println("Success: Automated payroll sheet successfully written to '" + targetFileName + "'.");

        } catch (IOException e) {
            System.err.println("Critical System Fault: Failed to save financial records: " + e.getMessage());
        }
    }
}
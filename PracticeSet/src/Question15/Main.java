package Question15;

public class Main {
    public static void main(String[] args) {
        PayrollSystem payroll = new PayrollSystem();

        // Populate the tracking ledger with a mix of employment profiles
        payroll.addEmployee(new FullTimeEmployee("Sagar Gurung", "EMP-101", 5500.00, 450.00));
        payroll.addEmployee(new Contractor("Dilip Thapa", "CON-502", 45.00, 160));
        payroll.addEmployee(new FullTimeEmployee("Asmita Bandari", "EMP-102", 6200.00, 500.00));
        payroll.addEmployee(new Contractor("Sandeep Magar", "CON-503", 75.00, 85));

        // Compile logic and export report
        payroll.exportPayrollReport("payroll_report.txt");
    }
}

package Question15;

class FullTimeEmployee extends Employee {
    private final double monthlySalary;
    private final double benefitsBonus;

    public FullTimeEmployee(String name, String employeeId, double monthlySalary, double benefitsBonus) {
        super(name, employeeId);
        this.monthlySalary = monthlySalary;
        this.benefitsBonus = benefitsBonus;
    }

    @Override
    public double calculatePay() {
        // Full-time pay combines base salary plus guaranteed benefits
        return monthlySalary + benefitsBonus;
    }
}
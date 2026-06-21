package Question15;

class Contractor extends Employee {
    private final double hourlyRate;
    private final int hoursWorked;

    public Contractor(String name, String employeeId, double hourlyRate, int hoursWorked) {
        super(name, employeeId);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        // Contractors are compensated strictly by hours logged
        return hourlyRate * hoursWorked;
    }
}
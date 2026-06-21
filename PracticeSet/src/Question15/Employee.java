package Question15;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// 1. Abstract Base Class
abstract class Employee {
    private final String name;
    private final String employeeId;

    public Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public String getName() { return name; }
    public String getEmployeeId() { return employeeId; }

    // Abstract method: Every specific worker type must calculate its own wages
    public abstract double calculatePay();
}
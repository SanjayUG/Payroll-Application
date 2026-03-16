import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private double hourlyRate;

    public Employee(int id, String name, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.hourlyRate = hourlyRate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}

class Payslip {
    private Employee employee;
    private double hoursWorked;
    private double grossPay;
    private double tax;
    private double netPay;

    public Payslip(Employee employee, double hoursWorked, double taxRate) {
        this.employee = employee;
        this.hoursWorked = hoursWorked;
        this.grossPay = employee.getHourlyRate() * hoursWorked;
        this.tax = grossPay * taxRate;
        this.netPay = grossPay - tax;
    }

    public void print() {
        System.out.println("========================================");
        System.out.println("Employee ID   : " + employee.getId());
        System.out.println("Employee Name : " + employee.getName());
        System.out.printf("Hours Worked  : %.2f%n", hoursWorked);
        System.out.printf("Hourly Rate   : %.2f%n", employee.getHourlyRate());
        System.out.printf("Gross Pay     : %.2f%n", grossPay);
        System.out.printf("Tax           : %.2f%n", tax);
        System.out.printf("Net Pay       : %.2f%n", netPay);
        System.out.println("========================================");
    }
}

public class PayrollApp {

    private static final double TAX_RATE = 0.10; // 10% tax for simplicity

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sample employees
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alice", 500.0));
        employees.add(new Employee(2, "Bob", 450.0));
        employees.add(new Employee(3, "Charlie", 600.0));

        System.out.println("=== Simple Payroll Application ===");

        for (Employee emp : employees) {
            System.out.println();
            System.out.println("Enter hours worked for " + emp.getName() + " (ID: " + emp.getId() + "): ");
            double hoursWorked = readPositiveDouble(scanner);

            Payslip payslip = new Payslip(emp, hoursWorked, TAX_RATE);
            payslip.print();
        }

        System.out.println("Payroll processing complete.");
        scanner.close();
    }

    private static double readPositiveDouble(Scanner scanner) {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                if (value < 0) {
                    System.out.print("Please enter a non-negative number: ");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please try again: ");
            }
        }
    }
}
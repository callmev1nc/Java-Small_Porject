package week6;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class Employee {
    private String name;
    private String position;
    private double hoursWorked;
    private double payRate;

    // Constructor
    public Employee(String name, String position, double hoursWorked, double payRate) {
        setName(name);
        setPosition(position);
        setHoursWorked(hoursWorked);
        setPayRate(payRate);
    }

    // Mutators with validation
    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked >= 0) {
            this.hoursWorked = hoursWorked;
        } else {
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        }
    }

    public void setPayRate(double payRate) {
        if (payRate >= 0) {
            this.payRate = payRate;
        } else {
            throw new IllegalArgumentException("Pay rate cannot be negative.");
        }
    }

    // Accessors
    public String getName() { return name; }
    public String getPosition() { return position; }
    public double getHoursWorked() { return hoursWorked; }
    public double getPayRate() { return payRate; }

    // Gross pay calculation
    public double calculateGrossPay() {
        return hoursWorked * payRate;
    }

    @Override
    public String toString() {
        return "Employee: " + name +
               "\nPosition: " + position +
               "\nHours Worked: " + hoursWorked +
               "\nPay Rate: $" + String.format("%.2f", payRate) +
               "\nGross Pay: $" + String.format("%.2f", calculateGrossPay());
    }
}

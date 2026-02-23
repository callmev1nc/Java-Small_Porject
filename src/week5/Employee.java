package week5;
/*
 * Student ID: 22068093
 * Name: Quoc Vinh Pham
 * Campus: Parra south
 * Tutor Name: Your Tutor
 * Class Day: Thursday 
 * Class Time: 12pm-2pm
 */
public class Employee {
    // Data fields
    private int staffID;
    private String firstname;
    private String surname;
    private String address;
    private int annualLeave;      
    private int longServiceLeave;  

    // === No-arg constructor ===
    public Employee() {
        staffID = -1;
        firstname = "Quoc Vinh";
        surname = "Pham";
        annualLeave = 40;
        
    }

    // === Constructor with 4 arguments ===
    public Employee(int staffID, String firstname, String surname, String address) {
        this.staffID = staffID;
        this.firstname = firstname;
        this.surname = surname;
        this.address = address;
        // leave defaults to 0
    }

    // === Getters ===
    public int getStaffID() { return staffID; }
    public String getFirstname() { return firstname; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
    public int getAnnualLeave() { return annualLeave; }
    public int getLongServiceLeave() { return longServiceLeave; }

    // === Setters ===
    public void setStaffID(int staffID) { this.staffID = staffID; }
    public void setFirstname(String firstname) { this.firstname = firstname; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setAddress(String address) { this.address = address; }
    public void setAnnualLeave(int days) { this.annualLeave = days; }
    public void setLongServiceLeave(int days) { this.longServiceLeave = days; }

    // === Request leave (days) ===
    public boolean requestLeave(int days) {
        if (days <= 0) {
            System.out.println("Days must be positive.");
            return false;
        }
        if (annualLeave >= days) {
            annualLeave -= days;
            return true;
        } else {
            return false; // not enough leave
        }
    }

    // === Display employee state ===
    public String toString() {
        return "Staff ID: " + staffID +
               "\nFirstname: " + firstname +
               "\nSurname: " + surname +
               "\nAddress: " + address +
               "\nAnnual Leave (days): " + annualLeave +
               "\nLong Service Leave (days): " + longServiceLeave;
    }
    
}

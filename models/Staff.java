package models;

import java.io.Serializable;

public class Staff extends Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private String role;
    private String department;
    private double salary;

    public Staff(String id, String name, int age, String gender, String phone, String address,
                 String role, String department, double salary) {
        super(id, name, age, gender, phone, address);
        this.role       = role;
        this.department = department;
        this.salary     = salary;
    }

    public String getStaffRole()      { return role; }
    public String getDepartment()     { return department; }
    public double getSalary()         { return salary; }
    public void   setSalary(double s) { this.salary = s; }

    @Override public String getRole() { return "Staff - " + role; }
}

package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    private String employeeId;
    private String name;
    private int    age;
    private String gender;
    private String phone;
    private String address;
    private String designation;
    private String department;
    private LocalDate joiningDate;
    private double salary;
    private double attendancePercent;
    private String status;

    public Employee(String employeeId, String name, int age, String gender, String phone, String address,
                    String designation, String department, LocalDate joiningDate,
                    double salary, double attendancePercent) {
        this.employeeId        = employeeId;
        this.name              = name;
        this.age               = age;
        this.gender            = gender;
        this.phone             = phone;
        this.address           = address;
        this.designation       = designation;
        this.department        = department;
        this.joiningDate       = joiningDate;
        this.salary            = salary;
        this.attendancePercent = attendancePercent;
        this.status            = "Active";
    }

    public String    getEmployeeId()                     { return employeeId; }
    public void      setEmployeeId(String id)            { this.employeeId = id; }
    public String    getName()                           { return name; }
    public void      setName(String n)                   { this.name = n; }
    public int       getAge()                            { return age; }
    public void      setAge(int a)                       { this.age = a; }
    public String    getGender()                         { return gender; }
    public void      setGender(String g)                 { this.gender = g; }
    public String    getPhone()                          { return phone; }
    public void      setPhone(String p)                  { this.phone = p; }
    public String    getAddress()                        { return address; }
    public void      setAddress(String a)                { this.address = a; }
    public String    getDesignation()                    { return designation; }
    public void      setDesignation(String d)            { this.designation = d; }
    public String    getDepartment()                     { return department; }
    public void      setDepartment(String d)             { this.department = d; }
    public LocalDate getJoiningDate()                    { return joiningDate; }
    public void      setJoiningDate(LocalDate d)         { this.joiningDate = d; }
    public double    getSalary()                         { return salary; }
    public void      setSalary(double s)                 { this.salary = s; }
    public double    getAttendancePercent()              { return attendancePercent; }
    public void      setAttendancePercent(double a)      { this.attendancePercent = a; }
    public String    getStatus()                         { return status; }
    public void      setStatus(String s)                 { this.status = s; }
    public double    getNetSalary()                      { return salary * (attendancePercent / 100.0); }
    public String    getInitials() {
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) if (!p.isEmpty()) sb.append(p.charAt(0));
        return sb.toString().toUpperCase().substring(0, Math.min(2, sb.length()));
    }
}

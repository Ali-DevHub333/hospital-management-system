package models;

import interfaces.Billable;
import interfaces.Schedulable;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// ==================== ABSTRACT BASE ====================
abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String id;
    protected String name;
    protected int age;
    protected String gender;
    protected String phone;
    protected String address;

    public Person(String id, String name, int age, String gender, String phone, String address) {
        this.id = id; this.name = name; this.age = age;
        this.gender = gender; this.phone = phone; this.address = address;
    }
    public String getId()      { return id; }
    public String getName()    { return name; }
    public int    getAge()     { return age; }
    public String getGender()  { return gender; }
    public String getPhone()   { return phone; }
    public String getAddress() { return address; }
    public void setName(String n)    { this.name = n; }
    public void setAge(int a)        { this.age = a; }
    public void setPhone(String p)   { this.phone = p; }
    public void setAddress(String a) { this.address = a; }
    public abstract String getRole();
    public String getInitials() {
        String[] parts = name.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) if (!p.isEmpty()) sb.append(p.charAt(0));
        return sb.toString().toUpperCase().substring(0, Math.min(2, sb.length()));
    }
}

package models;

import java.io.Serializable;

public abstract class Doctor extends Person {
    private static final long serialVersionUID = 1L;
    protected String specialization;
    protected String department;
    protected double consultationFee;
    protected int    experience;
    protected String availability; // "Available", "Busy"

    public Doctor(String id, String name, int age, String gender, String phone, String address,
                  String specialization, String department, double consultationFee) {
        super(id, name, age, gender, phone, address);
        this.specialization  = specialization;
        this.department      = department;
        this.consultationFee = consultationFee;
        this.experience      = 1;
        this.availability    = "Available";
    }

    public String getSpecialization()            { return specialization; }
    public String getDepartment()                { return department; }
    public double getConsultationFee()           { return consultationFee; }
    public void   setConsultationFee(double f)   { this.consultationFee = f; }
    public int    getExperience()                { return experience; }
    public void   setExperience(int e)           { this.experience = e; }
    public String getAvailability()              { return availability; }
    public void   setAvailability(String a)      { this.availability = a; }

    public abstract String getDoctorType();
    public abstract String treat();

    @Override
    public String getRole() { return "Doctor (" + getDoctorType() + ")"; }
}

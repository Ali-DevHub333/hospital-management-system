package models;

public class Surgeon extends Doctor {
    private static final long serialVersionUID = 1L;
    private String surgicalSpecialty;

    public Surgeon(String id, String name, int age, String gender, String phone, String address,
                   String specialization, String department, double consultationFee, String surgicalSpecialty) {
        super(id, name, age, gender, phone, address, specialization, department, consultationFee);
        this.surgicalSpecialty = surgicalSpecialty;
    }

    public String getSurgicalSpecialty()           { return surgicalSpecialty; }
    public void   setSurgicalSpecialty(String s)   { this.surgicalSpecialty = s; }

    @Override public String getDoctorType() { return "Surgeon"; }
    @Override public String treat() {
        return "Dr. " + name + " performs surgery specializing in " + surgicalSpecialty + ".";
    }
}

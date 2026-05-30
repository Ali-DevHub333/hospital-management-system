package models;

public class Specialist extends Doctor {
    private static final long serialVersionUID = 1L;
    private String subSpecialty;

    public Specialist(String id, String name, int age, String gender, String phone, String address,
                      String specialization, String department, double consultationFee, String subSpecialty) {
        super(id, name, age, gender, phone, address, specialization, department, consultationFee);
        this.subSpecialty = subSpecialty;
    }

    public String getSubSpecialty()           { return subSpecialty; }
    public void   setSubSpecialty(String s)   { this.subSpecialty = s; }

    @Override public String getDoctorType() { return "Specialist"; }
    @Override public String treat() {
        return "Dr. " + name + " specializes in " + subSpecialty + ".";
    }
}

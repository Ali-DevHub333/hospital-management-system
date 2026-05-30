package models;

public class GeneralDoctor extends Doctor {
    private static final long serialVersionUID = 1L;

    public GeneralDoctor(String id, String name, int age, String gender, String phone, String address,
                         String specialization, String department, double consultationFee) {
        super(id, name, age, gender, phone, address, specialization, department, consultationFee);
    }

    @Override public String getDoctorType() { return "General"; }
    @Override public String treat() {
        return "Dr. " + name + " provides general checkup and basic treatment.";
    }
}

package models;

import interfaces.Billable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Person implements Billable {
    private static final long serialVersionUID = 1L;
    private String bloodGroup;
    private String disease;
    private String assignedRoomId;
    private List<String> prescriptions;
    private double totalBill;
    private String status; // Active, Discharged
    private String admittedDate;

    public Patient(String id, String name, int age, String gender, String phone, String address,
                   String bloodGroup, String disease) {
        super(id, name, age, gender, phone, address);
        this.bloodGroup    = bloodGroup;
        this.disease       = disease;
        this.assignedRoomId = "None";
        this.prescriptions = new ArrayList<>();
        this.totalBill     = 0.0;
        this.status        = "Active";
        this.admittedDate  = java.time.LocalDate.now().toString();
    }

    public String getBloodGroup()               { return bloodGroup; }
    public void   setBloodGroup(String bg)      { this.bloodGroup = bg; }
    public String getDisease()                  { return disease; }
    public void   setDisease(String d)          { this.disease = d; }
    public String getAssignedRoomId()           { return assignedRoomId; }
    public void   setAssignedRoomId(String r)   { this.assignedRoomId = r; }
    public List<String> getPrescriptions()      { return prescriptions; }
    public void   addPrescription(String p)     { prescriptions.add(p); }
    public double getTotalBill()                { return totalBill; }
    public void   addToBill(double amount)      { this.totalBill += amount; }
    public void   setTotalBill(double amount)   { this.totalBill = amount; }
    public String getStatus()                   { return status; }
    public void   setStatus(String s)           { this.status = s; }
    public String getAdmittedDate()             { return admittedDate; }
    public void   setAdmittedDate(String d)     { this.admittedDate = d; }

    @Override public String getRole() { return "Patient"; }

    @Override
    public double calculateBill() {
        double roomCharge = "None".equals(assignedRoomId) ? 0 : 500;
        return 300 + roomCharge + totalBill;
    }

    @Override
    public String getBillDetails() {
        return String.format("Patient: %s (%s)\nConsultation: $300\nRoom Charges: %s\nMedicines/Others: $%.2f\nTotal: $%.2f",
                name, id,
                "None".equals(assignedRoomId) ? "$0" : "$500",
                totalBill, calculateBill());
    }
}

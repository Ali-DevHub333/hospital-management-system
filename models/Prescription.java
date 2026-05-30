package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Prescription implements Serializable {
    private static final long serialVersionUID = 1L;
    private String    prescriptionId;
    private String    patientId;
    private String    patientName;
    private String    doctorId;
    private String    doctorName;
    private String    diagnosisId;
    private String    medicineName;
    private String    dosage;
    private int       durationDays;
    private int       quantity;
    private double    cost;
    private double    discount;
    private LocalDate prescribedDate;

    public Prescription(String prescriptionId, String patientId, String patientName,
                        String doctorId, String doctorName, String diagnosisId,
                        String medicineName, String dosage, int durationDays,
                        int quantity, double cost, double discount, LocalDate prescribedDate) {
        this.prescriptionId = prescriptionId;
        this.patientId      = patientId;
        this.patientName    = patientName;
        this.doctorId       = doctorId;
        this.doctorName     = doctorName;
        this.diagnosisId    = diagnosisId;
        this.medicineName   = medicineName;
        this.dosage         = dosage;
        this.durationDays   = durationDays;
        this.quantity       = quantity;
        this.cost           = cost;
        this.discount       = discount;
        this.prescribedDate = prescribedDate;
    }

    public String    getPrescriptionId()             { return prescriptionId; }
    public String    getPatientId()                  { return patientId; }
    public String    getPatientName()                { return patientName; }
    public String    getDoctorId()                   { return doctorId; }
    public String    getDoctorName()                 { return doctorName; }
    public String    getDiagnosisId()                { return diagnosisId; }
    public String    getMedicineName()               { return medicineName; }
    public String    getDosage()                     { return dosage; }
    public int       getDurationDays()               { return durationDays; }
    public int       getQuantity()                   { return quantity; }
    public double    getCost()                       { return cost; }
    public double    getDiscount()                   { return discount; }
    public double    getNetCost()                    { return cost * quantity * (1 - discount / 100.0); }
    public LocalDate getPrescribedDate()             { return prescribedDate; }
    public void      setPrescriptionId(String id)    { this.prescriptionId = id; }
    public void      setDosage(String d)             { this.dosage = d; }
    public void      setDurationDays(int d)          { this.durationDays = d; }
}

package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Diagnosis implements Serializable {
    private static final long serialVersionUID = 1L;
    private String    diagnosisId;
    private String    patientId;
    private String    patientName;
    private String    doctorId;
    private String    doctorName;
    private LocalDate diagnosisDate;
    private String    diagnosisReport;
    private String    testName;
    private String    testResult;
    private LocalDate nextAppointmentDate;
    private double    charges;

    public Diagnosis(String diagnosisId, String patientId, String patientName,
                     String doctorId, String doctorName, LocalDate diagnosisDate,
                     String diagnosisReport, String testName, String testResult,
                     LocalDate nextAppointmentDate, double charges) {
        this.diagnosisId          = diagnosisId;
        this.patientId            = patientId;
        this.patientName          = patientName;
        this.doctorId             = doctorId;
        this.doctorName           = doctorName;
        this.diagnosisDate        = diagnosisDate;
        this.diagnosisReport      = diagnosisReport;
        this.testName             = testName;
        this.testResult           = testResult;
        this.nextAppointmentDate  = nextAppointmentDate;
        this.charges              = charges;
    }

    public String    getDiagnosisId()                    { return diagnosisId; }
    public String    getPatientId()                      { return patientId; }
    public String    getPatientName()                    { return patientName; }
    public String    getDoctorId()                       { return doctorId; }
    public String    getDoctorName()                     { return doctorName; }
    public LocalDate getDiagnosisDate()                  { return diagnosisDate; }
    public String    getDiagnosisReport()                { return diagnosisReport; }
    public String    getTestName()                       { return testName; }
    public String    getTestResult()                     { return testResult; }
    public LocalDate getNextAppointmentDate()            { return nextAppointmentDate; }
    public double    getCharges()                        { return charges; }
    public void      setDiagnosisReport(String r)       { this.diagnosisReport = r; }
    public void      setTestResult(String r)            { this.testResult = r; }
    public void      setCharges(double c)               { this.charges = c; }
    public void      setDiagnosisId(String id)          { this.diagnosisId = id; }
}

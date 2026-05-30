package models;

import interfaces.Schedulable;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Appointment implements Schedulable, Serializable {
    private static final long serialVersionUID = 1L;
    private static int counter = 2000;

    private String appointmentId;
    private String patientId;
    private String patientName;
    private String doctorId;
    private String doctorName;
    private LocalDateTime dateTime;
    private String status;
    private String notes;
    private String reason;

    public Appointment(String patientId, String patientName, String doctorId, String doctorName,
                       LocalDateTime dateTime, String reason, String notes) {
        this.appointmentId = "APT" + (++counter);
        this.patientId   = patientId;
        this.patientName = patientName;
        this.doctorId    = doctorId;
        this.doctorName  = doctorName;
        this.dateTime    = dateTime;
        this.reason      = reason;
        this.notes       = notes;
        this.status      = "Scheduled";
    }

    public String getAppointmentId() { return appointmentId; }
    public void   setAppointmentId(String id) { this.appointmentId = id; }
    public String getPatientId()     { return patientId; }
    public String getPatientName()   { return patientName; }
    public String getDoctorId()      { return doctorId; }
    public String getDoctorName()    { return doctorName; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getStatus()        { return status; }
    public void   setStatus(String s){ this.status = s; }
    public String getNotes()         { return notes; }
    public void   setNotes(String n) { this.notes = n; }
    public String getReason()        { return reason; }
    public void   setReason(String r){ this.reason = r; }

    @Override public boolean schedule(LocalDateTime dt) { this.dateTime = dt; this.status = "Scheduled"; return true; }
    @Override public boolean cancel()                   { this.status = "Cancelled"; return true; }
    @Override public String  getScheduleStatus()        { return status; }
    public void complete()                              { this.status = "Completed"; }
}

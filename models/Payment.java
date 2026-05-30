package models;

import java.io.Serializable;
import java.time.LocalDate;

public class Payment implements Serializable {
    private static final long serialVersionUID = 1L;
    private String    paymentId;
    private String    patientId;
    private String    patientName;
    private LocalDate paymentDate;
    private double    amount;
    private String    paymentType;
    private String    paymentMethod;
    private String    chequeNumber;
    private LocalDate depositDate;
    private String    status;

    public Payment(String paymentId, String patientId, String patientName, LocalDate paymentDate,
                   double amount, String paymentType, String paymentMethod,
                   String chequeNumber, LocalDate depositDate, String status) {
        this.paymentId     = paymentId;
        this.patientId     = patientId;
        this.patientName   = patientName;
        this.paymentDate   = paymentDate;
        this.amount        = amount;
        this.paymentType   = paymentType;
        this.paymentMethod = paymentMethod;
        this.chequeNumber  = chequeNumber;
        this.depositDate   = depositDate;
        this.status        = status;
    }

    public String    getPaymentId()                    { return paymentId; }
    public void      setPaymentId(String id)           { this.paymentId = id; }
    public String    getPatientId()                    { return patientId; }
    public String    getPatientName()                  { return patientName; }
    public LocalDate getPaymentDate()                  { return paymentDate; }
    public double    getAmount()                       { return amount; }
    public void      setAmount(double a)               { this.amount = a; }
    public String    getPaymentType()                  { return paymentType; }
    public String    getPaymentMethod()                { return paymentMethod; }
    public String    getChequeNumber()                 { return chequeNumber; }
    public LocalDate getDepositDate()                  { return depositDate; }
    public String    getStatus()                       { return status; }
    public void      setStatus(String s)               { this.status = s; }
}

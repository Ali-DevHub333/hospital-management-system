package ui.reports;

import services.HospitalService;
import ui.components.UITheme;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class ReportsPanel extends JPanel {
    private final HospitalService service;
    private JTextArea reportArea;

    public ReportsPanel(HospitalService service){
        this.service=service; setBackground(UITheme.BG); setLayout(new BorderLayout()); build();
    }
    private void build(){
        add(UITheme.pageHeader("Reports & Analytics","Generate system-wide reports"),BorderLayout.NORTH);
        JPanel body=new JPanel(new BorderLayout(16,16));
        body.setBackground(UITheme.BG); body.setBorder(new EmptyBorder(20,20,20,20));

        // Buttons panel
        JPanel btnPanel=new JPanel(new GridLayout(3,3,12,12));
        btnPanel.setBackground(UITheme.BG);
        btnPanel.setPreferredSize(new Dimension(0,180));
        String[] reports={"Patient Summary","Doctor Summary","Appointment Report",
                          "Revenue Report","Medicine Inventory","Employee Payroll",
                          "Diagnosis Report","Prescription Report","Full System Report"};
        for(String rpt:reports){
            JButton btn=UITheme.primaryButton(rpt);
            btn.addActionListener(e->generateReport(rpt));
            btnPanel.add(btn);
        }
        body.add(btnPanel,BorderLayout.NORTH);

        reportArea=new JTextArea();
        reportArea.setFont(UITheme.font(Font.PLAIN,13));
        reportArea.setEditable(false);
        reportArea.setBackground(UITheme.WHITE);
        reportArea.setForeground(UITheme.TEXT_PRIMARY);
        reportArea.setBorder(new EmptyBorder(16,16,16,16));
        JScrollPane sp=UITheme.scrollPane(reportArea);
        body.add(sp,BorderLayout.CENTER);
        add(body,BorderLayout.CENTER);
    }
    private void generateReport(String type){
        StringBuilder sb=new StringBuilder();
        sb.append("================================================================================\n");
        sb.append("                    HOSPITAL MANAGEMENT SYSTEM\n");
        sb.append("                         ").append(type.toUpperCase()).append("\n");
        sb.append("                    Generated: ").append(java.time.LocalDateTime.now().toString(), 0, 19).append("\n");
        sb.append("================================================================================\n\n");
        switch(type){
            case "Patient Summary":
                sb.append(String.format("Total Patients: %d\n\n",service.getAllPatients().size()));
                sb.append(String.format("%-8s %-22s %-5s %-8s %-12s %-18s %-10s\n","ID","Name","Age","Blood","Room","Disease","Bill($)"));
                sb.append("-".repeat(85)).append("\n");
                service.getAllPatients().forEach(p->sb.append(String.format("%-8s %-22s %-5d %-8s %-12s %-18s %-10.2f\n",
                    p.getId(),p.getName(),p.getAge(),p.getBloodGroup(),p.getAssignedRoomId(),p.getDisease(),p.calculateBill())));
                break;
            case "Doctor Summary":
                sb.append(String.format("Total Doctors: %d\n\n",service.getAllDoctors().size()));
                sb.append(String.format("%-8s %-22s %-12s %-20s %-10s\n","ID","Name","Type","Specialization","Fee($)"));
                sb.append("-".repeat(75)).append("\n");
                service.getAllDoctors().forEach(d->sb.append(String.format("%-8s %-22s %-12s %-20s %-10.0f\n",
                    d.getId(),d.getName(),d.getDoctorType(),d.getSpecialization(),d.getConsultationFee())));
                break;
            case "Appointment Report":
                sb.append(String.format("Total: %d | Completed: %d | Cancelled: %d\n\n",
                    service.getTotalAppointments(),service.getCompletedAppointments(),service.getCancelledAppointments()));
                sb.append(String.format("%-10s %-20s %-20s %-12s %-12s\n","ID","Patient","Doctor","Date","Status"));
                sb.append("-".repeat(76)).append("\n");
                service.getAllAppointments().forEach(a->sb.append(String.format("%-10s %-20s %-20s %-12s %-12s\n",
                    a.getAppointmentId(),a.getPatientName(),a.getDoctorName(),
                    a.getDateTime().toLocalDate(),a.getStatus())));
                break;
            case "Revenue Report":
                sb.append(String.format("Total Revenue (Paid): $%,.2f\n\n",service.getTotalRevenue()));
                sb.append(String.format("%-12s %-20s %-10s %-12s %-12s %-10s\n","Pay ID","Patient","Amount","Type","Method","Status"));
                sb.append("-".repeat(78)).append("\n");
                service.getAllPayments().forEach(p->sb.append(String.format("%-12s %-20s %-10.2f %-12s %-12s %-10s\n",
                    p.getPaymentId(),p.getPatientName(),p.getAmount(),p.getPaymentType(),p.getPaymentMethod(),p.getStatus())));
                break;
            case "Medicine Inventory":
                sb.append(String.format("Total Medicines: %d | Low Stock Alerts: %d\n\n",
                    service.getAllMedicines().size(),service.getLowStockCount()));
                sb.append(String.format("%-8s %-22s %-14s %-8s %-10s %-12s\n","ID","Name","Category","Stock","Sell($)","Expiry"));
                sb.append("-".repeat(76)).append("\n");
                service.getAllMedicines().forEach(m->sb.append(String.format("%-8s %-22s %-14s %-8d %-10.2f %-12s %s\n",
                    m.getMedicineId(),m.getMedicineName(),m.getCategory(),m.getQuantityInStock(),
                    m.getSellingPrice(),m.getExpiryDate(),m.isLowStock()?"[LOW STOCK]":"")));
                break;
            case "Employee Payroll":
                double total=service.getAllEmployees().stream().mapToDouble(e->e.getNetSalary()).sum();
                sb.append(String.format("Total Employees: %d | Total Net Payroll: PKR %,.0f\n\n",service.getAllEmployees().size(),total));
                sb.append(String.format("%-8s %-22s %-18s %-12s %-10s %-12s\n","ID","Name","Designation","Dept","Salary","Net Salary"));
                sb.append("-".repeat(84)).append("\n");
                service.getAllEmployees().forEach(e->sb.append(String.format("%-8s %-22s %-18s %-12s %-10.0f %-12.0f\n",
                    e.getEmployeeId(),e.getName(),e.getDesignation(),e.getDepartment(),e.getSalary(),e.getNetSalary())));
                sb.append("-".repeat(84)).append("\n");
                sb.append(String.format("%-62s Total: %,.0f\n","",total));
                break;
            case "Full System Report":
                generateReport("Patient Summary");
                generateReport("Doctor Summary");
                return;
            default:
                sb.append("Report data available in other sections.");
        }
        sb.append("\n\n--- End of Report ---\n");
        reportArea.setText(sb.toString());
        reportArea.setCaretPosition(0);
    }
}

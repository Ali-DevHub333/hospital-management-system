package services;

import models.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class HospitalService {
    private List<Patient>     patients     = new ArrayList<>();
    private List<Doctor>      doctors      = new ArrayList<>();
    private List<Staff>       staffList    = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();
    private List<Diagnosis>   diagnoses    = new ArrayList<>();
    private List<Prescription> prescriptions = new ArrayList<>();
    private List<Employee>    employees    = new ArrayList<>();
    private List<Medicine>    medicines    = new ArrayList<>();
    private List<Payment>     payments     = new ArrayList<>();
    private List<User>        users        = new ArrayList<>();

    public HospitalService() { seedData(); }

    // ========== SEED DEMO DATA ==========
    private void seedData() {
        // Users
        users.add(new User("U001","admin","admin123","Admin","Administrator","admin@hospital.com",true));
        users.add(new User("U002","doctor","doctor123","Doctor","Dr. Default","doctor@hospital.com",true));
        users.add(new User("U003","receptionist","rec123","Receptionist","Reception Staff","rec@hospital.com",true));

        // Doctors
        doctors.add(new GeneralDoctor("D001","Dr. Ahmed Khan",45,"Male","0300-1234567","Islamabad","General Medicine","General OPD",500));
        doctors.add(new Surgeon("D002","Dr. Sara Malik",38,"Female","0311-2345678","Rawalpindi","Cardiac Surgery","Surgery",2500,"Cardiac"));
        doctors.add(new Specialist("D003","Dr. Usman Ali",52,"Male","0321-3456789","Lahore","Neurology","Neurology",1800,"Brain & Spine"));
        doctors.add(new GeneralDoctor("D004","Dr. Fatima Sheikh",33,"Female","0333-4567890","Karachi","Pediatrics","Children Ward",700));
        doctors.add(new Surgeon("D005","Dr. Bilal Raza",41,"Male","0345-5678901","Islamabad","Orthopedic Surgery","Orthopedics",2200,"Joint Replacement"));
        doctors.add(new Specialist("D006","Dr. Amna Hussain",36,"Female","0355-6789012","Peshawar","Dermatology","Skin Dept",900,"Cosmetic Dermatology"));

        // Patients
        patients.add(new Patient("P001","Muhammad Tariq",35,"Male","0300-9876543","F-8 Islamabad","B+","Hypertension"));
        patients.add(new Patient("P002","Aisha Noor",28,"Female","0311-8765432","G-11 Islamabad","O+","Diabetes Type 2"));
        patients.add(new Patient("P003","Hamza Iqbal",52,"Male","0321-7654321","Rawalpindi","A-","Cardiac Arrhythmia"));
        patients.add(new Patient("P004","Sana Baig",19,"Female","0333-6543210","Lahore","AB+","Appendicitis"));
        patients.add(new Patient("P005","Zubair Ahmed",67,"Male","0345-5432109","Karachi","O-","Chronic Kidney Disease"));

        // Employees
        employees.add(new Employee("E001","Ali Raza",30,"Male","0300-1111111","Islamabad","Head Nurse","ICU",LocalDate.now().minusYears(3),55000,98));
        employees.add(new Employee("E002","Zainab Fatima",26,"Female","0311-2222222","Rawalpindi","Pharmacist","Pharmacy",LocalDate.now().minusYears(2),48000,95));
        employees.add(new Employee("E003","Kamran Shah",40,"Male","0321-3333333","Islamabad","Lab Technician","Pathology",LocalDate.now().minusYears(5),42000,92));
        employees.add(new Employee("E004","Hina Malik",32,"Female","0333-4444444","Islamabad","Radiologist","Radiology",LocalDate.now().minusYears(4),65000,97));
        employees.add(new Employee("E005","Waseem Akram",28,"Male","0345-5555555","Rawalpindi","Receptionist","OPD",LocalDate.now().minusYears(1),32000,90));

        // Medicines
        medicines.add(new Medicine("M001","Paracetamol 500mg","Analgesic","PharmaCo",500,15.0,25.0,LocalDate.now().plusYears(2)));
        medicines.add(new Medicine("M002","Amoxicillin 250mg","Antibiotic","MediLab",300,45.0,75.0,LocalDate.now().plusYears(1)));
        medicines.add(new Medicine("M003","Metformin 850mg","Antidiabetic","GlucoPharm",200,30.0,55.0,LocalDate.now().plusMonths(18)));
        medicines.add(new Medicine("M004","Atenolol 50mg","Beta Blocker","CardioMed",150,22.0,40.0,LocalDate.now().plusYears(3)));
        medicines.add(new Medicine("M005","Omeprazole 20mg","PPI","GastroPharma",10,18.0,35.0,LocalDate.now().plusMonths(8)));
        medicines.add(new Medicine("M006","Diclofenac 75mg","NSAID","PainAway",250,12.0,22.0,LocalDate.now().plusYears(2)));

        // Appointments
        appointments.add(new Appointment("P001","Muhammad Tariq","D001","Dr. Ahmed Khan",
                LocalDateTime.now().plusDays(1),"Routine Checkup","BP monitoring"));
        appointments.add(new Appointment("P002","Aisha Noor","D003","Dr. Usman Ali",
                LocalDateTime.now().plusDays(2),"Headache","MRI required"));
        appointments.add(new Appointment("P003","Hamza Iqbal","D002","Dr. Sara Malik",
                LocalDateTime.now().minusDays(1),"Chest Pain","ECG done"));
        appointments.get(2).complete();
        appointments.add(new Appointment("P004","Sana Baig","D004","Dr. Fatima Sheikh",
                LocalDateTime.now().plusDays(3),"Fever","Blood test ordered"));

        // Diagnoses
        diagnoses.add(new Diagnosis("DG001","P001","Muhammad Tariq","D001","Dr. Ahmed Khan",
                LocalDate.now().minusDays(5),"Essential hypertension, stage 1","Blood Pressure Test","150/95 mmHg",
                LocalDate.now().plusDays(30),500));
        diagnoses.add(new Diagnosis("DG002","P002","Aisha Noor","D003","Dr. Usman Ali",
                LocalDate.now().minusDays(3),"Tension headache","CT Scan","Normal",
                LocalDate.now().plusDays(14),1200));

        // Prescriptions
        prescriptions.add(new Prescription("RX001","P001","Muhammad Tariq","D001","Dr. Ahmed Khan",
                "DG001","Atenolol 50mg","1 tab daily",30,30,22.0,0,LocalDate.now().minusDays(5)));
        prescriptions.add(new Prescription("RX002","P002","Aisha Noor","D003","Dr. Usman Ali",
                "DG002","Paracetamol 500mg","1 tab SOS",7,14,15.0,5,LocalDate.now().minusDays(3)));

        // Payments
        payments.add(new Payment("PAY001","P001","Muhammad Tariq",LocalDate.now().minusDays(5),
                1500,"Consultation","Cash","",null,"Paid"));
        payments.add(new Payment("PAY002","P002","Aisha Noor",LocalDate.now().minusDays(3),
                2200,"Consultation","Card","",null,"Paid"));
        payments.add(new Payment("PAY003","P003","Hamza Iqbal",LocalDate.now().minusDays(1),
                5000,"Surgery Deposit","Cheque","CHQ-1234",LocalDate.now().plusDays(2),"Pending"));

        // Staff
        staffList.add(new Staff("S001","Raza Ul Haq",35,"Male","0300-7777777","Islamabad","Head Nurse","ICU",55000));
        staffList.add(new Staff("S002","Nadia Iqbal",28,"Female","0311-8888888","Rawalpindi","Ward Boy","General Ward",28000));
    }

    // ========== PATIENT CRUD ==========
    public List<Patient>  getAllPatients()             { return new ArrayList<>(patients); }
    public void           addPatient(Patient p)        { patients.add(p); }
    public boolean        deletePatient(String id)     { return patients.removeIf(p -> p.getId().equals(id)); }
    public Patient        findPatientById(String id)   { return patients.stream().filter(p->p.getId().equals(id)).findFirst().orElse(null); }
    public boolean        updatePatient(String id, Patient updated) {
        Patient p = findPatientById(id);
        if (p == null) return false;
        p.setName(updated.getName()); p.setAge(updated.getAge());
        p.setPhone(updated.getPhone()); p.setAddress(updated.getAddress());
        p.setBloodGroup(updated.getBloodGroup()); p.setDisease(updated.getDisease());
        return true;
    }

    // ========== DOCTOR CRUD ==========
    public List<Doctor>   getAllDoctors()              { return new ArrayList<>(doctors); }
    public void           addDoctor(Doctor d)          { doctors.add(d); }
    public boolean        deleteDoctor(String id)      { return doctors.removeIf(d -> d.getId().equals(id)); }
    public Doctor         findDoctorById(String id)    { return doctors.stream().filter(d->d.getId().equals(id)).findFirst().orElse(null); }

    // ========== STAFF ==========
    public List<Staff>    getAllStaff()                { return new ArrayList<>(staffList); }

    // ========== APPOINTMENT CRUD ==========
    public List<Appointment> getAllAppointments()      { return new ArrayList<>(appointments); }
    public void           addAppointment(Appointment a){ appointments.add(a); }
    public boolean cancelAppointment(String id) {
        Appointment a = appointments.stream().filter(x->x.getAppointmentId().equals(id)).findFirst().orElse(null);
        if (a==null) return false; a.cancel(); return true;
    }
    public boolean completeAppointment(String id) {
        Appointment a = appointments.stream().filter(x->x.getAppointmentId().equals(id)).findFirst().orElse(null);
        if (a==null) return false; a.complete(); return true;
    }

    // ========== DIAGNOSIS ==========
    public List<Diagnosis>  getAllDiagnoses()          { return new ArrayList<>(diagnoses); }
    public void             addDiagnosis(Diagnosis d)  { diagnoses.add(d); }

    // ========== PRESCRIPTION ==========
    public List<Prescription> getAllPrescriptions()     { return new ArrayList<>(prescriptions); }
    public void               addPrescription(Prescription p){ prescriptions.add(p); }
    public List<Prescription> getPrescriptionsByPatient(String pid) {
        return prescriptions.stream().filter(p->p.getPatientId().equals(pid)).collect(Collectors.toList());
    }

    // ========== EMPLOYEE ==========
    public List<Employee> getAllEmployees()             { return new ArrayList<>(employees); }
    public void           addEmployee(Employee e)       { employees.add(e); }
    public boolean        deleteEmployee(String id)     { return employees.removeIf(e->e.getEmployeeId().equals(id)); }
    public boolean        updateEmployee(Employee updated) {
        Employee e = employees.stream().filter(x->x.getEmployeeId().equals(updated.getEmployeeId())).findFirst().orElse(null);
        if (e==null) return false;
        e.setName(updated.getName()); e.setSalary(updated.getSalary());
        e.setAttendancePercent(updated.getAttendancePercent());
        return true;
    }

    // ========== MEDICINE ==========
    public List<Medicine> getAllMedicines()             { return new ArrayList<>(medicines); }
    public void           addMedicine(Medicine m)       { medicines.add(m); }
    public boolean        deleteMedicine(String id)     { return medicines.removeIf(m->m.getMedicineId().equals(id)); }
    public void           updateMedicineStock(String id, int qty) {
        Medicine m = medicines.stream().filter(x->x.getMedicineId().equals(id)).findFirst().orElse(null);
        if (m!=null) m.setQuantityInStock(qty);
    }
    public Medicine findMedicineById(String id) {
        return medicines.stream().filter(m->m.getMedicineId().equals(id)).findFirst().orElse(null);
    }

    // ========== PAYMENT ==========
    public List<Payment>  getAllPayments()              { return new ArrayList<>(payments); }
    public void           addPayment(Payment p)         { payments.add(p); }
    public List<Payment>  getPaymentsByPatient(String pid){
        return payments.stream().filter(p->p.getPatientId().equals(pid)).collect(Collectors.toList());
    }

    // ========== AUTH ==========
    public User authenticateUser(String username, String password) {
        return users.stream().filter(u->u.getUsername().equals(username) && u.getPassword().equals(password) && u.isActive())
                .findFirst().orElse(null);
    }
    public List<User> getAllUsers() { return new ArrayList<>(users); }

    // ========== ROOM ==========
    public boolean assignRoom(String patientId, String roomId) {
        Patient p = findPatientById(patientId);
        if (p==null) return false;
        p.setAssignedRoomId(roomId); p.addToBill(500); return true;
    }

    // ========== SEARCH ==========
    public List<Patient> searchPatients(String keyword) {
        String kw = keyword.toLowerCase();
        return patients.stream().filter(p-> p.getId().toLowerCase().contains(kw) ||
                p.getName().toLowerCase().contains(kw) || p.getDisease().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }

    // ========== STATS ==========
    public int    getTotalPatients()         { return patients.size(); }
    public int    getTotalDoctors()          { return doctors.size(); }
    public int    getTotalAppointments()     { return appointments.size(); }
    public int    getCompletedAppointments() { return (int)appointments.stream().filter(a->"Completed".equals(a.getStatus())).count(); }
    public int    getCancelledAppointments() { return (int)appointments.stream().filter(a->"Cancelled".equals(a.getStatus())).count(); }
    public double getTotalRevenue()          { return payments.stream().filter(p->"Paid".equals(p.getStatus())).mapToDouble(Payment::getAmount).sum(); }
    public int    getTotalEmployees()        { return employees.size(); }
    public int    getLowStockCount()         { return (int)medicines.stream().filter(Medicine::isLowStock).count(); }
}

package sunrisedentalclinic.src.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentModel {
    private DatabaseConnection db;
    
    // Inner class for Appointment data transfer
    public static class Appointment {
        private int appointmentId;
        private String appointmentNumber;
        private int patientId;
        private String patientName;
        private int dentistId;
        private String dentistName;
        private int treatmentId;
        private String treatmentName;
        private String date;
        private String time;
        private String status;
        private String notes;
        private double treatmentCost;
        
        // Getters and Setters
        public int getAppointmentId() { return appointmentId; }
        public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
        
        public String getAppointmentNumber() { return appointmentNumber; }
        public void setAppointmentNumber(String appointmentNumber) { this.appointmentNumber = appointmentNumber; }
        
        public int getPatientId() { return patientId; }
        public void setPatientId(int patientId) { this.patientId = patientId; }
        
        public String getPatientName() { return patientName; }
        public void setPatientName(String patientName) { this.patientName = patientName; }
        
        public int getDentistId() { return dentistId; }
        public void setDentistId(int dentistId) { this.dentistId = dentistId; }
        
        public String getDentistName() { return dentistName; }
        public void setDentistName(String dentistName) { this.dentistName = dentistName; }
        
        public int getTreatmentId() { return treatmentId; }
        public void setTreatmentId(int treatmentId) { this.treatmentId = treatmentId; }
        
        public String getTreatmentName() { return treatmentName; }
        public void setTreatmentName(String treatmentName) { this.treatmentName = treatmentName; }
        
        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
        
        public String getTime() { return time; }
        public void setTime(String time) { this.time = time; }
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
        public String getNotes() { return notes; }
        public void setNotes(String notes) { this.notes = notes; }
        
        public double getTreatmentCost() { return treatmentCost; }
        public void setTreatmentCost(double treatmentCost) { this.treatmentCost = treatmentCost; }
    }
    
    public AppointmentModel() {
        db = DatabaseConnection.getInstance();
    }
    
    // Register new appointment
    public int registerAppointment(Appointment app) {
        String query = "INSERT INTO appointments (appointment_number, patient_id, dentist_id, " +
                      "treatment_id, appointment_date, appointment_time, status, notes, created_by) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            System.out.println("📝 Registering appointment...");
            System.out.println("Appointment Number: " + app.getAppointmentNumber());
            System.out.println("Patient ID: " + app.getPatientId());
            System.out.println("Dentist ID: " + app.getDentistId());
            System.out.println("Treatment ID: " + app.getTreatmentId());
            System.out.println("Date: " + app.getDate());
            System.out.println("Time: " + app.getTime());
            
            int result = db.executeUpdate(query, 
                app.getAppointmentNumber(),
                app.getPatientId(),
                app.getDentistId(),
                app.getTreatmentId(),
                app.getDate(),
                app.getTime(),
                "scheduled",
                app.getNotes() != null ? app.getNotes() : "",
                1 // Admin user ID
            );
            
            System.out.println("📊 Register result: " + result);
            
            if (result > 0) {
                System.out.println("✅ Appointment registered successfully!");
                return result;
            } else {
                System.err.println("❌ Failed to register appointment (result: " + result + ")");
                return result;
            }
            
        } catch (Exception e) {
            System.err.println("❌ Exception in registerAppointment: " + e.getMessage());
            e.printStackTrace();
            return -1;
        }
    }
    
    // Get appointment by number
    public Appointment getAppointmentByNumber(String appointmentNumber) {
        String query = "SELECT a.*, p.first_name as patient_first, p.last_name as patient_last, " +
                      "d.user_id as dentist_user_id, u.full_name as dentist_name, " +
                      "t.treatment_name, t.base_cost " +
                      "FROM appointments a " +
                      "JOIN patients p ON a.patient_id = p.patient_id " +
                      "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                      "WHERE a.appointment_number = ?";
        
        try {
            ResultSet rs = db.executeQuery(query, appointmentNumber);
            if (rs != null && rs.next()) {
                Appointment app = new Appointment();
                app.setAppointmentId(rs.getInt("appointment_id"));
                app.setAppointmentNumber(rs.getString("appointment_number"));
                app.setPatientId(rs.getInt("patient_id"));
                app.setPatientName(rs.getString("patient_first") + " " + rs.getString("patient_last"));
                app.setDentistId(rs.getInt("dentist_id"));
                app.setDentistName(rs.getString("dentist_name"));
                app.setTreatmentId(rs.getInt("treatment_id"));
                app.setTreatmentName(rs.getString("treatment_name"));
                app.setDate(rs.getString("appointment_date"));
                app.setTime(rs.getString("appointment_time"));
                app.setStatus(rs.getString("status"));
                app.setNotes(rs.getString("notes"));
                app.setTreatmentCost(rs.getDouble("base_cost"));
                return app;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get all appointments
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT a.*, p.first_name as patient_first, p.last_name as patient_last, " +
                      "u.full_name as dentist_name, t.treatment_name, t.base_cost " +
                      "FROM appointments a " +
                      "JOIN patients p ON a.patient_id = p.patient_id " +
                      "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                      "ORDER BY a.appointment_date DESC, a.appointment_time DESC";
        
        try {
            ResultSet rs = db.executeQuery(query);
            while (rs != null && rs.next()) {
                Appointment app = new Appointment();
                app.setAppointmentId(rs.getInt("appointment_id"));
                app.setAppointmentNumber(rs.getString("appointment_number"));
                app.setPatientId(rs.getInt("patient_id"));
                app.setPatientName(rs.getString("patient_first") + " " + rs.getString("patient_last"));
                app.setDentistId(rs.getInt("dentist_id"));
                app.setDentistName(rs.getString("dentist_name"));
                app.setTreatmentId(rs.getInt("treatment_id"));
                app.setTreatmentName(rs.getString("treatment_name"));
                app.setDate(rs.getString("appointment_date"));
                app.setTime(rs.getString("appointment_time"));
                app.setStatus(rs.getString("status"));
                app.setNotes(rs.getString("notes"));
                app.setTreatmentCost(rs.getDouble("base_cost"));
                appointments.add(app);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    
    // Check for double booking
    public boolean isDoubleBooking(int dentistId, String date, String time) {
        String query = "SELECT COUNT(*) FROM appointments " +
                      "WHERE dentist_id = ? AND appointment_date = ? AND appointment_time = ? " +
                      "AND status != 'cancelled' AND status != 'completed'";
        
        try {
            ResultSet rs = db.executeQuery(query, dentistId, date, time);
            if (rs != null && rs.next()) {
                int count = rs.getInt(1);
                System.out.println("🔍 Double booking check: " + count + " existing appointments");
                return count > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Generate unique appointment number - FIXED
    public String generateAppointmentNumber() {
        // Get today's date in the format used in appointment numbers
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyyMMdd");
        String todayDate = sdf.format(new java.util.Date());
        
        // Query to get the maximum sequence number for today
        String query = "SELECT MAX(CAST(SUBSTRING(appointment_number, -3) AS UNSIGNED)) as max_seq " +
                      "FROM appointments " +
                      "WHERE appointment_number LIKE ?";
        
        try {
            String pattern = "APT-" + todayDate + "-%";
            ResultSet rs = db.executeQuery(query, pattern);
            
            int nextSeq = 1;
            if (rs != null && rs.next()) {
                int maxSeq = rs.getInt("max_seq");
                if (!rs.wasNull()) {
                    nextSeq = maxSeq + 1;
                }
            }
            
            // Format with 3 digits (001, 002, etc.)
            String appointmentNumber = "APT-" + todayDate + "-" + String.format("%03d", nextSeq);
            System.out.println("📋 Generated appointment number: " + appointmentNumber);
            return appointmentNumber;
            
        } catch (SQLException e) {
            e.printStackTrace();
            // Fallback to timestamp-based unique number
            String fallback = "APT-" + System.currentTimeMillis();
            System.out.println("⚠️ Using fallback appointment number: " + fallback);
            return fallback;
        }
    }
    
    // Get patient by name (for search)
    public List<Object[]> searchPatients(String searchTerm) {
        List<Object[]> patients = new ArrayList<>();
        String query = "SELECT patient_id, first_name, last_name, contact_number " +
                      "FROM patients WHERE first_name LIKE ? OR last_name LIKE ? OR contact_number LIKE ? " +
                      "AND is_active = TRUE";
        
        String term = "%" + searchTerm + "%";
        try {
            ResultSet rs = db.executeQuery(query, term, term, term);
            while (rs != null && rs.next()) {
                patients.add(new Object[]{
                    rs.getInt("patient_id"),
                    rs.getString("first_name") + " " + rs.getString("last_name"),
                    rs.getString("contact_number")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }
    
    // Update appointment status
    public boolean updateAppointmentStatus(int appointmentId, String status) {
        String query = "UPDATE appointments SET status = ? WHERE appointment_id = ?";
        return db.executeUpdate(query, status, appointmentId) > 0;
    }
    
    // New method: Get pending appointments
    public List<Appointment> getPendingAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT a.*, p.first_name as patient_first, p.last_name as patient_last, " +
                      "u.full_name as dentist_name, t.treatment_name, t.base_cost " +
                      "FROM appointments a " +
                      "JOIN patients p ON a.patient_id = p.patient_id " +
                      "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                      "WHERE a.status = 'scheduled' " +
                      "ORDER BY a.appointment_date ASC, a.appointment_time ASC";
        
        try {
            ResultSet rs = db.executeQuery(query);
            while (rs != null && rs.next()) {
                Appointment app = new Appointment();
                app.setAppointmentId(rs.getInt("appointment_id"));
                app.setAppointmentNumber(rs.getString("appointment_number"));
                app.setPatientId(rs.getInt("patient_id"));
                app.setPatientName(rs.getString("patient_first") + " " + rs.getString("patient_last"));
                app.setDentistId(rs.getInt("dentist_id"));
                app.setDentistName(rs.getString("dentist_name"));
                app.setTreatmentId(rs.getInt("treatment_id"));
                app.setTreatmentName(rs.getString("treatment_name"));
                app.setDate(rs.getString("appointment_date"));
                app.setTime(rs.getString("appointment_time"));
                app.setStatus(rs.getString("status"));
                app.setNotes(rs.getString("notes"));
                app.setTreatmentCost(rs.getDouble("base_cost"));
                appointments.add(app);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
    
    // New method: Update appointment date and time
    public boolean updateAppointmentDateTime(String appointmentNumber, String newDate, String newTime) {
        String query = "UPDATE appointments SET appointment_date = ?, appointment_time = ? " +
                      "WHERE appointment_number = ?";
        return db.executeUpdate(query, newDate, newTime, appointmentNumber) > 0;
    }
    
    // New method: Delay appointment with reason
    public boolean delayAppointment(String appointmentNumber, String newDate, String newTime, String reason) {
        String query = "UPDATE appointments SET appointment_date = ?, appointment_time = ?, " +
                      "status = 'delayed', notes = CONCAT(IFNULL(notes, ''), ' | Delayed: ', ?) " +
                      "WHERE appointment_number = ?";
        return db.executeUpdate(query, newDate, newTime, reason, appointmentNumber) > 0;
    }
}
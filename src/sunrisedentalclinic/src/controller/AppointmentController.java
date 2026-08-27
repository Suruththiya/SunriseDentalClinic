package sunrisedentalclinic.src.controller;

import sunrisedentalclinic.src.model.AppointmentModel;
import sunrisedentalclinic.src.model.AppointmentModel.Appointment;
import sunrisedentalclinic.src.view.AppointmentView;
import sunrisedentalclinic.src.view.DisplayAppointmentView;
import java.util.List;
import java.sql.*;
import sunrisedentalclinic.src.model.DatabaseConnection;

public class AppointmentController {
    private AppointmentModel model;
    private AppointmentView view;
    private DisplayAppointmentView displayView;
    
    public AppointmentController(AppointmentView view) {
        this.view = view;
        this.model = new AppointmentModel();
    }
    
    public AppointmentController(DisplayAppointmentView view) {
        this.displayView = view;
        this.model = new AppointmentModel();
    }
    
    public AppointmentController() {
        this.model = new AppointmentModel();
    }
    
    public List<Object[]> getPatients() {
        return model.searchPatients("");
    }
    
    /**
     * Get dentists from the database
     * Fetches dentist names from the dentists table joined with users table
     */
    public List<String> getDentists() {
        List<String> dentistList = new java.util.ArrayList<>();
        String query = "SELECT u.full_name FROM dentists d " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "WHERE d.is_available = TRUE AND u.is_active = TRUE " +
                      "ORDER BY u.full_name";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query);
            
            while (rs != null && rs.next()) {
                dentistList.add(rs.getString("full_name"));
            }
            
            // If no dentists found, add default
            if (dentistList.isEmpty()) {
                dentistList.add("Dr. John Smith");
                dentistList.add("Dr. Sarah Johnson");
                dentistList.add("Dr. Michael Brown");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            // Fallback to hardcoded list if database query fails
            dentistList = java.util.Arrays.asList("Dr. John Smith", "Dr. Sarah Johnson", "Dr. Michael Brown");
        }
        
        return dentistList;
    }
    
    /**
     * Get dentists with their IDs for appointment registration
     */
    public List<Object[]> getDentistsWithIds() {
        List<Object[]> dentistList = new java.util.ArrayList<>();
        String query = "SELECT d.dentist_id, u.full_name, d.specialization " +
                      "FROM dentists d " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "WHERE d.is_available = TRUE AND u.is_active = TRUE " +
                      "ORDER BY u.full_name";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query);
            
            while (rs != null && rs.next()) {
                dentistList.add(new Object[]{
                    rs.getInt("dentist_id"),
                    rs.getString("full_name"),
                    rs.getString("specialization")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return dentistList;
    }
    
    public List<Object[]> getTreatments() {
        List<Object[]> treatments = new java.util.ArrayList<>();
        String query = "SELECT treatment_id, treatment_name, base_cost FROM treatments WHERE is_active = TRUE ORDER BY treatment_name";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query);
            
            while (rs != null && rs.next()) {
                treatments.add(new Object[]{
                    rs.getInt("treatment_id"),
                    rs.getString("treatment_name"),
                    rs.getDouble("base_cost")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Fallback to hardcoded list
            treatments = getHardcodedTreatments();
        }
        
        return treatments;
    }
    
    private List<Object[]> getHardcodedTreatments() {
        java.util.List<Object[]> treatments = new java.util.ArrayList<>();
        treatments.add(new Object[]{1, "General Checkup", 0.00});
        treatments.add(new Object[]{2, "Root Canal", 5000.00});
        treatments.add(new Object[]{3, "Tooth Extraction", 2000.00});
        treatments.add(new Object[]{4, "Teeth Whitening", 8000.00});
        treatments.add(new Object[]{5, "Crown/Cap", 10000.00});
        treatments.add(new Object[]{6, "Braces", 25000.00});
        treatments.add(new Object[]{7, "Dental Implant", 35000.00});
        return treatments;
    }
    
    public List<Object[]> searchPatients(String searchTerm) {
        return model.searchPatients(searchTerm);
    }
    
    public String generateAppointmentNumber() {
        return model.generateAppointmentNumber();
    }
    
    public String registerAppointment(String patientName, String dentistName, 
                                     String treatmentName, String date, String time, 
                                     String notes) {
        try {
            System.out.println("=== REGISTER APPOINTMENT DEBUG ===");
            System.out.println("Patient Name: " + patientName);
            System.out.println("Dentist Name: " + dentistName);
            System.out.println("Treatment Name: " + treatmentName);
            System.out.println("Date: " + date);
            System.out.println("Time: " + time);
            
            // Get patient ID from name (FIXED)
            int patientId = getPatientIdByName(patientName);
            System.out.println("Patient ID: " + patientId);
            
            // Get dentist ID from name
            int dentistId = getDentistIdByName(dentistName);
            System.out.println("Dentist ID: " + dentistId);
            
            // Get treatment ID from name
            int treatmentId = getTreatmentIdByName(treatmentName);
            System.out.println("Treatment ID: " + treatmentId);
            
            if (patientId == -1) {
                System.out.println("ERROR: Patient not found!");
                return "Patient not found. Please register the patient first.";
            }
            
            if (dentistId == -1) {
                System.out.println("ERROR: Dentist not found!");
                return "Dentist not found. Please select a valid dentist.";
            }
            
            if (treatmentId == -1) {
                System.out.println("ERROR: Treatment not found!");
                return "Treatment not found. Please select a valid treatment.";
            }
            
            // Check for double booking
            if (model.isDoubleBooking(dentistId, date, time)) {
                return "Double booking detected! This dentist is already booked at this time.";
            }
            
            // Create appointment
            Appointment app = new Appointment();
            app.setAppointmentNumber(model.generateAppointmentNumber());
            app.setPatientId(patientId);
            app.setDentistId(dentistId);
            app.setTreatmentId(treatmentId);
            app.setDate(date);
            app.setTime(time);
            app.setNotes(notes);
            
            System.out.println("Appointment Number: " + app.getAppointmentNumber());
            
            int result = model.registerAppointment(app);
            System.out.println("Insert Result: " + result);
            
            if (result > 0) {
                return "SUCCESS";
            } else {
                return "Failed to register appointment. Database insert returned " + result;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
    
    public String getAppointmentDetails(String appointmentNumber) {
        Appointment app = model.getAppointmentByNumber(appointmentNumber);
        
        if (app == null) {
            return "❌ No appointment found with number: " + appointmentNumber + "\n" +
                   "Please check the appointment number and try again.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("╔════════════════════════════════════════════════════════════╗\n");
        sb.append("║              APPOINTMENT DETAILS                          ║\n");
        sb.append("╠════════════════════════════════════════════════════════════╣\n");
        sb.append("║ Appointment #: ").append(String.format("%-36s", app.getAppointmentNumber())).append("║\n");
        sb.append("║ Patient: ").append(String.format("%-43s", app.getPatientName())).append("║\n");
        sb.append("║ Dentist: ").append(String.format("%-42s", app.getDentistName())).append("║\n");
        sb.append("║ Treatment: ").append(String.format("%-39s", app.getTreatmentName())).append("║\n");
        sb.append("║ Date: ").append(String.format("%-43s", app.getDate() + " at " + app.getTime())).append("║\n");
        sb.append("║ Status: ").append(String.format("%-43s", app.getStatus())).append("║\n");
        sb.append("║ Cost: Rs.").append(String.format("%-44.2f", app.getTreatmentCost())).append("║\n");
        if (app.getNotes() != null && !app.getNotes().isEmpty()) {
            sb.append("║ Notes: ").append(String.format("%-43s", app.getNotes())).append("║\n");
        }
        sb.append("╚════════════════════════════════════════════════════════════╝\n");
        
        return sb.toString();
    }
    
    /**
     * Get patient ID by name from database - FIXED to handle partial matches
     */
    private int getPatientIdByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return -1;
        }
        
        // Try exact match first (for full name from combo box without phone)
        String query1 = "SELECT patient_id FROM patients WHERE CONCAT(first_name, ' ', last_name) = ? AND is_active = TRUE";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query1, name.trim());
            if (rs != null && rs.next()) {
                return rs.getInt("patient_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // If not found, try searching with LIKE (if name has extra text)
        String searchName = name.trim();
        
        // Remove phone number if present (format: "Name - 0771234567")
        if (searchName.contains(" - ")) {
            searchName = searchName.split(" - ")[0];
        }
        
        // Try with LIKE for more flexible matching
        String query2 = "SELECT patient_id FROM patients WHERE " +
                       "CONCAT(first_name, ' ', last_name) LIKE ? AND is_active = TRUE";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query2, "%" + searchName + "%");
            if (rs != null && rs.next()) {
                return rs.getInt("patient_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    /**
     * Get dentist ID by name from database - FIXED
     */
    private int getDentistIdByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return -1;
        }
        
        String query = "SELECT d.dentist_id FROM dentists d " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "WHERE u.full_name = ? AND d.is_available = TRUE AND u.is_active = TRUE";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query, name.trim());
            if (rs != null && rs.next()) {
                return rs.getInt("dentist_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Try with LIKE if exact match fails
        String query2 = "SELECT d.dentist_id FROM dentists d " +
                       "JOIN users u ON d.user_id = u.user_id " +
                       "WHERE u.full_name LIKE ? AND d.is_available = TRUE AND u.is_active = TRUE";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query2, "%" + name.trim() + "%");
            if (rs != null && rs.next()) {
                return rs.getInt("dentist_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    /**
     * Get treatment ID by name from database - FIXED
     */
    private int getTreatmentIdByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return -1;
        }
        
        String query = "SELECT treatment_id FROM treatments WHERE treatment_name = ? AND is_active = TRUE";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query, name.trim());
            if (rs != null && rs.next()) {
                return rs.getInt("treatment_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Try with LIKE if exact match fails
        String query2 = "SELECT treatment_id FROM treatments WHERE treatment_name LIKE ? AND is_active = TRUE";
        
        try {
            DatabaseConnection db = DatabaseConnection.getInstance();
            ResultSet rs = db.executeQuery(query2, "%" + name.trim() + "%");
            if (rs != null && rs.next()) {
                return rs.getInt("treatment_id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    public List<Appointment> getPendingAppointments() {
        return model.getPendingAppointments();
    }
    
    public boolean updateAppointmentDateTime(String appointmentNumber, String newDate, String newTime) {
        return model.updateAppointmentDateTime(appointmentNumber, newDate, newTime);
    }
    
    public boolean delayAppointment(String appointmentNumber, String newDate, String newTime, String reason) {
        return model.delayAppointment(appointmentNumber, newDate, newTime, reason);
    }
    
    public Appointment getAppointmentByNumber(String appointmentNumber) {
        return model.getAppointmentByNumber(appointmentNumber);
    }
    
    public boolean updateAppointmentStatus(String appointmentNumber, String status) {
        Appointment app = model.getAppointmentByNumber(appointmentNumber);
        if (app != null) {
            return model.updateAppointmentStatus(app.getAppointmentId(), status);
        }
        return false;
    }
}
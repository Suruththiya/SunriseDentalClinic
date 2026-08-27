/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic.src.model;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientModel {
    private DatabaseConnection db;
    
    public PatientModel() {
        db = DatabaseConnection.getInstance();
    }
    
    public boolean registerPatient(String firstName, String lastName, String address, 
                                  String contact, String email, String dob, String gender) {
        String query = "INSERT INTO patients (first_name, last_name, address, contact_number, " +
                      "email, date_of_birth, gender) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        int result = db.executeUpdate(query, firstName, lastName, address, contact, email, dob, gender);
        return result > 0;
    }
    
    public List<Object[]> getAllPatients() {
        List<Object[]> patients = new ArrayList<>();
        String query = "SELECT patient_id, CONCAT(first_name, ' ', last_name) as full_name, " +
                      "contact_number FROM patients WHERE is_active = TRUE ORDER BY first_name";
        
        try {
            ResultSet rs = db.executeQuery(query);
            while (rs != null && rs.next()) {
                patients.add(new Object[]{
                    rs.getInt("patient_id"),
                    rs.getString("full_name"),
                    rs.getString("contact_number")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }
    
    public List<Object[]> searchPatients(String searchTerm) {
        List<Object[]> patients = new ArrayList<>();
        String query = "SELECT patient_id, CONCAT(first_name, ' ', last_name) as full_name, " +
                      "contact_number FROM patients WHERE is_active = TRUE AND " +
                      "(first_name LIKE ? OR last_name LIKE ? OR contact_number LIKE ?)";
        
        String term = "%" + searchTerm + "%";
        try {
            ResultSet rs = db.executeQuery(query, term, term, term);
            while (rs != null && rs.next()) {
                patients.add(new Object[]{
                    rs.getInt("patient_id"),
                    rs.getString("full_name"),
                    rs.getString("contact_number")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }
}
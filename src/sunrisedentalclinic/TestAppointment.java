/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic;


import sunrisedentalclinic.src.model.DatabaseConnection;
import sunrisedentalclinic.src.model.AppointmentModel;
import sunrisedentalclinic.src.model.AppointmentModel.Appointment;

public class TestAppointment {
    public static void main(String[] args) {
        System.out.println("=== TESTING APPOINTMENT REGISTRATION ===\n");
        
        // Test database connection
        DatabaseConnection db = DatabaseConnection.getInstance();
        if (!db.testConnection()) {
            System.out.println("❌ Database connection failed!");
            return;
        }
        System.out.println("✅ Database connection OK\n");
        
        // Create test appointment
        Appointment app = new Appointment();
        app.setAppointmentNumber("TEST-" + System.currentTimeMillis());
        app.setPatientId(1); // Make sure this patient exists
        app.setDentistId(1); // Make sure this dentist exists
        app.setTreatmentId(1); // Make sure this treatment exists
        app.setDate("2026-08-25");
        app.setTime("10:00");
        app.setNotes("Test appointment");
        
        System.out.println("Test Appointment Details:");
        System.out.println("  Number: " + app.getAppointmentNumber());
        System.out.println("  Patient ID: " + app.getPatientId());
        System.out.println("  Dentist ID: " + app.getDentistId());
        System.out.println("  Treatment ID: " + app.getTreatmentId());
        System.out.println("  Date: " + app.getDate());
        System.out.println("  Time: " + app.getTime());
        System.out.println();
        
        // Register appointment
        AppointmentModel model = new AppointmentModel();
        int result = model.registerAppointment(app);
        
        if (result > 0) {
            System.out.println("\n✅ SUCCESS! Appointment registered with ID: " + result);
        } else {
            System.out.println("\n❌ FAILED! Result: " + result);
            System.out.println("Please check:");
            System.out.println("1. Patient ID 1 exists in patients table");
            System.out.println("2. Dentist ID 1 exists in dentists table");
            System.out.println("3. Treatment ID 1 exists in treatments table");
            System.out.println("4. User ID 1 exists in users table");
        }
    }
}
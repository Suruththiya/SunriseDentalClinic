/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic;



import sunrisedentalclinic.src.model.DatabaseConnection;
import java.sql.ResultSet;

public class test {
    public static void main(String[] args) {
        DatabaseConnection db = DatabaseConnection.getInstance();
        
        // Test connection
        if (db.testConnection()) {
            System.out.println("✅ Database connection successful!");
        } else {
            System.out.println("❌ Database connection failed!");
            return;
        }
        
        // Test query
        try {
            ResultSet rs = db.executeQuery("SELECT * FROM patients");
            while (rs != null && rs.next()) {
                System.out.println("Patient: " + rs.getString("first_name") + " " + rs.getString("last_name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
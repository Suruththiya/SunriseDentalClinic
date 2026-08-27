/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic.src.controller;



import sunrisedentalclinic.src.model.PatientModel;
import java.util.List;

public class PatientController {
    private PatientModel model;
    
    public PatientController() {
        this.model = new PatientModel();
    }
    
    public boolean registerPatient(String firstName, String lastName, String address, 
                                  String contact, String email, String dob, String gender) {
        return model.registerPatient(firstName, lastName, address, contact, email, dob, gender);
    }
    
    public List<Object[]> getAllPatients() {
        return model.getAllPatients();
    }
    
    public List<Object[]> searchPatients(String searchTerm) {
        return model.searchPatients(searchTerm);
    }
}
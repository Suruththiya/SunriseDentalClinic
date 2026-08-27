/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic.src.controller;


import sunrisedentalclinic.src.model.UserModel;
import sunrisedentalclinic.src.model.UserModel.User;
import sunrisedentalclinic.src.view.LoginView;

public class UserController {
    private UserModel model;
    
    public UserController() {
        this.model = new UserModel();
    }
    
    public User authenticate(String username, String password) {
        return model.authenticate(username, password);
    }
    
    public User getUserById(int userId) {
        return model.getUserById(userId);
    }
    
    public boolean isAdmin(User user) {
        return user != null && user.getRole().equals("admin");
    }
    
    public boolean isReceptionist(User user) {
        return user != null && user.getRole().equals("receptionist");
    }
    
    public boolean isDentist(User user) {
        return user != null && user.getRole().equals("dentist");
    }
}
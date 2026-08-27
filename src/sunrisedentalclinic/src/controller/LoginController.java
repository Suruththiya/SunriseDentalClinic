/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic.src.controller;



import sunrisedentalclinic.src.model.UserModel;
import sunrisedentalclinic.src.view.LoginView;

public class LoginController {
    private LoginView view;
    private UserModel model;
    
    public LoginController(LoginView view) {
        this.view = view;
        this.model = new UserModel();
    }
    
    public void login() {
//        String username = view.getUsername();
//        String password = view.getPassword();
//        
//        if (username.isEmpty() || password.isEmpty()) {
//            view.showMessage("Please enter both username and password.", 
//                           "Login Error", javax.swing.JOptionPane.ERROR_MESSAGE);
//            return;
//        }
//        
//        UserModel.User user = model.authenticate(username, password);
//        
//        if (user != null) {
//            view.showMessage("✅ Login successful! Welcome, " + user.getFullName() + "!",
//                           "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
//            view.openMainMenu(username, user.getRole());
//        } else {
//            view.showMessage("❌ Invalid username or password. Please try again.",
//                           "Login Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
//            view.clearFields();
//        }
    }
}
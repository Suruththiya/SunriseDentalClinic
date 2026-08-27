/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic.src.model;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillModel {
    private DatabaseConnection db;
    
    public static class Bill {
        private int billId;
        private String billNumber;
        private int appointmentId;
        private String patientName;
        private String dentistName;
        private String treatmentName;
        private String appointmentDate;
        private double consultationFee;
        private double treatmentCost;
        private double subtotal;
        private double tax;
        private double totalAmount;
        private String paymentStatus;
        private String paymentMethod;
        private String generatedAt;
        
        // Getters and Setters
        public int getBillId() { return billId; }
        public void setBillId(int billId) { this.billId = billId; }
        
        public String getBillNumber() { return billNumber; }
        public void setBillNumber(String billNumber) { this.billNumber = billNumber; }
        
        public int getAppointmentId() { return appointmentId; }
        public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
        
        public String getPatientName() { return patientName; }
        public void setPatientName(String patientName) { this.patientName = patientName; }
        
        public String getDentistName() { return dentistName; }
        public void setDentistName(String dentistName) { this.dentistName = dentistName; }
        
        public String getTreatmentName() { return treatmentName; }
        public void setTreatmentName(String treatmentName) { this.treatmentName = treatmentName; }
        
        public String getAppointmentDate() { return appointmentDate; }
        public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
        
        public double getConsultationFee() { return consultationFee; }
        public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }
        
        public double getTreatmentCost() { return treatmentCost; }
        public void setTreatmentCost(double treatmentCost) { this.treatmentCost = treatmentCost; }
        
        public double getSubtotal() { return subtotal; }
        public void setSubtotal(double subtotal) { this.subtotal = subtotal; }
        
        public double getTax() { return tax; }
        public void setTax(double tax) { this.tax = tax; }
        
        public double getTotalAmount() { return totalAmount; }
        public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
        
        public String getPaymentStatus() { return paymentStatus; }
        public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
        
        public String getPaymentMethod() { return paymentMethod; }
        public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
        
        public String getGeneratedAt() { return generatedAt; }
        public void setGeneratedAt(String generatedAt) { this.generatedAt = generatedAt; }
    }
    
    public BillModel() {
        db = DatabaseConnection.getInstance();
    }
    
    // Generate bill for appointment
    public boolean generateBill(Bill bill) {
        String query = "INSERT INTO bills (bill_number, appointment_id, consultation_fee, " +
                      "treatment_cost, subtotal, tax, total_amount, payment_status, generated_by) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        int result = db.executeUpdate(query,
            bill.getBillNumber(),
            bill.getAppointmentId(),
            bill.getConsultationFee(),
            bill.getTreatmentCost(),
            bill.getSubtotal(),
            bill.getTax(),
            bill.getTotalAmount(),
            "pending",
            1 // Admin user ID
        );
        
        return result > 0;
    }
    
    // Get bill details by appointment number
    public Bill getBillByAppointmentNumber(String appointmentNumber) {
        String query = "SELECT b.*, p.first_name as patient_first, p.last_name as patient_last, " +
                      "u.full_name as dentist_name, t.treatment_name, a.appointment_date " +
                      "FROM bills b " +
                      "JOIN appointments a ON b.appointment_id = a.appointment_id " +
                      "JOIN patients p ON a.patient_id = p.patient_id " +
                      "JOIN dentists d ON a.dentist_id = d.dentist_id " +
                      "JOIN users u ON d.user_id = u.user_id " +
                      "JOIN treatments t ON a.treatment_id = t.treatment_id " +
                      "WHERE a.appointment_number = ?";
        
        try {
            ResultSet rs = db.executeQuery(query, appointmentNumber);
            if (rs != null && rs.next()) {
                Bill bill = new Bill();
                bill.setBillId(rs.getInt("bill_id"));
                bill.setBillNumber(rs.getString("bill_number"));
                bill.setAppointmentId(rs.getInt("appointment_id"));
                bill.setPatientName(rs.getString("patient_first") + " " + rs.getString("patient_last"));
                bill.setDentistName(rs.getString("dentist_name"));
                bill.setTreatmentName(rs.getString("treatment_name"));
                bill.setAppointmentDate(rs.getString("appointment_date"));
                bill.setConsultationFee(rs.getDouble("consultation_fee"));
                bill.setTreatmentCost(rs.getDouble("treatment_cost"));
                bill.setSubtotal(rs.getDouble("subtotal"));
                bill.setTax(rs.getDouble("tax"));
                bill.setTotalAmount(rs.getDouble("total_amount"));
                bill.setPaymentStatus(rs.getString("payment_status"));
                bill.setPaymentMethod(rs.getString("payment_method"));
                bill.setGeneratedAt(rs.getString("generated_at"));
                return bill;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Generate unique bill number
    public String generateBillNumber() {
        return "BILL-" + System.currentTimeMillis();
    }
    
    // Update payment status
    public boolean updatePaymentStatus(int billId, String status, String method) {
        String query = "UPDATE bills SET payment_status = ?, payment_method = ?, payment_date = NOW() " +
                      "WHERE bill_id = ?";
        return db.executeUpdate(query, status, method, billId) > 0;
    }
}
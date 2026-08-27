/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sunrisedentalclinic.src.controller;


import sunrisedentalclinic.src.model.BillModel;
import sunrisedentalclinic.src.model.BillModel.Bill;
import sunrisedentalclinic.src.view.BillView;
import sunrisedentalclinic.src.model.AppointmentModel;

public class BillController {
    private BillModel model;
    private BillView view;
    
    public BillController(BillView view) {
        this.view = view;
        this.model = new BillModel();
    }
    
    public BillController() {
        this.model = new BillModel();
    }
    
    public String generateBill(String appointmentNumber) {
        // Check if bill already exists
        Bill existingBill = model.getBillByAppointmentNumber(appointmentNumber);
        if (existingBill != null) {
            return formatBill(existingBill);
        }
        
        // Get appointment details
        AppointmentModel appModel = new AppointmentModel();
        AppointmentModel.Appointment app = appModel.getAppointmentByNumber(appointmentNumber);
        
        if (app == null) {
            return null;
        }
        
        // Calculate costs
        double consultationFee = 500.00;
        double treatmentCost = app.getTreatmentCost();
        double subtotal = consultationFee + treatmentCost;
        double tax = subtotal * 0.08;
        double total = subtotal + tax;
        
        // Create bill
        Bill bill = new Bill();
        bill.setBillNumber(model.generateBillNumber());
        bill.setAppointmentId(app.getAppointmentId());
        bill.setConsultationFee(consultationFee);
        bill.setTreatmentCost(treatmentCost);
        bill.setSubtotal(subtotal);
        bill.setTax(tax);
        bill.setTotalAmount(total);
        
        // Save to database
        boolean success = model.generateBill(bill);
        
        if (success) {
            // Get the saved bill with all details
            Bill savedBill = model.getBillByAppointmentNumber(appointmentNumber);
            if (savedBill != null) {
                // Set patient and dentist names from appointment
                savedBill.setPatientName(app.getPatientName());
                savedBill.setDentistName(app.getDentistName());
                savedBill.setTreatmentName(app.getTreatmentName());
                savedBill.setAppointmentDate(app.getDate());
                return formatBill(savedBill);
            }
        }
        
        return null;
    }
    
    private String formatBill(Bill bill) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("╔═══════════════════════════════════════════════════════════════╗\n");
        sb.append("║                    SUNRISE DENTAL CLINIC                    ║\n");
        sb.append("║                PATIENT BILL / RECEIPT                       ║\n");
        sb.append("╠═══════════════════════════════════════════════════════════════╣\n");
        sb.append("║ Bill #: ").append(String.format("%-47s", bill.getBillNumber())).append("║\n");
        sb.append("║ Date: ").append(String.format("%-51s", bill.getGeneratedAt())).append("║\n");
        sb.append("╠═══════════════════════════════════════════════════════════════╣\n");
        sb.append("║ Patient: ").append(String.format("%-48s", bill.getPatientName())).append("║\n");
        sb.append("║ Dentist: ").append(String.format("%-47s", bill.getDentistName())).append("║\n");
        sb.append("║ Treatment: ").append(String.format("%-45s", bill.getTreatmentName())).append("║\n");
        sb.append("║ Date: ").append(String.format("%-50s", bill.getAppointmentDate())).append("║\n");
        sb.append("╠═══════════════════════════════════════════════════════════════╣\n");
        sb.append("║ Consultation Fee: ").append(String.format("Rs. %-36.2f", bill.getConsultationFee())).append("║\n");
        sb.append("║ Treatment Cost: ").append(String.format("Rs. %-37.2f", bill.getTreatmentCost())).append("║\n");
        sb.append("║ Subtotal: ").append(String.format("Rs. %-43.2f", bill.getSubtotal())).append("║\n");
        sb.append("║ Tax (8%): ").append(String.format("Rs. %-43.2f", bill.getTax())).append("║\n");
        sb.append("╠═══════════════════════════════════════════════════════════════╣\n");
        sb.append("║ TOTAL: ").append(String.format("Rs. %-46.2f", bill.getTotalAmount())).append("║\n");
        sb.append("║ Status: ").append(String.format("%-49s", bill.getPaymentStatus())).append("║\n");
        sb.append("╚═══════════════════════════════════════════════════════════════╝\n");
        sb.append("\nThank you for choosing Sunrise Dental Clinic! 😊");
        sb.append("\nWe hope you have a pleasant experience.");
        
        return sb.toString();
    }
}

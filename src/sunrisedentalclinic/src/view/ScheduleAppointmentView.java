/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 */

package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import sunrisedentalclinic.src.controller.AppointmentController;
import sunrisedentalclinic.src.controller.PatientController;

public class ScheduleAppointmentView extends JFrame {

    // =========================================================
    // CONTROLLERS
    // =========================================================

    private AppointmentController appointmentController;
    private PatientController patientController;

    // =========================================================
    // COMPONENTS
    // =========================================================

    private JComboBox<String> patientCombo;
    private JComboBox<String> dentistCombo;
    private JComboBox<String> treatmentCombo;

    private JTextField dateField;
    private JTextField timeField;

    private JTextArea notesArea;

    private JButton scheduleBtn;
    private JButton clearBtn;
    private JButton closeBtn;

    // =========================================================
    // COLORS
    // =========================================================

    private final Color PRIMARY_BLUE = new Color(20, 105, 180);
    private final Color DARK_BLUE = new Color(15, 75, 130);
    private final Color LIGHT_BLUE = new Color(235, 247, 255);
    private final Color BORDER_BLUE = new Color(190, 215, 235);
    private final Color FIELD_BACKGROUND = new Color(250, 252, 255);
    private final Color TEXT_COLOR = new Color(45, 55, 65);
    private final Color GREEN = new Color(25, 155, 90);
    private final Color ORANGE = new Color(225, 135, 20);
    private final Color RED = new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public ScheduleAppointmentView() {
        appointmentController = new AppointmentController();
        patientController = new PatientController();
        initComponents();
        loadData();
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initComponents() {
        setTitle("Sunrise Dental Clinic - Schedule Appointment");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700, 720);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LIGHT_BLUE);

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(PRIMARY_BLUE);
        headerPanel.setPreferredSize(new Dimension(700, 130));

        JPanel headerContent = new JPanel();
        headerContent.setLayout(new BoxLayout(headerContent, BoxLayout.Y_AXIS));
        headerContent.setOpaque(false);

        // Clinic title
        JLabel clinicLabel = new JLabel("☀  Sunrise Dental Clinic");
        clinicLabel.setFont(new Font("Arial", Font.BOLD, 28));
        clinicLabel.setForeground(Color.WHITE);
        clinicLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Page title
        JLabel titleLabel = new JLabel("Schedule Appointment");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Create a new appointment for an existing patient");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(220, 240, 255));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerContent.add(Box.createVerticalStrut(15));
        headerContent.add(clinicLabel);
        headerContent.add(Box.createVerticalStrut(5));
        headerContent.add(titleLabel);
        headerContent.add(Box.createVerticalStrut(4));
        headerContent.add(subtitleLabel);

        headerPanel.add(headerContent, BorderLayout.CENTER);

        // =====================================================
        // CENTER PANEL
        // =====================================================

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(LIGHT_BLUE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 45, 15, 45));

        // =====================================================
        // FORM CARD
        // =====================================================

        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_BLUE, 1),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // =====================================================
        // FORM TITLE
        // =====================================================

        JLabel formTitle = new JLabel("📅  Appointment Information");
        formTitle.setFont(new Font("Arial", Font.BOLD, 20));
        formTitle.setForeground(DARK_BLUE);
        formTitle.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 8, 18, 8);
        formCard.add(formTitle, gbc);

        // =====================================================
        // PATIENT
        // =====================================================

        addLabel(formCard, gbc, "Patient:*", 1);

        patientCombo = new JComboBox<>();
        styleComboBox(patientCombo);

        gbc.gridx = 1;
        gbc.gridy = 1;
        formCard.add(patientCombo, gbc);

        // =====================================================
        // DENTIST
        // =====================================================

        addLabel(formCard, gbc, "Dentist:*", 2);

        dentistCombo = new JComboBox<>();
        styleComboBox(dentistCombo);

        gbc.gridx = 1;
        gbc.gridy = 2;
        formCard.add(dentistCombo, gbc);

        // =====================================================
        // TREATMENT
        // =====================================================

        addLabel(formCard, gbc, "Treatment:*", 3);

        treatmentCombo = new JComboBox<>();
        styleComboBox(treatmentCombo);

        gbc.gridx = 1;
        gbc.gridy = 3;
        formCard.add(treatmentCombo, gbc);

        // =====================================================
        // DATE
        // =====================================================

        addLabel(formCard, gbc, "Appointment Date:*", 4);

        dateField = new JTextField();
        styleTextField(dateField);
        dateField.setToolTipText("YYYY-MM-DD");
        dateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));

        gbc.gridx = 1;
        gbc.gridy = 4;
        formCard.add(dateField, gbc);

        // =====================================================
        // TIME
        // =====================================================

        addLabel(formCard, gbc, "Appointment Time:*", 5);

        timeField = new JTextField();
        styleTextField(timeField);
        timeField.setToolTipText("HH:MM (24-hour format)");
        timeField.setText("09:00");

        gbc.gridx = 1;
        gbc.gridy = 5;
        formCard.add(timeField, gbc);

        // =====================================================
        // NOTES
        // =====================================================

        addLabel(formCard, gbc, "Notes:", 6);

        notesArea = new JTextArea(4, 20);
        notesArea.setFont(new Font("Arial", Font.PLAIN, 14));
        notesArea.setForeground(TEXT_COLOR);
        notesArea.setBackground(FIELD_BACKGROUND);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane notesScroll = new JScrollPane(notesArea);
        notesScroll.setPreferredSize(new Dimension(350, 85));
        notesScroll.setBorder(BorderFactory.createLineBorder(BORDER_BLUE));

        gbc.gridx = 1;
        gbc.gridy = 6;
        formCard.add(notesScroll, gbc);

        // =====================================================
        // INFORMATION LABEL
        // =====================================================

        JLabel requiredLabel = new JLabel("* Required fields");
        requiredLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        requiredLabel.setForeground(Color.GRAY);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 8, 12, 8);
        formCard.add(requiredLabel, gbc);

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        buttonPanel.setOpaque(false);

        scheduleBtn = createButton("✓  SCHEDULE", GREEN);
        clearBtn = createButton("↻  CLEAR", ORANGE);
        closeBtn = createButton("✕  CLOSE", RED);

        scheduleBtn.addActionListener(e -> scheduleAppointment());
        clearBtn.addActionListener(e -> clearForm());
        closeBtn.addActionListener(e -> dispose());

        buttonPanel.add(scheduleBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(closeBtn);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 8, 0, 8);
        formCard.add(buttonPanel, gbc);

        // =====================================================
        // ADD CARD
        // =====================================================

        centerPanel.add(formCard);

        // =====================================================
        // FOOTER
        // =====================================================

        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(LIGHT_BLUE);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        JLabel footerLabel = new JLabel("© 2026 Sunrise Dental Clinic - All Rights Reserved");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        footerLabel.setForeground(Color.GRAY);
        footerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        footerPanel.add(footerLabel, BorderLayout.CENTER);

        // =====================================================
        // ASSEMBLE
        // =====================================================

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // =====================================================
        // ENTER KEY
        // =====================================================

        getRootPane().setDefaultButton(scheduleBtn);

        // =====================================================
        // ESC KEY
        // =====================================================

        getRootPane().registerKeyboardAction(
                e -> dispose(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }

    // =========================================================
    // ADD LABEL
    // =========================================================

    private void addLabel(JPanel panel, GridBagConstraints gbc, String text, int row) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(7, 8, 7, 12);

        panel.add(label, gbc);
    }

    // =========================================================
    // STYLE TEXT FIELD
    // =========================================================

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(TEXT_COLOR);
        field.setBackground(FIELD_BACKGROUND);
        field.setPreferredSize(new Dimension(350, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_BLUE, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }

    // =========================================================
    // STYLE COMBO BOX
    // =========================================================

    private void styleComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Arial", Font.PLAIN, 14));
        combo.setForeground(TEXT_COLOR);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(350, 40));
        combo.setBorder(BorderFactory.createLineBorder(BORDER_BLUE));
    }

    // =========================================================
    // CREATE BUTTON
    // =========================================================

    private JButton createButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(background);
        button.setPreferredSize(new Dimension(150, 43));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(background.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(background);
            }
        });

        return button;
    }

    // =========================================================
    // LOAD DATA
    // =========================================================

    private void loadData() {
        loadPatients();
        loadDentists();
        loadTreatments();
    }

    // =========================================================
    // LOAD PATIENTS
    // =========================================================

    private void loadPatients() {
        try {
            List<Object[]> patients = patientController.getAllPatients();
            patientCombo.removeAllItems();

            if (patients == null || patients.isEmpty()) {
                patientCombo.addItem("No patients found - Please register a patient first");
                return;
            }

            for (Object[] patient : patients) {
                String displayText = patient[1].toString() + " - " + patient[2].toString();
                patientCombo.addItem(displayText);
            }
            
            System.out.println("✅ Loaded " + patients.size() + " patients");

        } catch (Exception e) {
            e.printStackTrace();
            patientCombo.removeAllItems();
            patientCombo.addItem("Error loading patients: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Error loading patients: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================================
    // LOAD DENTISTS
    // =========================================================

    private void loadDentists() {
        try {
            List<String> dentists = appointmentController.getDentists();
            dentistCombo.removeAllItems();

            if (dentists == null || dentists.isEmpty()) {
                dentistCombo.addItem("No dentists available");
                return;
            }

            for (String dentist : dentists) {
                dentistCombo.addItem(dentist);
            }
            
            System.out.println("✅ Loaded " + dentists.size() + " dentists");

        } catch (Exception e) {
            e.printStackTrace();
            dentistCombo.removeAllItems();
            dentistCombo.addItem("Error loading dentists: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Error loading dentists: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================================
    // LOAD TREATMENTS
    // =========================================================

    private void loadTreatments() {
        try {
            List<Object[]> treatments = appointmentController.getTreatments();
            treatmentCombo.removeAllItems();

            if (treatments == null || treatments.isEmpty()) {
                treatmentCombo.addItem("No treatments available");
                return;
            }

            for (Object[] treatment : treatments) {
                treatmentCombo.addItem(treatment[1].toString());
            }
            
            System.out.println("✅ Loaded " + treatments.size() + " treatments");

        } catch (Exception e) {
            e.printStackTrace();
            treatmentCombo.removeAllItems();
            treatmentCombo.addItem("Error loading treatments: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Error loading treatments: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================================
    // SCHEDULE APPOINTMENT
    // =========================================================

    private void scheduleAppointment() {
        try {
            String patientSelection = (String) patientCombo.getSelectedItem();
            String dentistName = (String) dentistCombo.getSelectedItem();
            String treatmentName = (String) treatmentCombo.getSelectedItem();
            String date = dateField.getText().trim();
            String time = timeField.getText().trim();
            String notes = notesArea.getText().trim();

            // -----------------------------------------------------
            // SELECTION VALIDATION
            // -----------------------------------------------------

            if (patientSelection == null || patientSelection.contains("No patients")) {
                JOptionPane.showMessageDialog(this,
                        "No patient selected. Please register a patient first.",
                        "Required Information",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (dentistName == null || dentistName.contains("No dentists")) {
                JOptionPane.showMessageDialog(this,
                        "No dentist available. Please contact administrator.",
                        "Required Information",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (treatmentName == null || treatmentName.contains("No treatments")) {
                JOptionPane.showMessageDialog(this,
                        "No treatment available. Please contact administrator.",
                        "Required Information",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // -----------------------------------------------------
            // PATIENT NAME
            // -----------------------------------------------------

            String patientName;
            if (patientSelection.contains(" - ")) {
                patientName = patientSelection.split(" - ", 2)[0];
            } else {
                patientName = patientSelection;
            }

            // -----------------------------------------------------
            // DATE VALIDATION
            // -----------------------------------------------------

            if (date.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a date.\n\nRequired format: YYYY-MM-DD\nExample: 2026-08-25",
                        "Invalid Date",
                        JOptionPane.ERROR_MESSAGE);
                dateField.requestFocus();
                return;
            }

            try {
                LocalDate selectedDate = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
                LocalDate today = LocalDate.now();

                if (selectedDate.isBefore(today)) {
                    JOptionPane.showMessageDialog(this,
                            "Past dates are not allowed.\n\nPlease select today or a future date.",
                            "Invalid Appointment Date",
                            JOptionPane.WARNING_MESSAGE);
                    dateField.setText(today.format(DateTimeFormatter.ISO_LOCAL_DATE));
                    dateField.requestFocus();
                    return;
                }

            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this,
                        "Invalid calendar date.\n\nPlease enter a valid date.\nExample: 2026-08-25",
                        "Invalid Date",
                        JOptionPane.ERROR_MESSAGE);
                dateField.requestFocus();
                return;
            }

            // -----------------------------------------------------
            // TIME VALIDATION
            // -----------------------------------------------------

            if (time.isEmpty() || !time.matches("([01]\\d|2[0-3]):[0-5]\\d")) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid time.\n\nRequired format: HH:MM (24-hour)\nExample: 14:30",
                        "Invalid Time",
                        JOptionPane.ERROR_MESSAGE);
                timeField.requestFocus();
                return;
            }

            // -----------------------------------------------------
            // CONFIRMATION
            // -----------------------------------------------------

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Please confirm the appointment:\n\n" +
                    "Patient: " + patientName + "\n" +
                    "Dentist: " + dentistName + "\n" +
                    "Treatment: " + treatmentName + "\n" +
                    "Date: " + date + "\n" +
                    "Time: " + time,
                    "Confirm Appointment",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            // -----------------------------------------------------
            // DATABASE OPERATION
            // -----------------------------------------------------

            String result = appointmentController.registerAppointment(
                    patientName,
                    dentistName,
                    treatmentName,
                    date,
                    time,
                    notes);

            // -----------------------------------------------------
            // SUCCESS
            // -----------------------------------------------------

            if (result.equals("SUCCESS")) {
                JOptionPane.showMessageDialog(this,
                        "✓ Appointment scheduled successfully!\n\n" +
                        "Patient: " + patientName + "\n" +
                        "Dentist: " + dentistName + "\n" +
                        "Date: " + date + "\n" +
                        "Time: " + time,
                        "Appointment Scheduled",
                        JOptionPane.INFORMATION_MESSAGE);

                // Refresh patient list after scheduling
                loadPatients();
                clearForm();
            }

            // -----------------------------------------------------
            // ERROR
            // -----------------------------------------------------

            else {
                // Show detailed error message
                JOptionPane.showMessageDialog(this,
                        "✖ Failed to schedule appointment.\n\n" +
                        "Error: " + result + "\n\n" +
                        "Please check:\n" +
                        "1. Database connection\n" +
                        "2. Patient exists in database\n" +
                        "3. Dentist is available\n" +
                        "4. Treatment is active\n\n" +
                        "Check console for more details.",
                        "Scheduling Failed",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "✖ Unexpected error occurred:\n\n" + e.getMessage() + "\n\n" +
                    "Please contact system administrator.\n" +
                    "Check console for stack trace.",
                    "System Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {
        if (patientCombo.getItemCount() > 0 && !patientCombo.getItemAt(0).contains("No patients")) {
            patientCombo.setSelectedIndex(0);
        }

        if (dentistCombo.getItemCount() > 0 && !dentistCombo.getItemAt(0).contains("No dentists")) {
            dentistCombo.setSelectedIndex(0);
        }

        if (treatmentCombo.getItemCount() > 0 && !treatmentCombo.getItemAt(0).contains("No treatments")) {
            treatmentCombo.setSelectedIndex(0);
        }

        dateField.setText(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
        timeField.setText("09:00");
        notesArea.setText("");

        patientCombo.requestFocus();
    }
}
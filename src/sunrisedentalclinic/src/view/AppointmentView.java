/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * and open the template in the editor.
 */
package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import sunrisedentalclinic.src.controller.AppointmentController;

public class AppointmentView extends JFrame {

    private AppointmentController controller;

    // =========================================================
    // FORM FIELDS
    // =========================================================

    private JComboBox<String> patientCombo;
    private JComboBox<String> dentistCombo;
    private JComboBox<String> treatmentCombo;

    private JTextField dateField;
    private JTextField timeField;
    private JTextArea notesArea;

    private JTextField searchField;

    private JButton searchBtn;
    private JButton registerBtn;
    private JButton clearBtn;
    private JButton closeBtn;

    private JTable patientTable;
    private DefaultTableModel patientTableModel;

    private JLabel appointmentNumberLabel;

    // =========================================================
    // SAME SUNRISE DENTAL CLINIC THEME
    // =========================================================

    private final Color PRIMARY_BLUE =
            new Color(20, 105, 180);

    private final Color DARK_BLUE =
            new Color(15, 75, 130);

    private final Color LIGHT_BLUE =
            new Color(235, 247, 255);

    private final Color BORDER_BLUE =
            new Color(190, 215, 235);

    private final Color TEXT_COLOR =
            new Color(45, 55, 65);

    private final Color GREEN =
            new Color(30, 160, 90);

    private final Color SEARCH_BLUE =
            new Color(40, 125, 195);

    private final Color ORANGE =
            new Color(230, 135, 35);

    private final Color RED =
            new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public AppointmentView() {

        controller =
                new AppointmentController(this);

        initComponents();

        loadPatients();
        loadDentists();
        loadTreatments();

        generateAppointmentNumber();
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initComponents() {

        // =====================================================
        // WINDOW SETTINGS
        // =====================================================

        setTitle(
                "Sunrise Dental Clinic - Register Appointment"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(
                750,
                720
        );

        setLocationRelativeTo(null);

        setResizable(false);

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(
                LIGHT_BLUE
        );

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBackground(
                PRIMARY_BLUE
        );

        headerPanel.setPreferredSize(
                new Dimension(
                        750,
                        105
                )
        );

        JLabel headerLabel =
                new JLabel(
                        "<html>"
                        + "<center>"
                        + "<span style='font-size:25px;'>"
                        + "📝 Register New Appointment"
                        + "</span>"
                        + "<br>"
                        + "<span style='font-size:14px;'>"
                        + "Sunrise Dental Clinic"
                        + "</span>"
                        + "</center>"
                        + "</html>"
                );

        headerLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        headerLabel.setForeground(
                Color.WHITE
        );

        headerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        headerPanel.add(
                headerLabel,
                BorderLayout.CENTER
        );

        // =====================================================
        // CONTENT CONTAINER
        // =====================================================

        JPanel contentContainer =
                new JPanel(new BorderLayout());

        contentContainer.setBackground(
                LIGHT_BLUE
        );

        contentContainer.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        25,
                        10,
                        25
                )
        );

        // =====================================================
        // FORM PANEL
        // =====================================================

        JPanel formPanel =
                new JPanel(new GridBagLayout());

        formPanel.setBackground(
                Color.WHITE
        );

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                15,
                                20,
                                20,
                                20
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.insets =
                new Insets(
                        7,
                        8,
                        7,
                        8
                );

        // =====================================================
        // APPOINTMENT NUMBER
        // =====================================================

        appointmentNumberLabel =
                new JLabel(
                        "Appointment Number: "
                        + controller.generateAppointmentNumber()
                );

        appointmentNumberLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        appointmentNumberLabel.setForeground(
                GREEN
        );

        appointmentNumberLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        appointmentNumberLabel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(
                                        180,
                                        225,
                                        200
                                ),
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        appointmentNumberLabel.setBackground(
                new Color(
                        240,
                        255,
                        245
                )
        );

        appointmentNumberLabel.setOpaque(
                true
        );

        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.gridwidth = 2;

        gbc.weightx = 1;

        formPanel.add(
                appointmentNumberLabel,
                gbc
        );

        // =====================================================
        // PATIENT LABEL
        // =====================================================

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;

        JLabel patientLabel =
                createLabel(
                        "Patient *"
                );

        formPanel.add(
                patientLabel,
                gbc
        );

        // =====================================================
        // PATIENT COMBO
        // =====================================================

        patientCombo =
                new JComboBox<>();

        styleComboBox(
                patientCombo
        );

        gbc.gridx = 1;

        formPanel.add(
                patientCombo,
                gbc
        );

        // =====================================================
        // SEARCH PATIENT LABEL
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 2;

        JLabel searchLabel =
                createLabel(
                        "Search Patient"
                );

        formPanel.add(
                searchLabel,
                gbc
        );

        // =====================================================
        // SEARCH PANEL
        // =====================================================

        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        searchPanel.setBackground(
                Color.WHITE
        );

        searchField =
                new JTextField("APT-20260821-");

        styleTextField(
                searchField
        );

        searchField.addActionListener(
                e -> searchPatients()
        );

        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        searchBtn =
                createButton(
                        "🔍  SEARCH",
                        SEARCH_BLUE,
                        125
                );

        searchBtn.addActionListener(
                e -> searchPatients()
        );

        searchPanel.add(
                searchBtn,
                BorderLayout.EAST
        );

        gbc.gridx = 1;

        formPanel.add(
                searchPanel,
                gbc
        );

        // =====================================================
        // PATIENT TABLE
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 3;

        gbc.gridwidth = 2;

        gbc.fill =
                GridBagConstraints.BOTH;

        gbc.weightx = 1;
        gbc.weighty = 1;

        patientTableModel =
                new DefaultTableModel(
                        new Object[]{
                                "ID",
                                "Patient Name",
                                "Contact"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        patientTable =
                new JTable(
                        patientTableModel
                );

        patientTable.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        patientTable.setForeground(
                TEXT_COLOR
        );

        patientTable.setRowHeight(
                28
        );

        patientTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        patientTable.setGridColor(
                new Color(
                        220,
                        230,
                        240
                )
        );

        patientTable.setSelectionBackground(
                new Color(
                        205,
                        230,
                        250
                )
        );

        patientTable.setSelectionForeground(
                TEXT_COLOR
        );

        // =====================================================
        // TABLE HEADER
        // =====================================================

        JTableHeader tableHeader =
                patientTable.getTableHeader();

        tableHeader.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        tableHeader.setForeground(
                Color.WHITE
        );

        tableHeader.setBackground(
                PRIMARY_BLUE
        );

        tableHeader.setPreferredSize(
                new Dimension(
                        0,
                        32
                )
        );

        // =====================================================
        // TABLE COLUMN WIDTHS
        // =====================================================

        patientTable
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(60);

        patientTable
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(250);

        patientTable
                .getColumnModel()
                .getColumn(2)
                .setPreferredWidth(180);

        // =====================================================
        // SELECT PATIENT FROM TABLE
        // =====================================================

        patientTable.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                        int row =
                                patientTable.getSelectedRow();

                        if (row >= 0) {

                            String name =
                                    patientTableModel
                                            .getValueAt(
                                                    row,
                                                    1
                                            )
                                            .toString();

                            patientCombo.setSelectedItem(
                                    name
                            );
                        }
                    }
                }
        );

        JScrollPane tableScroll =
                new JScrollPane(
                        patientTable
                );

        tableScroll.setBorder(
                BorderFactory.createLineBorder(
                        BORDER_BLUE,
                        1
                )
        );

        tableScroll.setPreferredSize(
                new Dimension(
                        500,
                        120
                )
        );

        formPanel.add(
                tableScroll,
                gbc
        );

        // =====================================================
        // RESET GRID BAG
        // =====================================================

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 0;
        gbc.weighty = 0;

        gbc.gridwidth = 1;

        // =====================================================
        // DENTIST
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 4;

        formPanel.add(
                createLabel(
                        "Dentist *"
                ),
                gbc
        );

        dentistCombo =
                new JComboBox<>();

        styleComboBox(
                dentistCombo
        );

        gbc.gridx = 1;

        formPanel.add(
                dentistCombo,
                gbc
        );

        // =====================================================
        // TREATMENT
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 5;

        formPanel.add(
                createLabel(
                        "Treatment *"
                ),
                gbc
        );

        treatmentCombo =
                new JComboBox<>();

        styleComboBox(
                treatmentCombo
        );

        gbc.gridx = 1;

        formPanel.add(
                treatmentCombo,
                gbc
        );

        // =====================================================
        // DATE
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 6;

        formPanel.add(
                createLabel(
                        "Date (YYYY-MM-DD) *"
                ),
                gbc
        );

        dateField =
                new JTextField();

        styleTextField(
                dateField
        );

        dateField.setToolTipText(
                "Enter date in YYYY-MM-DD format"
        );

        gbc.gridx = 1;

        formPanel.add(
                dateField,
                gbc
        );

        // =====================================================
        // TIME
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 7;

        formPanel.add(
                createLabel(
                        "Time (HH:MM) *"
                ),
                gbc
        );

        timeField =
                new JTextField();

        styleTextField(
                timeField
        );

        timeField.setToolTipText(
                "Enter time in HH:MM 24-hour format"
        );

        gbc.gridx = 1;

        formPanel.add(
                timeField,
                gbc
        );

        // =====================================================
        // NOTES
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 8;

        formPanel.add(
                createLabel(
                        "Notes"
                ),
                gbc
        );

        notesArea =
                new JTextArea(
                        3,
                        20
                );

        notesArea.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        notesArea.setForeground(
                TEXT_COLOR
        );

        notesArea.setBackground(
                Color.WHITE
        );

        notesArea.setLineWrap(
                true
        );

        notesArea.setWrapStyleWord(
                true
        );

        notesArea.setMargin(
                new Insets(
                        8,
                        8,
                        8,
                        8
                )
        );

        JScrollPane notesScroll =
                new JScrollPane(
                        notesArea
                );

        notesScroll.setPreferredSize(
                new Dimension(
                        300,
                        75
                )
        );

        notesScroll.setBorder(
                BorderFactory.createLineBorder(
                        BORDER_BLUE,
                        2
                )
        );

        gbc.gridx = 1;

        formPanel.add(
                notesScroll,
                gbc
        );

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        gbc.gridx = 0;
        gbc.gridy = 9;

        gbc.gridwidth = 2;

        gbc.fill =
                GridBagConstraints.NONE;

        gbc.anchor =
                GridBagConstraints.CENTER;

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                12,
                                8
                        )
                );

        buttonPanel.setBackground(
                Color.WHITE
        );

        // =====================================================
        // REGISTER BUTTON
        // =====================================================

        registerBtn =
                createButton(
                        "✅  REGISTER APPOINTMENT",
                        GREEN,
                        205
                );

        registerBtn.addActionListener(
                e -> registerAppointment()
        );

        // =====================================================
        // CLEAR BUTTON
        // =====================================================

        clearBtn =
                createButton(
                        "🗑  CLEAR",
                        ORANGE,
                        120
                );

        clearBtn.addActionListener(
                e -> clearForm()
        );

        // =====================================================
        // CLOSE BUTTON
        // =====================================================

        closeBtn =
                createButton(
                        "✖  CLOSE",
                        RED,
                        120
                );

        closeBtn.addActionListener(
                e -> this.dispose()
        );

        buttonPanel.add(
                registerBtn
        );

        buttonPanel.add(
                clearBtn
        );

        buttonPanel.add(
                closeBtn
        );

        formPanel.add(
                buttonPanel,
                gbc
        );

        // =====================================================
        // SCROLL FORM
        // =====================================================

        JScrollPane formScroll =
                new JScrollPane(
                        formPanel
                );

        formScroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        formScroll.setBackground(
                LIGHT_BLUE
        );

        formScroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        formScroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        contentContainer.add(
                formScroll,
                BorderLayout.CENTER
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JLabel footerLabel =
                new JLabel(
                        "© 2026 Sunrise Dental Clinic - All Rights Reserved"
                );

        footerLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        footerLabel.setForeground(
                Color.GRAY
        );

        footerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        footerLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        0,
                        8,
                        0
                )
        );

        // =====================================================
        // ASSEMBLE
        // =====================================================

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                contentContainer,
                BorderLayout.CENTER
        );

        mainPanel.add(
                footerLabel,
                BorderLayout.SOUTH
        );

        add(
                mainPanel
        );

        // =====================================================
        // ENTER KEY
        // =====================================================

        getRootPane().setDefaultButton(
                registerBtn
        );

        // =====================================================
        // INITIAL FOCUS
        // =====================================================

        SwingUtilities.invokeLater(
                () -> patientCombo.requestFocusInWindow()
        );
    }

    // =========================================================
    // CREATE LABEL
    // =========================================================

    private JLabel createLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        label.setForeground(
                TEXT_COLOR
        );

        return label;
    }

    // =========================================================
    // STYLE TEXT FIELD
    // =========================================================

    private void styleTextField(
            JTextField field
    ) {

        field.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        field.setForeground(
                TEXT_COLOR
        );

        field.setBackground(
                Color.WHITE
        );

        field.setPreferredSize(
                new Dimension(
                        300,
                        40
                )
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )
                )
        );
    }

    // =========================================================
    // STYLE COMBO BOX
    // =========================================================

    private void styleComboBox(
            JComboBox<String> combo
    ) {

        combo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        combo.setForeground(
                TEXT_COLOR
        );

        combo.setBackground(
                Color.WHITE
        );

        combo.setPreferredSize(
                new Dimension(
                        300,
                        40
                )
        );
    }

    // =========================================================
    // CREATE BUTTON
    // =========================================================

    private JButton createButton(
            String text,
            Color color,
            int width
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setForeground(
                Color.WHITE
        );

        button.setBackground(
                color
        );

        button.setPreferredSize(
                new Dimension(
                        width,
                        42
                )
        );

        button.setFocusPainted(
                false
        );

        button.setBorderPainted(
                false
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        // =====================================================
        // HOVER EFFECT
        // =====================================================

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                color.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                color
                        );
                    }
                }
        );

        return button;
    }

    // =========================================================
    // LOAD PATIENTS
    // =========================================================

    private void loadPatients() {

        List<Object[]> patients =
                controller.getPatients();

        patientCombo.removeAllItems();

        for (Object[] patient : patients) {

            if (patient.length > 1 &&
                    patient[1] != null) {

                patientCombo.addItem(
                        patient[1].toString()
                );
            }
        }
    }

    // =========================================================
    // LOAD DENTISTS
    // =========================================================

    private void loadDentists() {

        List<String> dentists =
                controller.getDentists();

        dentistCombo.removeAllItems();

        for (String dentist : dentists) {

            if (dentist != null) {

                dentistCombo.addItem(
                        dentist
                );
            }
        }
    }

    // =========================================================
    // LOAD TREATMENTS
    // =========================================================

    private void loadTreatments() {

        List<Object[]> treatments =
                controller.getTreatments();

        treatmentCombo.removeAllItems();

        for (Object[] treatment : treatments) {

            if (treatment.length > 1 &&
                    treatment[1] != null) {

                treatmentCombo.addItem(
                        treatment[1].toString()
                );
            }
        }
    }

    // =========================================================
    // GENERATE APPOINTMENT NUMBER
    // =========================================================

    private void generateAppointmentNumber() {

        String number =
                controller.generateAppointmentNumber();

        appointmentNumberLabel.setText(
                "Appointment Number: "
                + number
        );
    }

    // =========================================================
    // SEARCH PATIENTS
    // =========================================================

    private void searchPatients() {

        String searchTerm =
                searchField
                        .getText()
                        .trim();

        if (searchTerm.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a patient name, ID or contact number.",
                    "Search Patient",
                    JOptionPane.WARNING_MESSAGE
            );

            searchField.requestFocus();

            return;
        }

        try {

            List<Object[]> results =
                    controller.searchPatients(
                            searchTerm
                    );

            patientTableModel.setRowCount(
                    0
            );

            for (Object[] result : results) {

                patientTableModel.addRow(
                        result
                );
            }

            if (results.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No patients found matching:\n"
                        + searchTerm,
                        "Search Result",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to search patients.\n\n"
                    + "Error: "
                    + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // REGISTER APPOINTMENT
    // =========================================================

    private void registerAppointment() {

        // -----------------------------------------------------
        // PATIENT
        // -----------------------------------------------------

        String patientName =
                (String) patientCombo.getSelectedItem();

        if (patientName == null ||
                patientName.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a patient.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );

            patientCombo.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // DENTIST
        // -----------------------------------------------------

        String dentistName =
                (String) dentistCombo.getSelectedItem();

        if (dentistName == null ||
                dentistName.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a dentist.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );

            dentistCombo.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // TREATMENT
        // -----------------------------------------------------

        String treatmentName =
                (String) treatmentCombo.getSelectedItem();

        if (treatmentName == null ||
                treatmentName.trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a treatment.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );

            treatmentCombo.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // DATE
        // -----------------------------------------------------

        String date =
                dateField
                        .getText()
                        .trim();

        if (date.isEmpty() ||
                !date.matches(
                        "\\d{4}-\\d{2}-\\d{2}"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid date.\n\n"
                    + "Required format: YYYY-MM-DD\n"
                    + "Example: 2026-08-21",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
            );

            dateField.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // TIME
        // -----------------------------------------------------

        String time =
                timeField
                        .getText()
                        .trim();

        if (time.isEmpty() ||
                !time.matches(
                        "([01]\\d|2[0-3]):[0-5]\\d"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid time.\n\n"
                    + "Required format: HH:MM\n"
                    + "Example: 14:30",
                    "Invalid Time",
                    JOptionPane.ERROR_MESSAGE
            );

            timeField.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // CONFIRMATION
        // -----------------------------------------------------

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,

                        "<html>"
                        + "<b>Confirm Appointment</b><br><br>"
                        + "Patient: "
                        + patientName
                        + "<br>"
                        + "Dentist: "
                        + dentistName
                        + "<br>"
                        + "Treatment: "
                        + treatmentName
                        + "<br>"
                        + "Date: "
                        + date
                        + "<br>"
                        + "Time: "
                        + time
                        + "</html>",

                        "Confirm Registration",

                        JOptionPane.YES_NO_OPTION,

                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm !=
                JOptionPane.YES_OPTION) {

            return;
        }

        // -----------------------------------------------------
        // REGISTER
        // -----------------------------------------------------

        try {

            String result =
                    controller.registerAppointment(
                            patientName,
                            dentistName,
                            treatmentName,
                            date,
                            time,
                            notesArea.getText()
                    );

            if ("SUCCESS".equals(result)) {

                String appointmentNumber =
                        controller.generateAppointmentNumber();

                JOptionPane.showMessageDialog(
                        this,

                        "Appointment registered successfully!\n\n"
                        + "Appointment Number: "
                        + appointmentNumber,

                        "Registration Successful",

                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();

                loadPatients();

                generateAppointmentNumber();

            } else {

                JOptionPane.showMessageDialog(
                        this,

                        "Unable to register appointment.\n\n"
                        + "Error: "
                        + result,

                        "Registration Failed",

                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,

                    "An error occurred while registering "
                    + "the appointment.\n\n"
                    + "Error: "
                    + ex.getMessage(),

                    "System Error",

                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        if (patientCombo.getItemCount() > 0) {

            patientCombo.setSelectedIndex(
                    0
            );
        }

        if (dentistCombo.getItemCount() > 0) {

            dentistCombo.setSelectedIndex(
                    0
            );
        }

        if (treatmentCombo.getItemCount() > 0) {

            treatmentCombo.setSelectedIndex(
                    0
            );
        }

        dateField.setText(
                ""
        );

        timeField.setText(
                ""
        );

        notesArea.setText(
                ""
        );

        searchField.setText(
                ""
        );

        patientTableModel.setRowCount(
                0
        );

        generateAppointmentNumber();

        patientCombo.requestFocus();
    }
}
package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

import sunrisedentalclinic.src.controller.PatientController;

public class RegisterPatientView extends JFrame {

    private PatientController controller;

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField addressField;
    private JTextField contactField;
    private JTextField emailField;
    private JTextField dobField;

    private JComboBox<String> genderCombo;

    private JButton registerBtn;
    private JButton clearBtn;
    private JButton closeBtn;

    // =========================================================
    // COLORS - SUNRISE DENTAL CLINIC THEME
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
            new Color(25, 155, 90);

    private final Color RED =
            new Color(220, 65, 65);

    private final Color ORANGE =
            new Color(230, 135, 35);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public RegisterPatientView() {

        controller = new PatientController();

        initComponents();
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initComponents() {

        setTitle(
                "Sunrise Dental Clinic - Register New Patient"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(
                700,
                700
        );

        setLocationRelativeTo(null);

        setResizable(false);

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout()
                );

        mainPanel.setBackground(
                LIGHT_BLUE
        );

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel =
                new JPanel(
                        new BorderLayout()
                );

        headerPanel.setBackground(
                PRIMARY_BLUE
        );

        headerPanel.setPreferredSize(
                new Dimension(
                        700,
                        120
                )
        );

        JPanel headerContent =
                new JPanel();

        headerContent.setLayout(
                new BoxLayout(
                        headerContent,
                        BoxLayout.Y_AXIS
                )
        );

        headerContent.setOpaque(false);

        JLabel titleLabel =
                new JLabel(
                        "👤  Register New Patient"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        titleLabel.setForeground(
                Color.WHITE
        );

        titleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel subtitleLabel =
                new JLabel(
                        "Patient Registration Management"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        subtitleLabel.setForeground(
                new Color(
                        220,
                        240,
                        255
                )
        );

        subtitleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        headerContent.add(
                Box.createVerticalStrut(20)
        );

        headerContent.add(
                titleLabel
        );

        headerContent.add(
                Box.createVerticalStrut(7)
        );

        headerContent.add(
                subtitleLabel
        );

        headerPanel.add(
                headerContent,
                BorderLayout.CENTER
        );

        // =====================================================
        // CENTER PANEL
        // =====================================================

        JPanel centerPanel =
                new JPanel(
                        new GridBagLayout()
                );

        centerPanel.setBackground(
                LIGHT_BLUE
        );

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        18,
                        35,
                        15,
                        35
                )
        );

        // =====================================================
        // FORM CARD
        // =====================================================

        JPanel formCard =
                new JPanel(
                        new GridBagLayout()
                );

        formCard.setBackground(
                Color.WHITE
        );

        formCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                20,
                                30,
                                20,
                                30
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        8
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1.0;

        // =====================================================
        // FORM TITLE
        // =====================================================

        JLabel formTitle =
                new JLabel(
                        "📝  Patient Information"
                );

        formTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        formTitle.setForeground(
                DARK_BLUE
        );

        formTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        15,
                        8
                );

        formCard.add(
                formTitle,
                gbc
        );

        // =====================================================
        // FIRST NAME
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "First Name *",
                1
        );

        firstNameField =
                createTextField();

        gbc.gridx = 1;
        gbc.gridy = 1;

        formCard.add(
                firstNameField,
                gbc
        );

        // =====================================================
        // LAST NAME
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "Last Name *",
                2
        );

        lastNameField =
                createTextField();

        gbc.gridx = 1;
        gbc.gridy = 2;

        formCard.add(
                lastNameField,
                gbc
        );

        // =====================================================
        // ADDRESS
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "Address",
                3
        );

        addressField =
                createTextField();

        gbc.gridx = 1;
        gbc.gridy = 3;

        formCard.add(
                addressField,
                gbc
        );

        // =====================================================
        // CONTACT
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "Contact Number *",
                4
        );

        contactField =
                createTextField();

        contactField.setToolTipText(
                "Enter 10-digit phone number"
        );

        gbc.gridx = 1;
        gbc.gridy = 4;

        formCard.add(
                contactField,
                gbc
        );

        // =====================================================
        // EMAIL
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "Email",
                5
        );

        emailField =
                createTextField();

        emailField.setToolTipText(
                "Enter patient's email address"
        );

        gbc.gridx = 1;
        gbc.gridy = 5;

        formCard.add(
                emailField,
                gbc
        );

        // =====================================================
        // DATE OF BIRTH
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "Date of Birth",
                6
        );

        dobField =
                createTextField();

        dobField.setToolTipText(
                "YYYY-MM-DD"
        );

        gbc.gridx = 1;
        gbc.gridy = 6;

        formCard.add(
                dobField,
                gbc
        );

        // =====================================================
        // GENDER
        // =====================================================

        addFormLabel(
                formCard,
                gbc,
                "Gender",
                7
        );

        genderCombo =
                new JComboBox<>(
                        new String[]{
                            "M",
                            "F",
                            "Other"
                        }
                );

        genderCombo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        genderCombo.setPreferredSize(
                new Dimension(
                        300,
                        38
                )
        );

        genderCombo.setBackground(
                Color.WHITE
        );

        gbc.gridx = 1;
        gbc.gridy = 7;

        formCard.add(
                genderCombo,
                gbc
        );

        // =====================================================
        // REQUIRED INFORMATION
        // =====================================================

        JLabel requiredLabel =
                new JLabel(
                        "* Required fields"
                );

        requiredLabel.setFont(
                new Font(
                        "Arial",
                        Font.ITALIC,
                        11
                )
        );

        requiredLabel.setForeground(
                Color.GRAY
        );

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        10,
                        8,
                        5,
                        8
                );

        formCard.add(
                requiredLabel,
                gbc
        );

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                12,
                                5
                        )
                );

        buttonPanel.setOpaque(false);

        registerBtn =
                createButton(
                        "✓  REGISTER",
                        GREEN
                );

        registerBtn.setPreferredSize(
                new Dimension(
                        145,
                        42
                )
        );

        registerBtn.addActionListener(
                e -> registerPatient()
        );

        clearBtn =
                createButton(
                        "↻  CLEAR",
                        ORANGE
                );

        clearBtn.setPreferredSize(
                new Dimension(
                        110,
                        42
                )
        );

        clearBtn.addActionListener(
                e -> clearForm()
        );

        closeBtn =
                createButton(
                        "✖  CLOSE",
                        RED
                );

        closeBtn.setPreferredSize(
                new Dimension(
                        110,
                        42
                )
        );

        closeBtn.addActionListener(
                e -> dispose()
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

        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        12,
                        8,
                        0,
                        8
                );

        formCard.add(
                buttonPanel,
                gbc
        );

        // =====================================================
        // ADD CARD
        // =====================================================

        centerPanel.add(
                formCard
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JPanel footerPanel =
                new JPanel(
                        new BorderLayout()
                );

        footerPanel.setBackground(
                LIGHT_BLUE
        );

        footerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        0,
                        10,
                        0
                )
        );

        JLabel footerLabel =
                new JLabel(
                        "© 2026 Sunrise Dental Clinic  |  Receptionist Portal"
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

        footerPanel.add(
                footerLabel,
                BorderLayout.CENTER
        );

        // =====================================================
        // ASSEMBLE
        // =====================================================

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                footerPanel,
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
                () -> firstNameField.requestFocusInWindow()
        );
    }

    // =========================================================
    // ADD FORM LABEL
    // =========================================================

    private void addFormLabel(
            JPanel panel,
            GridBagConstraints gbc,
            String text,
            int row
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        label.setForeground(
                TEXT_COLOR
        );

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        12
                );

        panel.add(
                label,
                gbc
        );
    }

    // =========================================================
    // CREATE TEXT FIELD
    // =========================================================

    private JTextField createTextField() {

        JTextField field =
                new JTextField();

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
                new Color(
                        250,
                        252,
                        255
                )
        );

        field.setPreferredSize(
                new Dimension(
                        300,
                        38
                )
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )
                )
        );

        return field;
    }

    // =========================================================
    // CREATE BUTTON
    // =========================================================

    private JButton createButton(
            String text,
            Color background
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        button.setForeground(
                Color.WHITE
        );

        button.setBackground(
                background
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

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                background.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                background
                        );
                    }
                }
        );

        return button;
    }

    // =========================================================
    // REGISTER PATIENT
    // =========================================================

    private void registerPatient() {

        String firstName =
                firstNameField
                        .getText()
                        .trim();

        String lastName =
                lastNameField
                        .getText()
                        .trim();

        String address =
                addressField
                        .getText()
                        .trim();

        String contact =
                contactField
                        .getText()
                        .trim();

        String email =
                emailField
                        .getText()
                        .trim();

        String dob =
                dobField
                        .getText()
                        .trim();

        String gender =
                (String) genderCombo
                        .getSelectedItem();

        // =====================================================
        // FIRST NAME / LAST NAME
        // =====================================================

        if (firstName.isEmpty()
                || lastName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "First Name and Last Name are required.",
                    "Required Information",
                    JOptionPane.WARNING_MESSAGE
            );

            if (firstName.isEmpty()) {

                firstNameField.requestFocus();

            } else {

                lastNameField.requestFocus();
            }

            return;
        }

        // =====================================================
        // CONTACT VALIDATION
        // =====================================================

        if (contact.isEmpty()
                || !contact.matches(
                        "\\d{10}"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid 10-digit contact number.\n\n"
                    + "Example: 0771234567",
                    "Invalid Contact Number",
                    JOptionPane.ERROR_MESSAGE
            );

            contactField.requestFocus();

            return;
        }

        // =====================================================
        // EMAIL VALIDATION
        // =====================================================

        if (!email.isEmpty()
                && !email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Invalid Email",
                    JOptionPane.ERROR_MESSAGE
            );

            emailField.requestFocus();

            return;
        }

        // =====================================================
        // DOB VALIDATION
        // =====================================================

        if (!dob.isEmpty()
                && !dob.matches(
                        "\\d{4}-\\d{2}-\\d{2}"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid date of birth.\n\n"
                    + "Required format: YYYY-MM-DD\n"
                    + "Example: 1995-08-21",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
            );

            dobField.requestFocus();

            return;
        }

        // =====================================================
        // CONFIRMATION
        // =====================================================

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Please confirm the patient information.\n\n"
                        + "Name: "
                        + firstName
                        + " "
                        + lastName
                        + "\n"
                        + "Contact: "
                        + contact
                        + "\n"
                        + "Gender: "
                        + gender,
                        "Confirm Patient Registration",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm
                != JOptionPane.YES_OPTION) {

            return;
        }

        // =====================================================
        // DATABASE REGISTRATION
        // =====================================================

        boolean success =
                controller.registerPatient(
                        firstName,
                        lastName,
                        address,
                        contact,
                        email,
                        dob,
                        gender
                );

        // =====================================================
        // SUCCESS
        // =====================================================

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "✓ Patient registered successfully!\n\n"
                    + "Patient Name: "
                    + firstName
                    + " "
                    + lastName
                    + "\n"
                    + "Contact: "
                    + contact,
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "✖ Failed to register patient.\n\n"
                    + "Please check the information and try again.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        firstNameField.setText("");

        lastNameField.setText("");

        addressField.setText("");

        contactField.setText("");

        emailField.setText("");

        dobField.setText("");

        genderCombo.setSelectedIndex(
                0
        );

        firstNameField.requestFocusInWindow();
    }
}
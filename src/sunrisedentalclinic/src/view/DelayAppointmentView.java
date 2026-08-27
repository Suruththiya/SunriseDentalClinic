package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

import sunrisedentalclinic.src.controller.AppointmentController;

public class DelayAppointmentView extends JFrame {

    private AppointmentController controller;

    private JTextField searchField;
    private JTextField newDateField;
    private JTextField newTimeField;
    private JTextField reasonField;

    private JButton searchBtn;
    private JButton delayBtn;
    private JButton clearBtn;
    private JButton closeBtn;

    private JTextArea displayArea;

    private String currentAppointmentNumber;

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

    private final Color ORANGE =
            new Color(230, 135, 35);

    private final Color GREEN =
            new Color(25, 155, 90);

    private final Color RED =
            new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public DelayAppointmentView() {

        controller = new AppointmentController();

        initComponents();
    }

    // =========================================================
    // INITIALIZE
    // =========================================================

    private void initComponents() {

        setTitle(
                "Sunrise Dental Clinic - Delay / Reschedule Appointment"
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
                        750,
                        115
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
                        "⏰  Delay / Reschedule Appointment"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        27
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
                        "Dentist Appointment Management"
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
        // CENTER
        // =====================================================

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        centerPanel.setBackground(
                LIGHT_BLUE
        );

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        18,
                        25,
                        15,
                        25
                )
        );

        // =====================================================
        // SEARCH CARD
        // =====================================================

        JPanel searchCard =
                new JPanel(
                        new BorderLayout(
                                12,
                                0
                        )
                );

        searchCard.setBackground(
                Color.WHITE
        );

        searchCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                15,
                                18,
                                15,
                                18
                        )
                )
        );

        JLabel searchLabel =
                new JLabel(
                        "Appointment Number"
                );

        searchLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        searchLabel.setForeground(
                TEXT_COLOR
        );

        searchField =
                createTextField();

        searchField.setToolTipText(
                "Enter appointment number"
        );

        searchBtn =
                createButton(
                        "🔍  SEARCH",
                        PRIMARY_BLUE
                );

        searchBtn.setPreferredSize(
                new Dimension(
                        120,
                        40
                )
        );

        searchBtn.addActionListener(
                e -> searchAppointment()
        );

        searchCard.add(
                searchLabel,
                BorderLayout.WEST
        );

        searchCard.add(
                searchField,
                BorderLayout.CENTER
        );

        searchCard.add(
                searchBtn,
                BorderLayout.EAST
        );

        centerPanel.add(
                searchCard,
                BorderLayout.NORTH
        );

        // =====================================================
        // CONTENT PANEL
        // =====================================================

        JPanel contentPanel =
                new JPanel(
                        new BorderLayout(
                                15,
                                15
                        )
                );

        contentPanel.setOpaque(false);

        // =====================================================
        // APPOINTMENT DETAILS CARD
        // =====================================================

        JPanel detailsCard =
                new JPanel(
                        new BorderLayout()
                );

        detailsCard.setBackground(
                Color.WHITE
        );

        detailsCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                12,
                                15,
                                15,
                                15
                        )
                )
        );

        JLabel detailsTitle =
                new JLabel(
                        "📋  Current Appointment Details"
                );

        detailsTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        detailsTitle.setForeground(
                DARK_BLUE
        );

        detailsTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        0,
                        10,
                        0
                )
        );

        detailsCard.add(
                detailsTitle,
                BorderLayout.NORTH
        );

        displayArea =
                new JTextArea();

        displayArea.setEditable(false);

        displayArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        13
                )
        );

        displayArea.setForeground(
                TEXT_COLOR
        );

        displayArea.setBackground(
                new Color(
                        248,
                        252,
                        255
                )
        );

        displayArea.setLineWrap(
                true
        );

        displayArea.setWrapStyleWord(
                true
        );

        displayArea.setBorder(
                BorderFactory.createEmptyBorder(
                        12,
                        12,
                        12,
                        12
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        displayArea
                );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        BORDER_BLUE
                )
        );

        detailsCard.add(
                scrollPane,
                BorderLayout.CENTER
        );

        contentPanel.add(
                detailsCard,
                BorderLayout.CENTER
        );

        // =====================================================
        // RESCHEDULE CARD
        // =====================================================

        JPanel rescheduleCard =
                new JPanel(
                        new GridBagLayout()
                );

        rescheduleCard.setBackground(
                Color.WHITE
        );

        rescheduleCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(
                                        235,
                                        190,
                                        125
                                ),
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                15,
                                20,
                                15,
                                20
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

        // -----------------------------------------------------
        // Card title
        // -----------------------------------------------------

        JLabel rescheduleTitle =
                new JLabel(
                        "🔄  New Appointment Schedule"
                );

        rescheduleTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        rescheduleTitle.setForeground(
                new Color(
                        180,
                        95,
                        10
                )
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        12,
                        8
                );

        rescheduleCard.add(
                rescheduleTitle,
                gbc
        );

        // =====================================================
        // DATE
        // =====================================================

        JLabel dateLabel =
                createLabel(
                        "New Date *"
                );

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        8
                );

        rescheduleCard.add(
                dateLabel,
                gbc
        );

        newDateField =
                createTextField();

        newDateField.setToolTipText(
                "YYYY-MM-DD"
        );

        gbc.gridx = 1;

        rescheduleCard.add(
                newDateField,
                gbc
        );

        // =====================================================
        // TIME
        // =====================================================

        JLabel timeLabel =
                createLabel(
                        "New Time *"
                );

        gbc.gridx = 0;
        gbc.gridy = 2;

        rescheduleCard.add(
                timeLabel,
                gbc
        );

        newTimeField =
                createTextField();

        newTimeField.setToolTipText(
                "HH:MM (24-hour format)"
        );

        gbc.gridx = 1;

        rescheduleCard.add(
                newTimeField,
                gbc
        );

        // =====================================================
        // REASON
        // =====================================================

        JLabel reasonLabel =
                createLabel(
                        "Reason for Delay"
                );

        gbc.gridx = 0;
        gbc.gridy = 3;

        rescheduleCard.add(
                reasonLabel,
                gbc
        );

        reasonField =
                createTextField();

        reasonField.setToolTipText(
                "Reason for rescheduling"
        );

        gbc.gridx = 1;

        rescheduleCard.add(
                reasonField,
                gbc
        );

        contentPanel.add(
                rescheduleCard,
                BorderLayout.SOUTH
        );

        centerPanel.add(
                contentPanel,
                BorderLayout.CENTER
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

        delayBtn =
                createButton(
                        "⏰  RESCHEDULE",
                        ORANGE
                );

        delayBtn.setPreferredSize(
                new Dimension(
                        165,
                        42
                )
        );

        delayBtn.addActionListener(
                e -> delayAppointment()
        );

        clearBtn =
                createButton(
                        "↻  CLEAR",
                        PRIMARY_BLUE
                );

        clearBtn.setPreferredSize(
                new Dimension(
                        115,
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
                        115,
                        42
                )
        );

        closeBtn.addActionListener(
                e -> dispose()
        );

        buttonPanel.add(
                delayBtn
        );

        buttonPanel.add(
                clearBtn
        );

        buttonPanel.add(
                closeBtn
        );

        centerPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JLabel footerLabel =
                new JLabel(
                        "© 2026 Sunrise Dental Clinic  |  Dentist Appointment Management"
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
                        10,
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
                centerPanel,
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
                searchBtn
        );

        // =====================================================
        // INITIAL STATE
        // =====================================================

        delayBtn.setEnabled(false);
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
                        13
                )
        );

        label.setForeground(
                TEXT_COLOR
        );

        return label;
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
                        200,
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

                        if (button.isEnabled()) {

                            button.setBackground(
                                    background.darker()
                            );
                        }
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        if (button.isEnabled()) {

                            button.setBackground(
                                    background
                            );
                        }
                    }
                }
        );

        return button;
    }

    // =========================================================
    // SEARCH APPOINTMENT
    // =========================================================

    private void searchAppointment() {

        String appointmentNumber =
                searchField
                        .getText()
                        .trim()
                        .toUpperCase();

        if (appointmentNumber.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter an appointment number.",
                    "Appointment Required",
                    JOptionPane.WARNING_MESSAGE
            );

            searchField.requestFocus();

            return;
        }

        currentAppointmentNumber =
                appointmentNumber;

        String details =
                controller.getAppointmentDetails(
                        appointmentNumber
                );

        if (details != null
                && !details.contains(
                        "No appointment found"
                )) {

            displayArea.setText(
                    details
            );

            sunrisedentalclinic.src.model.AppointmentModel.Appointment app =
                    controller.getAppointmentByNumber(
                            appointmentNumber
                    );

            if (app != null) {

                newDateField.setText(
                        app.getDate()
                );

                newTimeField.setText(
                        app.getTime()
                );

                delayBtn.setEnabled(
                        true
                );
            }

        } else {

            displayArea.setText(
                    "✖  No appointment found\n\n"
                    + "Appointment Number: "
                    + appointmentNumber
            );

            delayBtn.setEnabled(
                    false
            );

            JOptionPane.showMessageDialog(
                    this,
                    "No appointment found with number:\n"
                    + appointmentNumber,
                    "Appointment Not Found",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // DELAY / RESCHEDULE
    // =========================================================

    private void delayAppointment() {

        if (currentAppointmentNumber == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please search for an appointment first.",
                    "Appointment Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String newDate =
                newDateField
                        .getText()
                        .trim();

        String newTime =
                newTimeField
                        .getText()
                        .trim();

        String reason =
                reasonField
                        .getText()
                        .trim();

        // -----------------------------------------------------
        // DATE VALIDATION
        // -----------------------------------------------------

        if (newDate.isEmpty()
                || !newDate.matches(
                        "\\d{4}-\\d{2}-\\d{2}"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid date.\n\n"
                    + "Required format: YYYY-MM-DD",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
            );

            newDateField.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // TIME VALIDATION
        // -----------------------------------------------------

        if (newTime.isEmpty()
                || !newTime.matches(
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

            newTimeField.requestFocus();

            return;
        }

        // -----------------------------------------------------
        // REASON
        // -----------------------------------------------------

        if (reason.isEmpty()) {

            int reasonConfirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "No reason has been provided.\n\n"
                            + "Do you want to continue?",
                            "Reason Not Provided",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );

            if (reasonConfirm
                    != JOptionPane.YES_OPTION) {

                reasonField.requestFocus();

                return;
            }
        }

        // -----------------------------------------------------
        // CONFIRMATION
        // -----------------------------------------------------

        String message =
                "Are you sure you want to reschedule this appointment?\n\n"
                + "Appointment: "
                + currentAppointmentNumber
                + "\n\n"
                + "New Date: "
                + newDate
                + "\n"
                + "New Time: "
                + newTime
                + "\n\n"
                + "Reason: "
                + (
                    reason.isEmpty()
                    ? "Not specified"
                    : reason
                );

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        message,
                        "Confirm Reschedule",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm
                != JOptionPane.YES_OPTION) {

            return;
        }

        // -----------------------------------------------------
        // DATABASE UPDATE
        // -----------------------------------------------------

        boolean success =
                controller.delayAppointment(
                        currentAppointmentNumber,
                        newDate,
                        newTime,
                        reason
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "✓ Appointment rescheduled successfully!\n\n"
                    + "Appointment: "
                    + currentAppointmentNumber
                    + "\n"
                    + "New Date: "
                    + newDate
                    + "\n"
                    + "New Time: "
                    + newTime,
                    "Appointment Updated",
                    JOptionPane.INFORMATION_MESSAGE
            );

            searchAppointment();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "✖ Failed to reschedule the appointment.\n\n"
                    + "Please check the appointment and try again.",
                    "Update Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // CLEAR FORM
    // =========================================================

    private void clearForm() {

        searchField.setText("");

        newDateField.setText("");

        newTimeField.setText("");

        reasonField.setText("");

        displayArea.setText("");

        currentAppointmentNumber =
                null;

        delayBtn.setEnabled(
                false
        );

        searchField.requestFocus();
    }
}
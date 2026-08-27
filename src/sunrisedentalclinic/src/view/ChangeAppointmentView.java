package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

import sunrisedentalclinic.src.controller.AppointmentController;
import sunrisedentalclinic.src.model.AppointmentModel;

public class ChangeAppointmentView extends JFrame {

    private AppointmentController controller;

    private JTextField searchField;
    private JTextField dateField;
    private JTextField timeField;

    private JButton searchBtn;
    private JButton updateBtn;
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

    private final Color VERY_LIGHT_BLUE =
            new Color(248, 252, 255);

    private final Color BORDER_BLUE =
            new Color(190, 215, 235);

    private final Color TEXT_COLOR =
            new Color(45, 55, 65);

    private final Color GREEN =
            new Color(25, 155, 90);

    private final Color ORANGE =
            new Color(225, 135, 35);

    private final Color RED =
            new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public ChangeAppointmentView() {

        controller = new AppointmentController();

        initComponents();
    }

    // =========================================================
    // INITIALIZE
    // =========================================================

    private void initComponents() {

        setTitle(
                "Sunrise Dental Clinic - Change Appointment"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(
                720,
                700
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
                new Dimension(720, 120)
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
                        "☀  Sunrise Dental Clinic"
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
                        "Change Appointment Date & Time"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        15
                )
        );

        subtitleLabel.setForeground(
                new Color(220, 240, 255)
        );

        subtitleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel adminLabel =
                new JLabel(
                        "Administrator Appointment Management"
                );

        adminLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        adminLabel.setForeground(
                new Color(200, 225, 245)
        );

        adminLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        headerContent.add(
                Box.createVerticalStrut(18)
        );

        headerContent.add(
                titleLabel
        );

        headerContent.add(
                Box.createVerticalStrut(5)
        );

        headerContent.add(
                subtitleLabel
        );

        headerContent.add(
                Box.createVerticalStrut(4)
        );

        headerContent.add(
                adminLabel
        );

        headerPanel.add(
                headerContent,
                BorderLayout.CENTER
        );

        // =====================================================
        // CENTER CONTENT
        // =====================================================

        JPanel centerPanel =
                new JPanel();

        centerPanel.setLayout(
                new BoxLayout(
                        centerPanel,
                        BoxLayout.Y_AXIS
                )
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
        // SEARCH CARD
        // =====================================================

        JPanel searchCard =
                createCardPanel();

        searchCard.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );

        JLabel searchTitle =
                new JLabel(
                        "🔍  Find Appointment"
                );

        searchTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        searchTitle.setForeground(
                DARK_BLUE
        );

        searchTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        0,
                        5,
                        0
                )
        );

        searchCard.add(
                searchTitle,
                BorderLayout.NORTH
        );

        JPanel searchInputPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                0
                        )
                );

        searchInputPanel.setOpaque(false);

        JLabel searchLabel =
                new JLabel(
                        "Appointment Number:"
                );

        searchLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        searchLabel.setForeground(
                TEXT_COLOR
        );

        searchField =
                new JTextField();

        styleTextField(
                searchField
        );

        searchField.setToolTipText(
                "Enter appointment number"
        );

        searchBtn =
                createButton(
                        "🔍  SEARCH",
                        PRIMARY_BLUE,
                        125
                );

        searchBtn.addActionListener(
                e -> searchAppointment()
        );

        searchInputPanel.add(
                searchLabel,
                BorderLayout.WEST
        );

        searchInputPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        searchInputPanel.add(
                searchBtn,
                BorderLayout.EAST
        );

        searchCard.add(
                searchInputPanel,
                BorderLayout.CENTER
        );

        centerPanel.add(
                searchCard
        );

        centerPanel.add(
                Box.createVerticalStrut(12)
        );

        // =====================================================
        // APPOINTMENT DETAILS CARD
        // =====================================================

        JPanel detailsCard =
                createCardPanel();

        detailsCard.setLayout(
                new BorderLayout(
                        10,
                        10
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
                        17
                )
        );

        detailsTitle.setForeground(
                DARK_BLUE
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
                VERY_LIGHT_BLUE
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

        displayArea.setText(
                "Search for an appointment to display its details."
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

        scrollPane.setPreferredSize(
                new Dimension(
                        620,
                        200
                )
        );

        detailsCard.add(
                scrollPane,
                BorderLayout.CENTER
        );

        centerPanel.add(
                detailsCard
        );

        centerPanel.add(
                Box.createVerticalStrut(12)
        );

        // =====================================================
        // UPDATE CARD
        // =====================================================

        JPanel updateCard =
                createCardPanel();

        updateCard.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );

        JLabel updateTitle =
                new JLabel(
                        "🔄  Update Appointment Date & Time"
                );

        updateTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        updateTitle.setForeground(
                DARK_BLUE
        );

        updateCard.add(
                updateTitle,
                BorderLayout.NORTH
        );

        JPanel fieldsPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                10,
                                0
                        )
                );

        fieldsPanel.setOpaque(false);

        // -----------------------------------------------------
        // DATE
        // -----------------------------------------------------

        JPanel datePanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                5
                        )
                );

        datePanel.setOpaque(false);

        JLabel dateLabel =
                new JLabel(
                        "New Date"
                );

        dateLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        dateLabel.setForeground(
                TEXT_COLOR
        );

        dateField =
                new JTextField();

        styleTextField(
                dateField
        );

        dateField.setToolTipText(
                "YYYY-MM-DD"
        );

        datePanel.add(
                dateLabel,
                BorderLayout.NORTH
        );

        datePanel.add(
                dateField,
                BorderLayout.CENTER
        );

        // -----------------------------------------------------
        // TIME
        // -----------------------------------------------------

        JPanel timePanel =
                new JPanel(
                        new BorderLayout(
                                0,
                                5
                        )
                );

        timePanel.setOpaque(false);

        JLabel timeLabel =
                new JLabel(
                        "New Time"
                );

        timeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        timeLabel.setForeground(
                TEXT_COLOR
        );

        timeField =
                new JTextField();

        styleTextField(
                timeField
        );

        timeField.setToolTipText(
                "HH:MM"
        );

        timePanel.add(
                timeLabel,
                BorderLayout.NORTH
        );

        timePanel.add(
                timeField,
                BorderLayout.CENTER
        );

        // -----------------------------------------------------
        // DATE FORMAT
        // -----------------------------------------------------

        JLabel dateFormat =
                new JLabel(
                        "Format: YYYY-MM-DD"
                );

        dateFormat.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        dateFormat.setForeground(
                Color.GRAY
        );

        // -----------------------------------------------------
        // TIME FORMAT
        // -----------------------------------------------------

        JLabel timeFormat =
                new JLabel(
                        "Format: HH:MM (24-hour)"
                );

        timeFormat.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        timeFormat.setForeground(
                Color.GRAY
        );

        // Create wrapper panels

        JPanel dateWrapper =
                new JPanel(
                        new BorderLayout(
                                0,
                                3
                        )
                );

        dateWrapper.setOpaque(false);

        dateWrapper.add(
                datePanel,
                BorderLayout.CENTER
        );

        dateWrapper.add(
                dateFormat,
                BorderLayout.SOUTH
        );

        JPanel timeWrapper =
                new JPanel(
                        new BorderLayout(
                                0,
                                3
                        )
                );

        timeWrapper.setOpaque(false);

        timeWrapper.add(
                timePanel,
                BorderLayout.CENTER
        );

        timeWrapper.add(
                timeFormat,
                BorderLayout.SOUTH
        );

        fieldsPanel.add(
                dateWrapper
        );

        fieldsPanel.add(
                timeWrapper
        );

        updateCard.add(
                fieldsPanel,
                BorderLayout.CENTER
        );

        centerPanel.add(
                updateCard
        );

        centerPanel.add(
                Box.createVerticalStrut(12)
        );

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );

        buttonPanel.setBackground(
                LIGHT_BLUE
        );

        updateBtn =
                createButton(
                        "✓  UPDATE APPOINTMENT",
                        GREEN,
                        210
                );

        updateBtn.addActionListener(
                e -> updateAppointment()
        );

        clearBtn =
                createButton(
                        "↻  CLEAR",
                        ORANGE,
                        120
                );

        clearBtn.addActionListener(
                e -> clearForm()
        );

        closeBtn =
                createButton(
                        "✖  CLOSE",
                        RED,
                        120
                );

        closeBtn.addActionListener(
                e -> dispose()
        );

        buttonPanel.add(
                updateBtn
        );

        buttonPanel.add(
                clearBtn
        );

        buttonPanel.add(
                closeBtn
        );

        centerPanel.add(
                buttonPanel
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JLabel footerLabel =
                new JLabel(
                        "© 2026 Sunrise Dental Clinic - Appointment Management"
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
        // ENTER KEY = SEARCH
        // =====================================================

        searchField.addActionListener(
                e -> searchAppointment()
        );
    }

    // =========================================================
    // CREATE CARD
    // =========================================================

    private JPanel createCardPanel() {

        JPanel panel =
                new JPanel();

        panel.setBackground(
                Color.WHITE
        );

        panel.setBorder(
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

        return panel;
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
                new Color(
                        250,
                        252,
                        255
                )
        );

        field.setPreferredSize(
                new Dimension(
                        180,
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
    }

    // =========================================================
    // CREATE BUTTON
    // =========================================================

    private JButton createButton(
            String text,
            Color background,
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
                        13
                )
        );

        button.setForeground(
                Color.WHITE
        );

        button.setBackground(
                background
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
    // SEARCH APPOINTMENT
    // =========================================================

    private void searchAppointment() {

        String appointmentNumber =
                searchField.getText()
                        .trim()
                        .toUpperCase();

        if (appointmentNumber.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter an appointment number.",
                    "Search Required",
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

            AppointmentModel.Appointment app =
                    controller.getAppointmentByNumber(
                            appointmentNumber
                    );

            if (app != null) {

                dateField.setText(
                        app.getDate()
                );

                timeField.setText(
                        app.getTime()
                );
            }

        } else {

            displayArea.setText(
                    "✖  No appointment found\n\n"
                    + "Appointment Number: "
                    + appointmentNumber
            );

            dateField.setText("");
            timeField.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "No appointment found.",
                    "Appointment Not Found",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // UPDATE APPOINTMENT
    // =========================================================

    private void updateAppointment() {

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
                dateField.getText().trim();

        String newTime =
                timeField.getText().trim();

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

            dateField.requestFocus();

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
                    + "Required format: HH:MM (24-hour)",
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

                        "Are you sure you want to update this appointment?\n\n"
                        + "Appointment: "
                        + currentAppointmentNumber
                        + "\n"
                        + "New Date: "
                        + newDate
                        + "\n"
                        + "New Time: "
                        + newTime,

                        "Confirm Appointment Update",

                        JOptionPane.YES_NO_OPTION,

                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // -----------------------------------------------------
        // DATABASE UPDATE
        // -----------------------------------------------------

        boolean success =
                controller.updateAppointmentDateTime(
                        currentAppointmentNumber,
                        newDate,
                        newTime
                );

        if (success) {

            JOptionPane.showMessageDialog(
                    this,

                    "✓ Appointment updated successfully!\n\n"
                    + "Appointment: "
                    + currentAppointmentNumber
                    + "\n"
                    + "New Date: "
                    + newDate
                    + "\n"
                    + "New Time: "
                    + newTime,

                    "Update Successful",

                    JOptionPane.INFORMATION_MESSAGE
            );

            searchAppointment();

        } else {

            JOptionPane.showMessageDialog(
                    this,

                    "✖ Failed to update appointment.\n\n"
                    + "Please check the appointment details "
                    + "and try again.",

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

        dateField.setText("");

        timeField.setText("");

        displayArea.setText(
                "Search for an appointment to display its details."
        );

        currentAppointmentNumber = null;

        searchField.requestFocus();
    }
}
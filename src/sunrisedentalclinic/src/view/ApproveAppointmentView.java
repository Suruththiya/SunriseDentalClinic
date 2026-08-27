package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

import sunrisedentalclinic.src.controller.AppointmentController;
import sunrisedentalclinic.src.model.AppointmentModel;

public class ApproveAppointmentView extends JFrame {

    private AppointmentController controller;

    private JTextField searchField;
    private JButton refreshBtn;
    private JButton approveBtn;
    private JButton closeBtn;

    private JTextArea displayArea;

    private String currentAppointmentNumber;

    private JList<String> pendingList;
    private DefaultListModel<String> listModel;

    // =========================================================
    // COLORS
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

    private final Color DARK_GREEN =
            new Color(20, 125, 72);

    private final Color RED =
            new Color(220, 65, 65);

    private final Color LIGHT_GREEN =
            new Color(240, 250, 245);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public ApproveAppointmentView() {

        controller = new AppointmentController();

        initComponents();

        loadPendingAppointments();
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initComponents() {

        setTitle("Sunrise Dental Clinic - Approve Appointment");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setSize(900, 650);

        setLocationRelativeTo(null);

        setResizable(false);

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(LIGHT_BLUE);

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBackground(PRIMARY_BLUE);

        headerPanel.setPreferredSize(
                new Dimension(900, 105)
        );

        // Header content

        JPanel headerContent =
                new JPanel();

        headerContent.setLayout(
                new BoxLayout(
                        headerContent,
                        BoxLayout.Y_AXIS
                )
        );

        headerContent.setOpaque(false);

        // Title

        JLabel titleLabel =
                new JLabel(
                        "Approve Appointment"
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

        // Subtitle

        JLabel subtitleLabel =
                new JLabel(
                        "Review and approve scheduled patient appointments"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        subtitleLabel.setForeground(
                new Color(220, 240, 255)
        );

        subtitleLabel.setAlignmentX(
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

        headerPanel.add(
                headerContent,
                BorderLayout.CENTER
        );

        // =====================================================
        // CENTER PANEL
        // =====================================================

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(15, 15)
                );

        centerPanel.setBackground(
                LIGHT_BLUE
        );

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        20,
                        10,
                        20
                )
        );

        // =====================================================
        // LEFT CARD
        // =====================================================

        JPanel leftCard =
                createCard();

        leftCard.setPreferredSize(
                new Dimension(340, 450)
        );

        // -----------------------------------------------------
        // Left title
        // -----------------------------------------------------

        JPanel leftTitlePanel =
                new JPanel(
                        new BorderLayout()
                );

        leftTitlePanel.setOpaque(false);

        JLabel pendingTitle =
                new JLabel(
                        "Pending Appointments"
                );

        pendingTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        pendingTitle.setForeground(
                DARK_BLUE
        );

        leftTitlePanel.add(
                pendingTitle,
                BorderLayout.WEST
        );

        // Count label

        JLabel countLabel =
                new JLabel(" ");

        countLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        countLabel.setForeground(
                GREEN
        );

        leftTitlePanel.add(
                countLabel,
                BorderLayout.EAST
        );

        leftCard.add(
                leftTitlePanel,
                BorderLayout.NORTH
        );

        // -----------------------------------------------------
        // List
        // -----------------------------------------------------

        listModel =
                new DefaultListModel<>();

        pendingList =
                new JList<>(
                        listModel
                );

        pendingList.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        pendingList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        pendingList.setFixedCellHeight(
                52
        );

        pendingList.setBackground(
                Color.WHITE
        );

        pendingList.setForeground(
                TEXT_COLOR
        );

        pendingList.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        5,
                        5,
                        5
                )
        );

        // Custom selection

        pendingList.setSelectionBackground(
                new Color(215, 238, 255)
        );

        pendingList.setSelectionForeground(
                DARK_BLUE
        );

        pendingList.addListSelectionListener(
                e -> {

                    if (!e.getValueIsAdjusting()) {

                        String selected =
                                pendingList.getSelectedValue();

                        if (selected != null &&
                                !selected.equals(
                                        "No pending appointments"
                                )) {

                            String[] parts =
                                    selected.split(
                                            " - "
                                    );

                            if (parts.length > 0) {

                                searchField.setText(
                                        parts[0]
                                );

                                searchAppointment();
                            }
                        }
                    }
                }
        );

        JScrollPane listScroll =
                new JScrollPane(
                        pendingList
                );

        listScroll.setBorder(
                BorderFactory.createLineBorder(
                        BORDER_BLUE
                )
        );

        leftCard.add(
                listScroll,
                BorderLayout.CENTER
        );

        // =====================================================
        // RIGHT CARD
        // =====================================================

        JPanel rightCard =
                createCard();

        // -----------------------------------------------------
        // Right header
        // -----------------------------------------------------

        JPanel rightHeader =
                new JPanel(
                        new BorderLayout(
                                10,
                                5
                        )
                );

        rightHeader.setOpaque(false);

        JLabel detailsTitle =
                new JLabel(
                        "Appointment Details"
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

        rightHeader.add(
                detailsTitle,
                BorderLayout.NORTH
        );

        // -----------------------------------------------------
        // Search area
        // -----------------------------------------------------

        JPanel searchPanel =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        searchPanel.setOpaque(false);

        JLabel appointmentLabel =
                new JLabel(
                        "Appointment No:"
                );

        appointmentLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        appointmentLabel.setForeground(
                TEXT_COLOR
        );

        searchPanel.add(
                appointmentLabel,
                BorderLayout.WEST
        );

        searchField =
                new JTextField();

        searchField.setEditable(false);

        searchField.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        searchField.setBackground(
                new Color(
                        248,
                        251,
                        255
                )
        );

        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER_BLUE
                        ),
                        BorderFactory.createEmptyBorder(
                                5,
                                10,
                                5,
                                10
                        )
                )
        );

        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        refreshBtn =
                new JButton(
                        "Refresh"
                );

        styleButton(
                refreshBtn,
                PRIMARY_BLUE,
                100,
                35
        );

        refreshBtn.addActionListener(
                e -> searchAppointment()
        );

        searchPanel.add(
                refreshBtn,
                BorderLayout.EAST
        );

        rightHeader.add(
                searchPanel,
                BorderLayout.SOUTH
        );

        rightCard.add(
                rightHeader,
                BorderLayout.NORTH
        );

        // =====================================================
        // DISPLAY AREA
        // =====================================================

        displayArea =
                new JTextArea();

        displayArea.setEditable(
                false
        );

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
                        250,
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

        JScrollPane displayScroll =
                new JScrollPane(
                        displayArea
                );

        displayScroll.setBorder(
                BorderFactory.createLineBorder(
                        BORDER_BLUE
                )
        );

        rightCard.add(
                displayScroll,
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
                                10
                        )
                );

        buttonPanel.setOpaque(false);

        approveBtn =
                new JButton(
                        "Approve Appointment"
                );

        styleButton(
                approveBtn,
                GREEN,
                210,
                42
        );

        approveBtn.setEnabled(
                false
        );

        approveBtn.addActionListener(
                e -> approveAppointment()
        );

        closeBtn =
                new JButton(
                        "Close"
                );

        styleButton(
                closeBtn,
                RED,
                110,
                42
        );

        closeBtn.addActionListener(
                e -> dispose()
        );

        buttonPanel.add(
                approveBtn
        );

        buttonPanel.add(
                closeBtn
        );

        rightCard.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // =====================================================
        // ADD CARDS
        // =====================================================

        centerPanel.add(
                leftCard,
                BorderLayout.WEST
        );

        centerPanel.add(
                rightCard,
                BorderLayout.CENTER
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JLabel footerLabel =
                new JLabel(
                        "Sunrise Dental Clinic  |  Dentist Appointment Management"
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
    }

    // =========================================================
    // CREATE CARD
    // =========================================================

    private JPanel createCard() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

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
                                15,
                                15,
                                15
                        )
                )
        );

        return panel;
    }

    // =========================================================
    // BUTTON STYLE
    // =========================================================

    private void styleButton(
            JButton button,
            Color background,
            int width,
            int height
    ) {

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
                        height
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
    }

    // =========================================================
    // LOAD PENDING APPOINTMENTS
    // =========================================================

    private void loadPendingAppointments() {

        listModel.clear();

        List<AppointmentModel.Appointment> appointments =
                controller.getPendingAppointments();

        for (
                AppointmentModel.Appointment app :
                appointments
        ) {

            listModel.addElement(
                    app.getAppointmentNumber()
                    + " - "
                    + app.getPatientName()
                    + " - "
                    + app.getDate()
                    + " "
                    + app.getTime()
            );
        }

        if (listModel.isEmpty()) {

            listModel.addElement(
                    "No pending appointments"
            );
        }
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

            displayArea.setText(
                    "Select an appointment from the pending appointment list."
            );

            approveBtn.setEnabled(false);

            return;
        }

        String details =
                controller.getAppointmentDetails(
                        appointmentNumber
                );

        if (
                details != null
                &&
                !details.contains(
                        "No appointment found"
                )
        ) {

            displayArea.setText(
                    details
            );

            displayArea.setCaretPosition(0);

            currentAppointmentNumber =
                    appointmentNumber;

            AppointmentModel.Appointment app =
                    controller.getAppointmentByNumber(
                            appointmentNumber
                    );

            if (
                    app != null
                    &&
                    !app.getStatus()
                            .equalsIgnoreCase(
                                    "scheduled"
                            )
            ) {

                displayArea.append(
                        "\n\n----------------------------------------"
                );

                displayArea.append(
                        "\nSTATUS: "
                        + app.getStatus().toUpperCase()
                );

                displayArea.append(
                        "\nThis appointment is not pending approval."
                );

                approveBtn.setEnabled(
                        false
                );

            } else {

                approveBtn.setEnabled(
                        true
                );
            }

        } else {

            displayArea.setText(
                    "No appointment found with number:\n\n"
                    + appointmentNumber
            );

            currentAppointmentNumber =
                    null;

            approveBtn.setEnabled(
                    false
            );
        }
    }

    // =========================================================
    // APPROVE APPOINTMENT
    // =========================================================

    private void approveAppointment() {

        if (
                currentAppointmentNumber == null
                ||
                currentAppointmentNumber.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an appointment to approve.",
                    "Appointment Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(

                        this,

                        "Are you sure you want to approve this appointment?\n\n"
                        + "Appointment Number: "
                        + currentAppointmentNumber,

                        "Confirm Appointment Approval",

                        JOptionPane.YES_NO_OPTION,

                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                confirm ==
                JOptionPane.YES_OPTION
        ) {

            boolean success =
                    controller.updateAppointmentStatus(
                            currentAppointmentNumber,
                            "approved"
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,

                        "Appointment approved successfully.\n\n"
                        + "Appointment Number: "
                        + currentAppointmentNumber,

                        "Approval Successful",

                        JOptionPane.INFORMATION_MESSAGE
                );

                loadPendingAppointments();

                displayArea.setText(
                        "Appointment approved successfully.\n\n"
                        + "Appointment Number: "
                        + currentAppointmentNumber
                );

                searchField.setText("");

                currentAppointmentNumber =
                        null;

                approveBtn.setEnabled(
                        false
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,

                        "Failed to approve the appointment.\n"
                        + "Please try again.",

                        "Approval Failed",

                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
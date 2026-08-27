/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * and open the template in the editor.
 */
package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

import sunrisedentalclinic.src.controller.UserController;
import sunrisedentalclinic.src.model.UserModel.User;

public class MainMenuView extends JFrame {

    // =========================================================
    // USER INFORMATION
    // =========================================================

    private User currentUser;
    private UserController userController;

    // =========================================================
    // COMMON BUTTONS
    // =========================================================

    private JButton displayBtn;
    private JButton helpBtn;
    private JButton logoutBtn;

    // =========================================================
    // ADMIN BUTTONS
    // =========================================================

    private JButton registerAppointmentBtn;
    private JButton viewAllBtn;
    private JButton billBtn;
    private JButton changeAppointmentBtn;

    // =========================================================
    // RECEPTIONIST BUTTONS
    // =========================================================

    private JButton registerPatientBtn;
    private JButton scheduleAppointmentBtn;

    // =========================================================
    // DENTIST BUTTONS
    // =========================================================

    private JButton approveAppointmentBtn;
    private JButton delayAppointmentBtn;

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

    private final Color ORANGE =
            new Color(225, 125, 25);

    private final Color PURPLE =
            new Color(115, 75, 165);

    private final Color RED =
            new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public MainMenuView(User user) {

        this.currentUser = user;

        this.userController =
                new UserController();

        initComponents();
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initComponents() {

        // -----------------------------------------------------
        // WINDOW
        // -----------------------------------------------------

        setTitle(
                "Sunrise Dental Clinic - Main Menu"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setSize(
                760,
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
                        760,
                        155
                )
        );

        // -----------------------------------------------------
        // Header Content
        // -----------------------------------------------------

        JPanel headerContent =
                new JPanel();

        headerContent.setLayout(
                new BoxLayout(
                        headerContent,
                        BoxLayout.Y_AXIS
                )
        );

        headerContent.setOpaque(
                false
        );

        // Clinic title

        JLabel titleLabel =
                new JLabel(
                        "☀  Sunrise Dental Clinic"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        30
                )
        );

        titleLabel.setForeground(
                Color.WHITE
        );

        titleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // Welcome message

        JLabel welcomeLabel =
                new JLabel(
                        "Welcome, "
                        + currentUser.getFullName()
                );

        welcomeLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        17
                )
        );

        welcomeLabel.setForeground(
                new Color(
                        225,
                        242,
                        255
                )
        );

        welcomeLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        // Role badge

        JLabel roleBadge =
                new JLabel(
                        getRoleBadge(
                                currentUser.getRole()
                        )
                );

        roleBadge.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        roleBadge.setForeground(
                Color.WHITE
        );

        roleBadge.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        roleBadge.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        roleBadge.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(
                                        160,
                                        210,
                                        245
                                ),
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                6,
                                15,
                                6,
                                15
                        )
                )
        );

        headerContent.add(
                Box.createVerticalStrut(18)
        );

        headerContent.add(
                titleLabel
        );

        headerContent.add(
                Box.createVerticalStrut(6)
        );

        headerContent.add(
                welcomeLabel
        );

        headerContent.add(
                Box.createVerticalStrut(8)
        );

        headerContent.add(
                roleBadge
        );

        headerContent.add(
                Box.createVerticalStrut(10)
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
                        new BorderLayout()
                );

        centerPanel.setBackground(
                LIGHT_BLUE
        );

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        18,
                        30,
                        10,
                        30
                )
        );

        // =====================================================
        // DASHBOARD TITLE
        // =====================================================

        JPanel titlePanel =
                new JPanel(
                        new BorderLayout()
                );

        titlePanel.setOpaque(
                false
        );

        JLabel menuTitle =
                new JLabel(
                        "Main Menu"
                );

        menuTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        menuTitle.setForeground(
                DARK_BLUE
        );

        menuTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        JLabel menuSubtitle =
                new JLabel(
                        "Select an option to continue"
                );

        menuSubtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        menuSubtitle.setForeground(
                Color.GRAY
        );

        menuSubtitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        JPanel titleContent =
                new JPanel();

        titleContent.setLayout(
                new BoxLayout(
                        titleContent,
                        BoxLayout.Y_AXIS
                )
        );

        titleContent.setOpaque(
                false
        );

        menuTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        menuSubtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        titleContent.add(
                menuTitle
        );

        titleContent.add(
                Box.createVerticalStrut(3)
        );

        titleContent.add(
                menuSubtitle
        );

        titlePanel.add(
                titleContent,
                BorderLayout.CENTER
        );

        centerPanel.add(
                titlePanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // MENU CARD
        // =====================================================

        JPanel menuCard =
                new JPanel(
                        new GridBagLayout()
                );

        menuCard.setBackground(
                Color.WHITE
        );

        menuCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                15,
                                25,
                                15,
                                25
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.gridwidth = 2;

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1.0;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        8
                );

        // =====================================================
        // DISPLAY APPOINTMENT
        // =====================================================

        displayBtn =
                createMenuButton(
                        "🔍  Display Appointment Details",
                        PRIMARY_BLUE
                );

        menuCard.add(
                displayBtn,
                gbc
        );

        displayBtn.addActionListener(
                e -> openDisplayAppointment()
        );

        // =====================================================
        // ROLE-SPECIFIC MENU
        // =====================================================

        String role =
                currentUser.getRole()
                        .toLowerCase()
                        .trim();

        if (role.equals("admin")) {

            addAdminButtons(
                    menuCard,
                    gbc
            );

        } else if (role.equals("receptionist")) {

            addReceptionistButtons(
                    menuCard,
                    gbc
            );

        } else if (role.equals("dentist")) {

            addDentistButtons(
                    menuCard,
                    gbc
            );
        }

        // =====================================================
        // HELP BUTTON
        // =====================================================

        gbc.gridy = 100;

        gbc.insets =
                new Insets(
                        15,
                        8,
                        6,
                        8
                );

        helpBtn =
                createMenuButton(
                        "❓  Help & User Guide",
                        PRIMARY_BLUE
                );

        menuCard.add(
                helpBtn,
                gbc
        );

        helpBtn.addActionListener(
                e -> showHelp()
        );

        // =====================================================
        // LOGOUT BUTTON
        // =====================================================

        gbc.gridy = 101;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        5,
                        8
                );

        logoutBtn =
                createMenuButton(
                        "🚪  Logout",
                        RED
                );

        menuCard.add(
                logoutBtn,
                gbc
        );

        logoutBtn.addActionListener(
                e -> logout()
        );

        // =====================================================
        // ADD MENU CARD
        // =====================================================

        JScrollPane menuScroll =
                new JScrollPane(
                        menuCard
                );

        menuScroll.setBorder(
                BorderFactory.createEmptyBorder()
        );

        menuScroll.setBackground(
                LIGHT_BLUE
        );

        menuScroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        menuScroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        menuScroll.getVerticalScrollBar()
                .setUnitIncrement(16);

        centerPanel.add(
                menuScroll,
                BorderLayout.CENTER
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
        // ESC KEY
        // =====================================================

        getRootPane().registerKeyboardAction(
                e -> logout(),
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_ESCAPE,
                        0
                ),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );
    }

    // =========================================================
    // ADMIN BUTTONS
    // =========================================================

    private void addAdminButtons(
            JPanel menuPanel,
            GridBagConstraints gbc
    ) {

        // -----------------------------------------------------
        // Register Appointment
        // -----------------------------------------------------

        registerAppointmentBtn =
                createMenuButton(
                        "📝  Register New Appointment",
                        GREEN
                );

        gbc.gridy = 1;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        8
                );

        menuPanel.add(
                registerAppointmentBtn,
                gbc
        );

        registerAppointmentBtn.addActionListener(
                e -> openAppointmentView()
        );

        // -----------------------------------------------------
        // Change Appointment
        // -----------------------------------------------------

        changeAppointmentBtn =
                createMenuButton(
                        "🔄  Change Appointment Date / Time",
                        ORANGE
                );

        gbc.gridy = 2;

        menuPanel.add(
                changeAppointmentBtn,
                gbc
        );

        changeAppointmentBtn.addActionListener(
                e -> openChangeAppointmentView()
        );

        // -----------------------------------------------------
        // View All
        // -----------------------------------------------------

        viewAllBtn =
                createMenuButton(
                        "📋  View All Appointments",
                        PURPLE
                );

        gbc.gridy = 3;

        menuPanel.add(
                viewAllBtn,
                gbc
        );

        viewAllBtn.addActionListener(
                e -> viewAllAppointments()
        );

        // -----------------------------------------------------
        // Generate Bill
        // -----------------------------------------------------

        billBtn =
                createMenuButton(
                        "💰  Generate Bill",
                        ORANGE
                );

        gbc.gridy = 4;

        menuPanel.add(
                billBtn,
                gbc
        );

        billBtn.addActionListener(
                e -> openBillView()
        );
    }

    // =========================================================
    // RECEPTIONIST BUTTONS
    // =========================================================

    private void addReceptionistButtons(
            JPanel menuPanel,
            GridBagConstraints gbc
    ) {

        // -----------------------------------------------------
        // Register Patient
        // -----------------------------------------------------

        registerPatientBtn =
                createMenuButton(
                        "👤  Register New Patient",
                        GREEN
                );

        gbc.gridy = 1;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        8
                );

        menuPanel.add(
                registerPatientBtn,
                gbc
        );

        registerPatientBtn.addActionListener(
                e -> openRegisterPatientView()
        );

        // -----------------------------------------------------
        // Schedule Appointment
        // -----------------------------------------------------

        scheduleAppointmentBtn =
                createMenuButton(
                        "📅  Schedule Appointment - Existing Patient",
                        PRIMARY_BLUE
                );

        gbc.gridy = 2;

        menuPanel.add(
                scheduleAppointmentBtn,
                gbc
        );

        scheduleAppointmentBtn.addActionListener(
                e -> openScheduleAppointmentView()
        );
    }

    // =========================================================
    // DENTIST BUTTONS
    // =========================================================

    private void addDentistButtons(
            JPanel menuPanel,
            GridBagConstraints gbc
    ) {

        // -----------------------------------------------------
        // Approve Appointment
        // -----------------------------------------------------

        approveAppointmentBtn =
                createMenuButton(
                        "✅  Approve Appointment",
                        GREEN
                );

        gbc.gridy = 1;

        gbc.insets =
                new Insets(
                        6,
                        8,
                        6,
                        8
                );

        menuPanel.add(
                approveAppointmentBtn,
                gbc
        );

        approveAppointmentBtn.addActionListener(
                e -> openApproveAppointmentView()
        );

        // -----------------------------------------------------
        // Delay Appointment
        // -----------------------------------------------------

        delayAppointmentBtn =
                createMenuButton(
                        "⏰  Delay / Reschedule Appointment",
                        ORANGE
                );

        gbc.gridy = 2;

        menuPanel.add(
                delayAppointmentBtn,
                gbc
        );

        delayAppointmentBtn.addActionListener(
                e -> openDelayAppointmentView()
        );
    }

    // =========================================================
    // CREATE MENU BUTTON
    // =========================================================

    private JButton createMenuButton(
            String text,
            Color bgColor
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        button.setBackground(
                bgColor
        );

        button.setForeground(
                Color.WHITE
        );

        button.setPreferredSize(
                new Dimension(
                        430,
                        48
                )
        );

        button.setMinimumSize(
                new Dimension(
                        430,
                        48
                )
        );

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        48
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

        // -----------------------------------------------------
        // Hover Effect
        // -----------------------------------------------------

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                bgColor.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                bgColor
                        );
                    }
                }
        );

        return button;
    }

    // =========================================================
    // ROLE BADGE
    // =========================================================

    private String getRoleBadge(
            String role
    ) {

        switch (
                role.toLowerCase()
        ) {

            case "admin":

                return "🔑  ADMINISTRATOR  •  FULL ACCESS";

            case "receptionist":

                return "📞  RECEPTIONIST  •  PATIENT & SCHEDULING";

            case "dentist":

                return "🦷  DENTIST  •  APPOINTMENT MANAGEMENT";

            default:

                return "👤  SYSTEM USER";
        }
    }

    // =========================================================
    // NAVIGATION
    // =========================================================

    private void openAppointmentView() {

        new AppointmentView()
                .setVisible(true);
    }

    private void openDisplayAppointment() {

        new DisplayAppointmentView()
                .setVisible(true);
    }

    private void openBillView() {

        new BillView()
                .setVisible(true);
    }

    private void openChangeAppointmentView() {

        new ChangeAppointmentView()
                .setVisible(true);
    }

    private void openRegisterPatientView() {

        new RegisterPatientView()
                .setVisible(true);
    }

    private void openScheduleAppointmentView() {

        new ScheduleAppointmentView()
                .setVisible(true);
    }

    private void openApproveAppointmentView() {

        new ApproveAppointmentView()
                .setVisible(true);
    }

    private void openDelayAppointmentView() {

        new DelayAppointmentView()
                .setVisible(true);
    }

    // =========================================================
    // VIEW ALL APPOINTMENTS
    // =========================================================

    private void viewAllAppointments() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Sunrise Dental Clinic - All Appointments",
                        true
                );

        dialog.setSize(
                900,
                600
        );

        dialog.setLocationRelativeTo(
                this
        );

        dialog.setResizable(
                false
        );

        // =====================================================
        // DIALOG MAIN PANEL
        // =====================================================

        JPanel mainPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );

        mainPanel.setBackground(
                LIGHT_BLUE
        );

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        15,
                        15,
                        15
                )
        );

        // =====================================================
        // DIALOG HEADER
        // =====================================================

        JLabel title =
                new JLabel(
                        "📋  All Appointments"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        title.setForeground(
                DARK_BLUE
        );

        title.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        title.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        0,
                        10,
                        0
                )
        );

        mainPanel.add(
                title,
                BorderLayout.NORTH
        );

        // =====================================================
        // GET APPOINTMENTS
        // =====================================================

        sunrisedentalclinic.src.model.AppointmentModel model =
                new sunrisedentalclinic.src.model.AppointmentModel();

        java.util.List<
                sunrisedentalclinic.src.model.AppointmentModel.Appointment
                > appointments =
                model.getAllAppointments();

        // =====================================================
        // TABLE
        // =====================================================

        String[] columns = {
            "Appointment No.",
            "Patient",
            "Dentist",
            "Treatment",
            "Date",
            "Time",
            "Status"
        };

        DefaultTableModel tableModel =
                new DefaultTableModel(
                        columns,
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

        for (
                sunrisedentalclinic.src.model.AppointmentModel.Appointment app
                : appointments
        ) {

            tableModel.addRow(
                    new Object[]{
                        app.getAppointmentNumber(),
                        app.getPatientName(),
                        app.getDentistName(),
                        app.getTreatmentName(),
                        app.getDate(),
                        app.getTime(),
                        app.getStatus()
                    }
            );
        }

        JTable table =
                new JTable(
                        tableModel
                );

        table.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        table.setRowHeight(
                30
        );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.setGridColor(
                BORDER_BLUE
        );

        table.setBackground(
                Color.WHITE
        );

        table.setForeground(
                TEXT_COLOR
        );

        table.setShowGrid(
                true
        );

        // =====================================================
        // TABLE HEADER
        // =====================================================

        JTableHeader tableHeader =
                table.getTableHeader();

        tableHeader.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        tableHeader.setBackground(
                PRIMARY_BLUE
        );

        tableHeader.setForeground(
                Color.WHITE
        );

        tableHeader.setPreferredSize(
                new Dimension(
                        0,
                        35
                )
        );

        // =====================================================
        // COLUMN WIDTHS
        // =====================================================

        int[] widths = {
            130,
            140,
            130,
            130,
            100,
            80,
            100
        };

        for (
                int i = 0;
                i < widths.length
                && i < table.getColumnCount();
                i++
        ) {

            table.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(
                            widths[i]
                    );
        }

        JScrollPane scrollPane =
                new JScrollPane(
                        table
                );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        BORDER_BLUE,
                        1
                )
        );

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // BOTTOM PANEL
        // =====================================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                5
                        )
                );

        bottomPanel.setBackground(
                LIGHT_BLUE
        );

        JLabel countLabel =
                new JLabel(
                        "Total Appointments: "
                        + appointments.size()
                );

        countLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        countLabel.setForeground(
                DARK_BLUE
        );

        JButton closeBtn =
                createDialogButton(
                        "✖  Close",
                        RED
                );

        closeBtn.addActionListener(
                e -> dialog.dispose()
        );

        bottomPanel.add(
                countLabel
        );

        bottomPanel.add(
                closeBtn
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        // =====================================================
        // SHOW DIALOG
        // =====================================================

        dialog.add(
                mainPanel
        );

        dialog.setVisible(
                true
        );
    }

    // =========================================================
    // DIALOG BUTTON
    // =========================================================

    private JButton createDialogButton(
            String text,
            Color color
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

        button.setBackground(
                color
        );

        button.setForeground(
                Color.WHITE
        );

        button.setPreferredSize(
                new Dimension(
                        120,
                        38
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
    // HELP
    // =========================================================

    private void showHelp() {

        new HelpView()
                .setVisible(true);
    }

    // =========================================================
    // LOGOUT
    // =========================================================

    private void logout() {

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,

                        "Are you sure you want to logout?\n\n"
                        + "User: "
                        + currentUser.getFullName()
                        + "\n"
                        + "Role: "
                        + currentUser.getRole().toUpperCase(),

                        "Logout Confirmation",

                        JOptionPane.YES_NO_OPTION,

                        JOptionPane.QUESTION_MESSAGE
                );

        if (
                confirm ==
                JOptionPane.YES_OPTION
        ) {

            dispose();

            new LoginView()
                    .setVisible(true);
        }
    }
} 
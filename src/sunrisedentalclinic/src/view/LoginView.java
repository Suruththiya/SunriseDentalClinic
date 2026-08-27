package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

import sunrisedentalclinic.src.controller.UserController;
import sunrisedentalclinic.src.model.UserModel.User;

public class LoginView extends JFrame {

    // =========================================================
    // COMPONENTS
    // =========================================================

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton loginButton;
    private JButton exitButton;

    private UserController controller;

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

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public LoginView() {

        controller = new UserController();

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
                "Sunrise Dental Clinic - Login"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setSize(
                600,
                650
        );

        setLocationRelativeTo(null);

        setResizable(false);

        // -----------------------------------------------------
        // MAIN PANEL
        // -----------------------------------------------------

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
                        600,
                        145
                )
        );

        // -----------------------------------------------------
        // Header content
        // -----------------------------------------------------

        JPanel headerContent =
                new JPanel();

        headerContent.setLayout(
                new BoxLayout(
                        headerContent,
                        BoxLayout.Y_AXIS
                )
        );

        headerContent.setOpaque(false);

        // Clinic title

        ImageIcon logoIcon = new ImageIcon(
        getClass().getResource("/sunrisedentalclinic/src/resources/dental.png")
);

Image logoImage = logoIcon.getImage().getScaledInstance(
        55,
        55,
        Image.SCALE_SMOOTH
);

JLabel logoLabel = new JLabel(
        new ImageIcon(logoImage)
);

JLabel titleLabel =
        new JLabel("Sunrise Dental Clinic");

titleLabel.setFont(
        new Font(
                "Arial",
                Font.BOLD,
                30
        )
);

titleLabel.setForeground(Color.WHITE);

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

        // Subtitle

        JLabel subtitleLabel =
                new JLabel(
                        "Patient Management System"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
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

        // Header components

        headerContent.add(
                Box.createVerticalStrut(25)
        );

        headerContent.add(
                titleLabel
        );

        headerContent.add(
                Box.createVerticalStrut(8)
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
                        25,
                        45,
                        20,
                        45
                )
        );

        // =====================================================
        // LOGIN CARD
        // =====================================================

        JPanel loginCard =
                new JPanel(
                        new GridBagLayout()
                );

        loginCard.setBackground(
                Color.WHITE
        );

        loginCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                25,
                                35,
                                25,
                                35
                        )
                )
        );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        7,
                        8,
                        7,
                        8
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1.0;

        // =====================================================
        // LOGIN TITLE
        // =====================================================

        JLabel loginTitle =
                new JLabel(
                        "🔐  User Login"
                );

        loginTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        loginTitle.setForeground(
                DARK_BLUE
        );

        loginTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        5,
                        8
                );

        loginCard.add(
                loginTitle,
                gbc
        );

        // =====================================================
        // LOGIN INFORMATION
        // =====================================================

        JLabel loginInfo =
                new JLabel(
                        "Please enter your account credentials"
                );

        loginInfo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        loginInfo.setForeground(
                Color.GRAY
        );

        loginInfo.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridy = 1;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        20,
                        8
                );

        loginCard.add(
                loginInfo,
                gbc
        );

        // =====================================================
        // USERNAME LABEL
        // =====================================================

        JLabel usernameLabel =
                new JLabel(
                        "Username"
                );

        usernameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        usernameLabel.setForeground(
                TEXT_COLOR
        );

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;

        gbc.insets =
                new Insets(
                        5,
                        8,
                        5,
                        8
                );

        loginCard.add(
                usernameLabel,
                gbc
        );

        // =====================================================
        // USERNAME FIELD
        // =====================================================

        usernameField =
                new JTextField();

        usernameField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        usernameField.setForeground(
                TEXT_COLOR
        );

        usernameField.setBackground(
                new Color(
                        250,
                        252,
                        255
                )
        );

        usernameField.setPreferredSize(
                new Dimension(
                        390,
                        42
                )
        );

        usernameField.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                12,
                                5,
                                12
                        )
                )
        );

        usernameField.setToolTipText(
                "Enter your username"
        );

        gbc.gridy = 3;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        12,
                        8
                );

        loginCard.add(
                usernameField,
                gbc
        );

        // =====================================================
        // PASSWORD LABEL
        // =====================================================

        JLabel passwordLabel =
                new JLabel(
                        "Password"
                );

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        passwordLabel.setForeground(
                TEXT_COLOR
        );

        gbc.gridy = 4;

        gbc.insets =
                new Insets(
                        5,
                        8,
                        5,
                        8
                );

        loginCard.add(
                passwordLabel,
                gbc
        );

        // =====================================================
        // PASSWORD FIELD
        // =====================================================

        passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        passwordField.setForeground(
                TEXT_COLOR
        );

        passwordField.setBackground(
                new Color(
                        250,
                        252,
                        255
                )
        );

        passwordField.setPreferredSize(
                new Dimension(
                        390,
                        42
                )
        );

        passwordField.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                12,
                                5,
                                12
                        )
                )
        );

        passwordField.setToolTipText(
                "Enter your password"
        );

        gbc.gridy = 5;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        18,
                        8
                );

        loginCard.add(
                passwordField,
                gbc
        );

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                15,
                                0
                        )
                );

        buttonPanel.setOpaque(
                false
        );

        // Login button

        loginButton =
                createButton(
                        "✓  LOGIN",
                        GREEN
                );

        loginButton.addActionListener(
                e -> login()
        );

        // Exit button

        exitButton =
                createButton(
                        "✖  EXIT",
                        RED
                );

        exitButton.addActionListener(
                e -> exitApplication()
        );

        buttonPanel.add(
                loginButton
        );

        buttonPanel.add(
                exitButton
        );

        gbc.gridy = 6;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        18,
                        8
                );

        loginCard.add(
                buttonPanel,
                gbc
        );

        // =====================================================
        // DEFAULT USERS PANEL
        // =====================================================

        JPanel usersPanel =
                new JPanel(
                        new BorderLayout()
                );

        usersPanel.setBackground(
                new Color(
                        245,
                        250,
                        255
                )
        );

        usersPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                10,
                                15,
                                10,
                                15
                        )
                )
        );

        JLabel usersTitle =
                new JLabel(
                        "Available User Accounts"
                );

        usersTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        usersTitle.setForeground(
                DARK_BLUE
        );

        usersTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        0,
                        8,
                        0
                )
        );

        usersPanel.add(
                usersTitle,
                BorderLayout.NORTH
        );

        // -----------------------------------------------------
        // User information
        // -----------------------------------------------------

        JPanel usersContent =
                new JPanel(
                        new GridLayout(
                                3,
                                1,
                                3,
                                3
                        )
                );

        usersContent.setOpaque(
                false
        );

        JLabel adminLabel =
                createUserLabel(
                        "*  Administrator"
                );

        JLabel receptionistLabel =
                createUserLabel(
                        "*  Receptionist"
                );

        JLabel dentistLabel =
                createUserLabel(
                        "*  Dentist"
                );

        usersContent.add(
                adminLabel
        );

        usersContent.add(
                receptionistLabel
        );

        usersContent.add(
                dentistLabel
        );

        usersPanel.add(
                usersContent,
                BorderLayout.CENTER
        );

        gbc.gridy = 7;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        0,
                        8
                );

        loginCard.add(
                usersPanel,
                gbc
        );

        // =====================================================
        // ADD CARD TO CENTER
        // =====================================================

        centerPanel.add(
                loginCard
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
        // ENTER KEY = LOGIN
        // =====================================================

        getRootPane().setDefaultButton(
                loginButton
        );

        // =====================================================
        // ESC KEY = EXIT
        // =====================================================

        getRootPane().registerKeyboardAction(
                e -> exitApplication(),
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_ESCAPE,
                        0
                ),
                JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        // =====================================================
        // START WITH USERNAME FIELD
        // =====================================================

        SwingUtilities.invokeLater(
                () -> usernameField.requestFocusInWindow()
        );
    }

    // =========================================================
    // CREATE USER LABEL
    // =========================================================

    private JLabel createUserLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        label.setForeground(
                TEXT_COLOR
        );

        return label;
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
                        14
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
                        180,
                        45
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
    // LOGIN
    // =========================================================

    private void login() {

        String username =
                usernameField.getText().trim();

        String password =
                new String(
                        passwordField.getPassword()
                ).trim();

        // -----------------------------------------------------
        // VALIDATION
        // -----------------------------------------------------

        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and password.",
                    "Login Required",
                    JOptionPane.WARNING_MESSAGE
            );

            if (username.isEmpty()) {
                usernameField.requestFocus();
            } else {
                passwordField.requestFocus();
            }

            return;
        }

        // -----------------------------------------------------
        // AUTHENTICATION
        // -----------------------------------------------------

        User user =
                controller.authenticate(
                        username,
                        password
                );

        // -----------------------------------------------------
        // SUCCESS
        // -----------------------------------------------------

        if (user != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "✓ Login successful!\n\n"
                    + "Welcome, "
                    + user.getFullName()
                    + "!\n"
                    + "Role: "
                    + user.getRole().toUpperCase(),
                    "Login Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

            new MainMenuView(
                    user
            ).setVisible(true);

        }

        // -----------------------------------------------------
        // LOGIN FAILED
        // -----------------------------------------------------

        else {

            JOptionPane.showMessageDialog(
                    this,
                    "✖ Invalid username or password.\n\n"
                    + "Please check your credentials and try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            clearFields();
        }
    }

    // =========================================================
    // CLEAR FIELDS
    // =========================================================

    private void clearFields() {

        usernameField.setText("");

        passwordField.setText("");

        usernameField.requestFocusInWindow();
    }

    // =========================================================
    // EXIT APPLICATION
    // =========================================================

    private void exitApplication() {

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to exit\n"
                        + "Sunrise Dental Clinic?",
                        "Exit Application",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm ==
                JOptionPane.YES_OPTION) {

            System.exit(0);
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * and open the template in the editor.
 */
package sunrisedentalclinic.src.view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class HelpView extends JFrame {

    // =========================================================
    // SUNRISE DENTAL CLINIC THEME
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

    private final Color RED =
            new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public HelpView() {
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
                "Sunrise Dental Clinic - Help & User Guide"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(
                760,
                700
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
                        760,
                        105
                )
        );

        JLabel headerLabel =
                new JLabel(
                        "<html>"
                        + "<center>"
                        + "<span style='font-size:25px;'>"
                        + "📚 Help & User Guide"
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
        // CONTENT PANEL
        // =====================================================

        JPanel contentPanel =
                new JPanel(
                        new BorderLayout()
                );

        contentPanel.setBackground(
                LIGHT_BLUE
        );

        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        25,
                        10,
                        25
                )
        );

        // =====================================================
        // HELP AREA
        // =====================================================

        JTextArea helpArea =
                new JTextArea();

        helpArea.setEditable(
                false
        );

        helpArea.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        helpArea.setForeground(
                TEXT_COLOR
        );

        helpArea.setBackground(
                Color.WHITE
        );

        helpArea.setLineWrap(
                true
        );

        helpArea.setWrapStyleWord(
                true
        );

        helpArea.setMargin(
                new Insets(
                        20,
                        25,
                        20,
                        25
                )
        );

        // =====================================================
        // HELP CONTENT
        // =====================================================

        String helpText =

                "WELCOME TO SUNRISE DENTAL CLINIC\n"
                + "\n"
                + "This user guide explains how to use the "
                + "Sunrise Dental Clinic Management System.\n"
                + "\n"

                // LOGIN
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "🔐  LOGIN INSTRUCTIONS\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "1. Launch the application to open the Login screen.\n"
                + "2. Enter your username and password.\n"
                + "3. Click the Login button or press Enter.\n"
                + "4. After successful login, the Main Menu will appear.\n"
                + "\n"
                + "Default Users:\n"
                + "\n"
                + "• Admin\n"
                + "  Username: admin\n"
                + "\n"
                + "• Receptionist\n"
                + "\n"
                + "• Dentist\n"
                + "\n"

                // MAIN MENU
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "🏠  MAIN MENU\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "After logging in, the Main Menu provides the "
                + "following options:\n"
                + "\n"
                + "📝  Register Appointment\n"
                + "Schedule a new appointment for a patient.\n"
                + "\n"
                + "🔍  Display Appointment\n"
                + "Search and view appointment details using "
                + "the appointment number.\n"
                + "\n"
                + "💰  Generate Bill\n"
                + "Generate and print a patient bill or receipt.\n"
                + "\n"
                + "📋  View All Appointments\n"
                + "View all appointments stored in the system.\n"
                + "\n"
                + "❓  Help Section\n"
                + "Open this user guide.\n"
                + "\n"
                + "🚪  Logout\n"
                + "Safely log out and return to the Login screen.\n"
                + "\n"

                // REGISTER APPOINTMENT
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "📝  REGISTERING AN APPOINTMENT\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "1. Select 'Register Appointment' from the Main Menu.\n"
                + "\n"
                + "2. The system automatically generates an "
                + "appointment number.\n"
                + "\n"
                + "3. Select the required patient from the Patient list.\n"
                + "\n"
                + "4. You can search for a patient using the "
                + "Search Patient field.\n"
                + "\n"
                + "5. Select the dentist.\n"
                + "\n"
                + "6. Select the required treatment.\n"
                + "\n"
                + "7. Enter the appointment date using:\n"
                + "   YYYY-MM-DD\n"
                + "   Example: 2026-08-21\n"
                + "\n"
                + "8. Enter the appointment time using:\n"
                + "   HH:MM\n"
                + "   Example: 14:30\n"
                + "\n"
                + "9. Add additional information in the Notes field "
                + "if required.\n"
                + "\n"
                + "10. Click 'Register Appointment'.\n"
                + "\n"
                + "11. Confirm the appointment information.\n"
                + "\n"
                + "12. The system saves the appointment after "
                + "successful registration.\n"
                + "\n"

                // DISPLAY APPOINTMENT
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "🔍  DISPLAY APPOINTMENT\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "1. Select 'Display Appointment' from the Main Menu.\n"
                + "\n"
                + "2. Enter the appointment number.\n"
                + "\n"
                + "3. Click the Search button.\n"
                + "\n"
                + "4. The system displays the appointment information.\n"
                + "\n"
                + "The displayed information may include:\n"
                + "• Appointment Number\n"
                + "• Patient Name\n"
                + "• Dentist\n"
                + "• Treatment\n"
                + "• Appointment Date\n"
                + "• Appointment Time\n"
                + "• Status\n"
                + "\n"

                // BILL
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "💰  GENERATING A BILL\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "1. Select 'Generate Bill' from the Main Menu.\n"
                + "\n"
                + "2. Enter the appointment number.\n"
                + "\n"
                + "3. Click 'Generate Bill'.\n"
                + "\n"
                + "4. The system retrieves the appointment details "
                + "and calculates the bill.\n"
                + "\n"
                + "5. Review the generated bill carefully.\n"
                + "\n"
                + "6. Click 'Print Bill' to print the receipt.\n"
                + "\n"
                + "The bill may contain:\n"
                + "• Patient information\n"
                + "• Appointment information\n"
                + "• Dentist information\n"
                + "• Treatment cost\n"
                + "• Consultation fee\n"
                + "• Tax\n"
                + "• Total amount\n"
                + "\n"

                // VIEW ALL
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "📋  VIEW ALL APPOINTMENTS\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "1. Select 'View All Appointments' from the Main Menu.\n"
                + "\n"
                + "2. The system displays the available appointments.\n"
                + "\n"
                + "3. Use the scroll bar to view additional appointments.\n"
                + "\n"

                // TIPS
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "💡  IMPORTANT TIPS FOR STAFF\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "✓ Always verify patient details before registering "
                + "an appointment.\n"
                + "\n"
                + "✓ Make sure the appointment date and time are correct.\n"
                + "\n"
                + "✓ Confirm the selected dentist before saving.\n"
                + "\n"
                + "✓ Select the correct treatment for the patient.\n"
                + "\n"
                + "✓ Check appointment information before generating "
                + "a bill.\n"
                + "\n"
                + "✓ Keep patient information confidential.\n"
                + "\n"
                + "✓ Always logout after completing your work.\n"
                + "\n"

                // TROUBLESHOOTING
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "🛠  TROUBLESHOOTING\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "Login failed:\n"
                + "• Check your username and password.\n"
                + "• Make sure Caps Lock is not enabled.\n"
                + "\n"
                + "Patient list is empty:\n"
                + "• Check the database connection.\n"
                + "• Make sure patients have been registered.\n"
                + "\n"
                + "Appointment cannot be registered:\n"
                + "• Check patient, dentist and treatment selection.\n"
                + "• Check date and time format.\n"
                + "• Check the database connection.\n"
                + "\n"
                + "Bill cannot be generated:\n"
                + "• Check the appointment number.\n"
                + "• Make sure the appointment exists.\n"
                + "\n"

                // SUPPORT
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "🆘  TECHNICAL SUPPORT\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "\n"
                + "Email: support@sunrisedental.lk\n"
                + "Phone: +94 75 996 4970\n"
                + "Working Hours: Monday - Friday, 8:00 AM - 6:00 PM\n"
                + "\n"

                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
                + "Sunrise Dental Clinic\n"
                + "Clinic Management System\n"
                + "© 2026 Sunrise Dental Clinic - All Rights Reserved\n"
                + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━";

        helpArea.setText(
                helpText
        );

        // =====================================================
        // SCROLL PANE
        // =====================================================

        JScrollPane scrollPane =
                new JScrollPane(
                        helpArea
                );

        scrollPane.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                2,
                                2,
                                2,
                                2
                        )
                )
        );

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        contentPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =====================================================
        // BUTTON PANEL
        // =====================================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                8
                        )
                );

        buttonPanel.setBackground(
                LIGHT_BLUE
        );

        // =====================================================
        // CLOSE BUTTON
        // =====================================================

        JButton closeBtn =
                createButton(
                        "✖  CLOSE",
                        RED,
                        130
                );

        closeBtn.addActionListener(
                e -> this.dispose()
        );

        buttonPanel.add(
                closeBtn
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

        footerPanel.add(
                buttonPanel,
                BorderLayout.CENTER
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

        footerLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        2,
                        0,
                        8,
                        0
                )
        );

        footerPanel.add(
                footerLabel,
                BorderLayout.SOUTH
        );

        // =====================================================
        // ASSEMBLE
        // =====================================================

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                contentPanel,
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
        // CLOSE WITH ESCAPE
        // =====================================================

        getRootPane().registerKeyboardAction(
                e -> dispose(),
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_ESCAPE,
                        0
                ),
                JComponent.WHEN_IN_FOCUSED_WINDOW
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
}
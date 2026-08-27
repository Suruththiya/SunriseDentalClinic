package sunrisedentalclinic.src.view;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.TitledBorder;
import sunrisedentalclinic.src.controller.AppointmentController;

public class DisplayAppointmentView extends JFrame {

    private AppointmentController controller;

    private JTextField searchField;
    private JButton searchBtn;
    private JButton closeBtn;
    private JTextArea displayArea;

    // =========================================================
    // SAME THEME COLORS
    // =========================================================

    private final Color PRIMARY_BLUE = new Color(20, 105, 180);
    private final Color DARK_BLUE = new Color(15, 75, 130);
    private final Color LIGHT_BLUE = new Color(235, 247, 255);
    private final Color BORDER_BLUE = new Color(190, 215, 235);

    private final Color TEXT_COLOR = new Color(45, 55, 65);

    private final Color SEARCH_BLUE = new Color(40, 125, 195);
    private final Color CLOSE_RED = new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public DisplayAppointmentView() {

        controller = new AppointmentController(this);

        initComponents();
    }

    // =========================================================
    // INITIALIZE COMPONENTS
    // =========================================================

    private void initComponents() {

        // ---------------------------------------------------------
        // WINDOW SETTINGS
        // ---------------------------------------------------------

        setTitle(
                "Sunrise Dental Clinic - Display Appointment"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(
                700,
                600
        );

        setLocationRelativeTo(null);

        setResizable(false);

        // =========================================================
        // MAIN PANEL
        // =========================================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        mainPanel.setBackground(
                LIGHT_BLUE
        );

        // =========================================================
        // HEADER
        // =========================================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBackground(
                PRIMARY_BLUE
        );

        headerPanel.setPreferredSize(
                new Dimension(
                        700,
                        100
                )
        );

        JLabel headerLabel =
                new JLabel(
                        "<html>"
                        + "<center>"
                        + "<span style='font-size:25px;'>"
                        + "🔍 Display Appointment Details"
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

        // =========================================================
        // CENTER PANEL
        // =========================================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(0, 15));

        centerPanel.setBackground(
                LIGHT_BLUE
        );

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        30,
                        10,
                        30
                )
        );

        // =========================================================
        // SEARCH CARD
        // =========================================================

        JPanel searchPanel =
                new JPanel(new GridBagLayout());

        searchPanel.setBackground(
                Color.WHITE
        );

        searchPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                2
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
                        5,
                        8,
                        5,
                        8
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // =========================================================
        // SEARCH TITLE
        // =========================================================

        JLabel searchTitle =
                new JLabel(
                        "Search Appointment"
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

        gbc.gridx = 0;

        gbc.gridy = 0;

        gbc.gridwidth = 3;

        gbc.weightx = 1;

        gbc.insets =
                new Insets(
                        0,
                        8,
                        12,
                        8
                );

        searchPanel.add(
                searchTitle,
                gbc
        );

        // =========================================================
        // APPOINTMENT NUMBER LABEL
        // =========================================================

        JLabel searchLabel =
                new JLabel(
                        "Appointment Number:"
                );

        searchLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        searchLabel.setForeground(
                TEXT_COLOR
        );

        gbc.gridx = 0;

        gbc.gridy = 1;

        gbc.gridwidth = 1;

        gbc.weightx = 0;

        gbc.insets =
                new Insets(
                        5,
                        8,
                        5,
                        12
                );

        searchPanel.add(
                searchLabel,
                gbc
        );

        // =========================================================
        // SEARCH FIELD
        // =========================================================

        searchField =
                new JTextField("APT-20260821-");

        searchField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        searchField.setForeground(
                TEXT_COLOR
        );

        searchField.setBackground(
                Color.WHITE
        );

        searchField.setPreferredSize(
                new Dimension(
                        300,
                        42
                )
        );

        searchField.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                5,
                                12,
                                5,
                                12
                        )
                )
        );

        searchField.addActionListener(
                e -> searchAppointment()
        );

        gbc.gridx = 1;

        gbc.gridy = 1;

        gbc.weightx = 1;

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        searchPanel.add(
                searchField,
                gbc
        );

        // =========================================================
        // SEARCH BUTTON
        // =========================================================

        searchBtn =
                new JButton(
                        "🔍  SEARCH"
                );

        searchBtn.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        searchBtn.setForeground(
                Color.WHITE
        );

        searchBtn.setBackground(
                SEARCH_BLUE
        );

        searchBtn.setPreferredSize(
                new Dimension(
                        125,
                        42
                )
        );

        searchBtn.setFocusPainted(
                false
        );

        searchBtn.setBorderPainted(
                false
        );

        searchBtn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        searchBtn.addActionListener(
                e -> searchAppointment()
        );

        gbc.gridx = 2;

        gbc.gridy = 1;

        gbc.weightx = 0;

        gbc.fill =
                GridBagConstraints.NONE;

        searchPanel.add(
                searchBtn,
                gbc
        );

        // =========================================================
        // SEARCH BUTTON HOVER
        // =========================================================

        searchBtn.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e
                    ) {

                        searchBtn.setBackground(
                                SEARCH_BLUE.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e
                    ) {

                        searchBtn.setBackground(
                                SEARCH_BLUE
                        );
                    }
                }
        );

        // =========================================================
        // ADD SEARCH PANEL
        // =========================================================

        centerPanel.add(
                searchPanel,
                BorderLayout.NORTH
        );

        // =========================================================
        // APPOINTMENT DETAILS CARD
        // =========================================================

        JPanel detailsPanel =
                new JPanel(new BorderLayout());

        detailsPanel.setBackground(
                Color.WHITE
        );

        detailsPanel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                BORDER_BLUE,
                                2
                        ),

                        BorderFactory.createEmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        // =========================================================
        // DETAILS TITLE
        // =========================================================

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

        detailsTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        8,
                        10,
                        8
                )
        );

        detailsPanel.add(
                detailsTitle,
                BorderLayout.NORTH
        );

        // =========================================================
        // DISPLAY AREA
        // =========================================================

        displayArea =
                new JTextArea();

        displayArea.setEditable(
                false
        );

        displayArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        14
                )
        );

        displayArea.setForeground(
                TEXT_COLOR
        );

        displayArea.setBackground(
                Color.WHITE
        );

        displayArea.setLineWrap(
                false
        );

        displayArea.setWrapStyleWord(
                false
        );

        displayArea.setMargin(
                new Insets(
                        12,
                        12,
                        12,
                        12
                )
        );

        displayArea.setText(
                "Enter an appointment number above and click SEARCH."
        );

        // =========================================================
        // SCROLL PANE
        // =========================================================

        JScrollPane scrollPane =
                new JScrollPane(
                        displayArea
                );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                210,
                                220,
                                230
                        ),
                        1
                )
        );

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        detailsPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =========================================================
        // ADD DETAILS CARD
        // =========================================================

        centerPanel.add(
                detailsPanel,
                BorderLayout.CENTER
        );

        // =========================================================
        // BOTTOM BUTTON PANEL
        // =========================================================

        JPanel bottomPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                10,
                                10
                        )
                );

        bottomPanel.setBackground(
                LIGHT_BLUE
        );

        // =========================================================
        // CLOSE BUTTON
        // =========================================================

        closeBtn =
                new JButton(
                        "✖  CLOSE"
                );

        closeBtn.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        closeBtn.setForeground(
                Color.WHITE
        );

        closeBtn.setBackground(
                CLOSE_RED
        );

        closeBtn.setPreferredSize(
                new Dimension(
                        140,
                        42
                )
        );

        closeBtn.setFocusPainted(
                false
        );

        closeBtn.setBorderPainted(
                false
        );

        closeBtn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        closeBtn.addActionListener(
                e -> this.dispose()
        );

        bottomPanel.add(
                closeBtn
        );

        // =========================================================
        // CLOSE BUTTON HOVER
        // =========================================================

        closeBtn.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e
                    ) {

                        closeBtn.setBackground(
                                CLOSE_RED.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e
                    ) {

                        closeBtn.setBackground(
                                CLOSE_RED
                        );
                    }
                }
        );

        // =========================================================
        // ASSEMBLE MAIN PANEL
        // =========================================================

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        add(
                mainPanel
        );

        // =========================================================
        // ENTER KEY = SEARCH
        // =========================================================

        getRootPane().setDefaultButton(
                searchBtn
        );

        // =========================================================
        // FOCUS SEARCH FIELD
        // =========================================================

        SwingUtilities.invokeLater(
                () -> searchField.requestFocusInWindow()
        );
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
                    "Search Error",
                    JOptionPane.WARNING_MESSAGE
            );

            searchField.requestFocus();

            return;
        }

        try {

            String details =
                    controller.getAppointmentDetails(
                            appointmentNumber
                    );

            if (details == null ||
                    details.trim().isEmpty()) {

                displayArea.setText(
                        "No appointment details found "
                        + "for appointment number: "
                        + appointmentNumber
                );

            } else {

                displayArea.setText(
                        details
                );

                displayArea.setCaretPosition(
                        0
                );
            }

        } catch (Exception ex) {

            displayArea.setText(
                    "Unable to retrieve appointment details.\n\n"
                    + "Error: "
                    + ex.getMessage()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to retrieve appointment details.\n"
                    + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
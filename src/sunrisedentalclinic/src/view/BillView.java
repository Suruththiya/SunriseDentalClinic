/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * and open the template in the editor.
 */
package sunrisedentalclinic.src.view;

import javax.swing.*;
import java.awt.*;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import sunrisedentalclinic.src.controller.BillController;

public class BillView extends JFrame {

    private BillController controller;

    private JTextField searchField;
    private JButton searchBtn;
    private JButton printBtn;
    private JButton closeBtn;
    private JTextArea billArea;

    // =========================================================
    // SAME THEME COLORS
    // =========================================================

    private final Color PRIMARY_BLUE = new Color(20, 105, 180);
    private final Color DARK_BLUE = new Color(15, 75, 130);
    private final Color LIGHT_BLUE = new Color(235, 247, 255);
    private final Color BORDER_BLUE = new Color(190, 215, 235);

    private final Color TEXT_COLOR = new Color(45, 55, 65);

    private final Color BILL_GREEN = new Color(30, 160, 90);
    private final Color PRINT_BLUE = new Color(40, 125, 195);
    private final Color CLOSE_RED = new Color(220, 65, 65);

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public BillView() {

        controller = new BillController(this);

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
                "Sunrise Dental Clinic - Generate Bill"
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(
                700,
                650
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
                        + "💰 Generate Bill / Receipt"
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
        // SEARCH PANEL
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
                        "Find Appointment"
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
                new JTextField();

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
                e -> generateBill()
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
        // GENERATE BILL BUTTON
        // =========================================================

        searchBtn =
                new JButton(
                        "💰  GENERATE BILL"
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
                BILL_GREEN
        );

        searchBtn.setPreferredSize(
                new Dimension(
                        160,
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
                e -> generateBill()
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
        // GENERATE BUTTON HOVER
        // =========================================================

        searchBtn.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e
                    ) {

                        searchBtn.setBackground(
                                BILL_GREEN.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e
                    ) {

                        searchBtn.setBackground(
                                BILL_GREEN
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
        // BILL DISPLAY PANEL
        // =========================================================

        JPanel billPanel =
                new JPanel(new BorderLayout());

        billPanel.setBackground(
                Color.WHITE
        );

        billPanel.setBorder(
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
        // BILL TITLE
        // =========================================================

        JLabel billTitle =
                new JLabel(
                        "Bill / Receipt"
                );

        billTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        billTitle.setForeground(
                DARK_BLUE
        );

        billTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        8,
                        10,
                        8
                )
        );

        billPanel.add(
                billTitle,
                BorderLayout.NORTH
        );

        // =========================================================
        // BILL TEXT AREA
        // =========================================================

        billArea =
                new JTextArea();

        billArea.setEditable(
                false
        );

        billArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        13
                )
        );

        billArea.setForeground(
                TEXT_COLOR
        );

        billArea.setBackground(
                Color.WHITE
        );

        billArea.setLineWrap(
                false
        );

        billArea.setWrapStyleWord(
                false
        );

        billArea.setMargin(
                new Insets(
                        15,
                        15,
                        15,
                        15
                )
        );

        billArea.setText(
                "Enter an appointment number above "
                + "and click GENERATE BILL."
        );

        // =========================================================
        // SCROLL PANE
        // =========================================================

        JScrollPane scrollPane =
                new JScrollPane(
                        billArea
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

        billPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =========================================================
        // ADD BILL PANEL
        // =========================================================

        centerPanel.add(
                billPanel,
                BorderLayout.CENTER
        );

        // =========================================================
        // BOTTOM BUTTON PANEL
        // =========================================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                20,
                                10
                        )
                );

        buttonPanel.setBackground(
                LIGHT_BLUE
        );

        // =========================================================
        // PRINT BUTTON
        // =========================================================

        printBtn =
                new JButton(
                        "🖨  PRINT BILL"
                );

        printBtn.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        printBtn.setForeground(
                Color.WHITE
        );

        printBtn.setBackground(
                PRINT_BLUE
        );

        printBtn.setPreferredSize(
                new Dimension(
                        150,
                        42
                )
        );

        printBtn.setFocusPainted(
                false
        );

        printBtn.setBorderPainted(
                false
        );

        printBtn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        printBtn.addActionListener(
                e -> printBill()
        );

        // =========================================================
        // PRINT BUTTON HOVER
        // =========================================================

        printBtn.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            java.awt.event.MouseEvent e
                    ) {

                        printBtn.setBackground(
                                PRINT_BLUE.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            java.awt.event.MouseEvent e
                    ) {

                        printBtn.setBackground(
                                PRINT_BLUE
                        );
                    }
                }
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
                        150,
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
        // ADD BUTTONS
        // =========================================================

        buttonPanel.add(
                printBtn
        );

        buttonPanel.add(
                closeBtn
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
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(
                mainPanel
        );

        // =========================================================
        // ENTER KEY = GENERATE BILL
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
    // GENERATE BILL
    // =========================================================

    private void generateBill() {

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

            String bill =
                    controller.generateBill(
                            appointmentNumber
                    );

            if (bill != null &&
                    !bill.trim().isEmpty()) {

                billArea.setText(
                        bill
                );

                billArea.setCaretPosition(
                        0
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Bill generated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No appointment found or "
                        + "bill already generated.",
                        "Bill Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to generate bill.\n\n"
                    + "Error: "
                    + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================================================
    // PRINT BILL
    // =========================================================

    private void printBill() {

        String billText =
                billArea.getText();

        if (billText == null ||
                billText.trim().isEmpty() ||
                billText.startsWith(
                        "Enter an appointment"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please generate a bill first.",
                    "Print Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            PrinterJob job =
                    PrinterJob.getPrinterJob();

            job.setJobName(
                    "Sunrise Dental Clinic Bill"
            );

            java.awt.print.Printable printable =
                    new java.awt.print.Printable() {

                @Override
                public int print(
                        Graphics graphics,
                        java.awt.print.PageFormat pageFormat,
                        int pageIndex
                ) {

                    if (pageIndex > 0) {

                        return NO_SUCH_PAGE;
                    }

                    Graphics2D g2d =
                            (Graphics2D) graphics;

                    g2d.translate(
                            pageFormat.getImageableX(),
                            pageFormat.getImageableY()
                    );

                    // -------------------------------------------------
                    // PRINT FONT
                    // -------------------------------------------------

                    g2d.setFont(
                            new Font(
                                    "Monospaced",
                                    Font.PLAIN,
                                    10
                            )
                    );

                    String[] lines =
                            billText.split(
                                    "\\r?\\n"
                            );

                    int y = 20;

                    int lineHeight = 15;

                    for (String line : lines) {

                        g2d.drawString(
                                line,
                                10,
                                y
                        );

                        y += lineHeight;

                        // Prevent printing outside page
                        if (y >
                                pageFormat.getImageableHeight() - 20) {

                            break;
                        }
                    }

                    return PAGE_EXISTS;
                }
            };

            job.setPrintable(
                    printable
            );

            boolean printConfirmed =
                    job.printDialog();

            if (printConfirmed) {

                job.print();

                JOptionPane.showMessageDialog(
                        this,
                        "Bill printed successfully!",
                        "Print Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (PrinterException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error printing bill:\n"
                    + ex.getMessage(),
                    "Print Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
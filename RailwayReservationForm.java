import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class RailwayReservationForm extends JFrame {

    // Color Palette
    private static final Color DARK_BG      = new Color(15, 23, 42);
    private static final Color PANEL_BG     = new Color(22, 35, 60);
    private static final Color CARD_BG      = new Color(30, 47, 80);
    private static final Color ACCENT       = new Color(56, 189, 248);
    private static final Color ACCENT2      = new Color(99, 102, 241);
    private static final Color TEXT_PRIMARY = new Color(226, 232, 240);
    private static final Color TEXT_MUTED   = new Color(100, 116, 139);
    private static final Color SUCCESS      = new Color(34, 197, 94);
    private static final Color DANGER       = new Color(239, 68, 68);
    private static final Color BORDER_COLOR = new Color(51, 75, 115);

    // Form Fields
    private JTextField nameField, ageField, phoneField, emailField, addressField;
    private JComboBox<String> fromStationBox, toStationBox, trainBox, classBox, quotaBox;
    private JSpinner seatsSpinner;
    private JRadioButton maleBtn, femaleBtn, otherBtn;
    private JCheckBox concessionCheck, tatkalCheck;
    private JTextField journeyDateField;
    private JTable bookingTable;
    private DefaultTableModel tableModel;
    private JLabel totalFareLabel, pnrLabel;
    private JTextArea confirmationArea;

    // Booking counter
    private int bookingCount = 1000;

    public RailwayReservationForm() {
        setTitle("Indian Railway Reservation System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 780);
        setLocationRelativeTo(null);
        setBackground(DARK_BG);
        buildUI();
        setVisible(true);
    }

    private void buildUI() {
        // Main container
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(DARK_BG);

        // Header
        root.add(buildHeader(), BorderLayout.NORTH);

        // Body (form + table)
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                buildFormPanel(), buildBookingTablePanel());
        splitPane.setDividerLocation(480);
        splitPane.setDividerSize(4);
        splitPane.setBackground(DARK_BG);
        splitPane.setBorder(null);
        root.add(splitPane, BorderLayout.CENTER);

        setContentPane(root);
    }

    // ── HEADER ──────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL_BG);
        header.setBorder(new MatteBorder(0, 0, 2, 0, ACCENT));
        header.setPreferredSize(new Dimension(0, 70));

        JLabel logo = new JLabel("  🚂  INDIAN RAILWAY RESERVATION SYSTEM");
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        logo.setForeground(TEXT_PRIMARY);

        JLabel sub = new JLabel("Book | Manage | Travel   ");
        sub.setFont(new Font("SansSerif", Font.ITALIC, 13));
        sub.setForeground(ACCENT);

        header.add(logo, BorderLayout.WEST);
        header.add(sub, BorderLayout.EAST);
        return header;
    }

    // ── FORM PANEL ──────────────────────────────────────────────────────────
    private JScrollPane buildFormPanel() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(DARK_BG);
        form.setBorder(new EmptyBorder(18, 20, 10, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 8, 6, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        // ── Section 1: Passenger Details ──
        g.gridx = 0; g.gridy = 0; g.gridwidth = 6;
        form.add(sectionTitle("👤  Passenger Details"), g);
        g.gridwidth = 1;

        // Name
        g.gridy = 1; g.gridx = 0; g.weightx = 0;
        form.add(label("Passenger Name *"), g);
        g.gridx = 1; g.weightx = 1;
        nameField = styledField("Full Name");
        form.add(nameField, g);

        // Age
        g.gridx = 2; g.weightx = 0;
        form.add(label("Age *"), g);
        g.gridx = 3; g.weightx = 0.5;
        ageField = styledField("e.g. 28");
        form.add(ageField, g);

        // Gender
        g.gridx = 4; g.weightx = 0;
        form.add(label("Gender *"), g);
        g.gridx = 5;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        genderPanel.setBackground(DARK_BG);
        maleBtn = styledRadio("Male");
        femaleBtn = styledRadio("Female");
        otherBtn = styledRadio("Other");
        ButtonGroup bg = new ButtonGroup();
        bg.add(maleBtn); bg.add(femaleBtn); bg.add(otherBtn);
        maleBtn.setSelected(true);
        genderPanel.add(maleBtn); genderPanel.add(femaleBtn); genderPanel.add(otherBtn);
        form.add(genderPanel, g);

        // Phone
        g.gridy = 2; g.gridx = 0; g.weightx = 0;
        form.add(label("Phone *"), g);
        g.gridx = 1; g.weightx = 1;
        phoneField = styledField("10-digit mobile");
        form.add(phoneField, g);

        // Email
        g.gridx = 2; g.weightx = 0;
        form.add(label("Email"), g);
        g.gridx = 3; g.weightx = 1;
        emailField = styledField("example@email.com");
        form.add(emailField, g);

        // Address
        g.gridx = 4; g.weightx = 0;
        form.add(label("Address"), g);
        g.gridx = 5; g.weightx = 1;
        addressField = styledField("City, State");
        form.add(addressField, g);

        // ── Section 2: Journey Details ──
        g.gridy = 3; g.gridx = 0; g.gridwidth = 6; g.weightx = 0;
        form.add(sectionTitle("🚉  Journey Details"), g);
        g.gridwidth = 1;

        // From
        g.gridy = 4; g.gridx = 0;
        form.add(label("From Station *"), g);
        g.gridx = 1; g.weightx = 1;
        fromStationBox = styledCombo(new String[]{
            "New Delhi (NDLS)", "Mumbai Central (BCT)", "Howrah (HWH)",
            "Chennai Central (MAS)", "Bengaluru City (SBC)", "Ahmedabad (ADI)",
            "Hyderabad (HYB)", "Pune (PUNE)", "Jaipur (JP)", "Lucknow (LKO)",
            "Bhubaneswar (BBS)", "Patna (ptn)", "Kolkata (KOl)"
        });
        form.add(fromStationBox, g);

        // To
        g.gridx = 2; g.weightx = 0;
        form.add(label("To Station *"), g);
        g.gridx = 3; g.weightx = 1;
        toStationBox = styledCombo(new String[]{
            "Bhubaneswar (BBS)", "Mumbai Central (BCT)", "New Delhi (NDLS)",
            "Howrah (HWH)", "Chennai Central (MAS)", "Bengaluru City (bsr)",
            "Ahmedabad (ADI)", "Hyderabad (HYB)", "Pune (PUNE)", "Jaipur (JP)",
            "Lucknow (LKO)", "Patna (Ptn)", "Kolkata (Kol)"
        });
        form.add(toStationBox, g);

        // Date
        g.gridx = 4; g.weightx = 0;
        form.add(label("Journey Date *"), g);
        g.gridx = 5; g.weightx = 0.5;
        journeyDateField = styledField("DD/MM/YYYY");
        form.add(journeyDateField, g);

        // Train
        g.gridy = 5; g.gridx = 0; g.weightx = 0;
        form.add(label("Train *"), g);
        g.gridx = 1; g.weightx = 1;
        trainBox = styledCombo(new String[]{
            "12301 - Rajdhani Express", "12302 - Shatabdi Express",
            "12303 - Duronto Express", "22222 - Vande Bharat Express",
            "12901 - Gujarat Mail", "12840 - Howrah Mail",
            "12621 - Tamil Nadu Exp.", "12627 - Karnataka Express"
        });
        form.add(trainBox, g);

        // Class
        g.gridx = 2; g.weightx = 0;
        form.add(label("Class *"), g);
        g.gridx = 3; g.weightx = 0.5;
        classBox = styledCombo(new String[]{
            "1A - First AC", "2A - Second AC", "3A - Third AC",
            "SL - Sleeper", "CC - Chair Car", "2S - Second Sitting", "GN - General"
        });
        form.add(classBox, g);

        // Quota
        g.gridx = 4; g.weightx = 0;
        form.add(label("Quota"), g);
        g.gridx = 5; g.weightx = 0.5;
        quotaBox = styledCombo(new String[]{
            "GN - General", "TQ - Tatkal", "LD - Ladies", "HO - Handicapped",
            "DF - Defence", "SS - Senior Citizen"
        });
        form.add(quotaBox, g);

        // Seats & Concession
        g.gridy = 6; g.gridx = 0; g.weightx = 0;
        form.add(label("No. of Seats *"), g);
        g.gridx = 1;
        SpinnerNumberModel spinModel = new SpinnerNumberModel(1, 1, 6, 1);
        seatsSpinner = new JSpinner(spinModel);
        styleSpinner(seatsSpinner);
        form.add(seatsSpinner, g);

        g.gridx = 2;
        form.add(label("Concessions"), g);
        g.gridx = 3; g.gridwidth = 3;
        JPanel concPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        concPanel.setBackground(DARK_BG);
        concessionCheck = styledCheck("Senior Citizen (40% off)");
        tatkalCheck = styledCheck("Tatkal Booking");
        concPanel.add(concessionCheck);
        concPanel.add(tatkalCheck);
        form.add(concPanel, g);
        g.gridwidth = 1;

        // ── Buttons ──
        g.gridy = 7; g.gridx = 0; g.gridwidth = 6;
        g.insets = new Insets(14, 8, 6, 8);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        btnPanel.setBackground(DARK_BG);

        JButton bookBtn   = actionButton("  ✔  Book Ticket",  ACCENT, DARK_BG);
        JButton clearBtn  = actionButton("  ✖  Clear Form",   DANGER, Color.WHITE);
        JButton cancelBtn = actionButton("  ⛔  Cancel Booking", new Color(100,116,139), Color.WHITE);

        bookBtn.addActionListener(e -> bookTicket());
        clearBtn.addActionListener(e -> clearForm());
        cancelBtn.addActionListener(e -> cancelSelected());

        btnPanel.add(bookBtn);
        btnPanel.add(clearBtn);
        btnPanel.add(cancelBtn);
        form.add(btnPanel, g);

        // ── Fare & PNR strip ──
        g.gridy = 8; g.gridwidth = 6;
        g.insets = new Insets(4, 8, 4, 8);
        JPanel farePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 4));
        farePanel.setBackground(PANEL_BG);
        farePanel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(4, 12, 4, 12)
        ));
        pnrLabel = infoLabel("PNR: ---");
        totalFareLabel = infoLabel("Total Fare: ₹ 0.00");
        farePanel.add(pnrLabel);
        farePanel.add(new JSeparator(SwingConstants.VERTICAL) {{ setPreferredSize(new Dimension(1, 20)); setForeground(BORDER_COLOR); }});
        farePanel.add(totalFareLabel);
        form.add(farePanel, g);

        JScrollPane scroll = new JScrollPane(form);
        scroll.setBackground(DARK_BG);
        scroll.getViewport().setBackground(DARK_BG);
        scroll.setBorder(null);
        return scroll;
    }

    // ── BOOKING TABLE ────────────────────────────────────────────────────────
    private JPanel buildBookingTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(DARK_BG);
        panel.setBorder(new EmptyBorder(8, 20, 14, 20));

        JLabel title = new JLabel("📋  Booking History");
        title.setFont(new Font("SansSerif", Font.BOLD, 15));
        title.setForeground(ACCENT);
        title.setBorder(new EmptyBorder(0, 0, 8, 0));
        panel.add(title, BorderLayout.NORTH);

        String[] cols = {"PNR", "Passenger", "Age", "Gender", "From", "To",
                         "Train", "Class", "Date", "Seats", "Fare (₹)", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        bookingTable = new JTable(tableModel);
        styleTable(bookingTable);

        JScrollPane tableScroll = new JScrollPane(bookingTable);
        tableScroll.setBackground(CARD_BG);
        tableScroll.getViewport().setBackground(CARD_BG);
        tableScroll.setBorder(new LineBorder(BORDER_COLOR, 1, true));
        panel.add(tableScroll, BorderLayout.CENTER);
        return panel;
    }

    // ── BOOKING LOGIC ────────────────────────────────────────────────────────
    private void bookTicket() {
        if (!validateForm()) return;

        String pnr = "PNR" + (++bookingCount);
        String gender = maleBtn.isSelected() ? "Male" : femaleBtn.isSelected() ? "Female" : "Other";
        int seats = (int) seatsSpinner.getValue();
        double baseFare = calculateFare();
        double fare = concessionCheck.isSelected() ? baseFare * 0.6 : baseFare;
        if (tatkalCheck.isSelected()) fare += 200 * seats;

        tableModel.addRow(new Object[]{
            pnr,
            nameField.getText().trim(),
            ageField.getText().trim(),
            gender,
            fromStationBox.getSelectedItem(),
            toStationBox.getSelectedItem(),
            ((String) trainBox.getSelectedItem()).split(" - ")[0],
            classBox.getSelectedItem(),
            journeyDateField.getText().trim(),
            seats,
            String.format("%.2f", fare),
            "CONFIRMED"
        });

        pnrLabel.setText("PNR: " + pnr);
        totalFareLabel.setText(String.format("Total Fare: ₹ %.2f", fare));

        JOptionPane.showMessageDialog(this,
            "✅  Booking Confirmed!\n\n" +
            "PNR Number : " + pnr + "\n" +
            "Passenger  : " + nameField.getText().trim() + "\n" +
            "From       : " + fromStationBox.getSelectedItem() + "\n" +
            "To         : " + toStationBox.getSelectedItem() + "\n" +
            "Date       : " + journeyDateField.getText().trim() + "\n" +
            "Seats      : " + seats + "\n" +
            String.format("Total Fare : ₹ %.2f", fare),
            "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
    }

    private double calculateFare() {
        String cls = ((String) classBox.getSelectedItem()).split(" - ")[0];
        int seats = (int) seatsSpinner.getValue();
        double base;
        switch (cls) {
            case "1A":  base = 2800; break;
            case "2A":  base = 1600; break;
            case "3A":  base = 1100; break;
            case "SL":  base = 450;  break;
            case "CC":  base = 700;  break;
            case "2S":  base = 200;  break;
            default:    base = 100;  break;
        }
        return base * seats;
    }

    private void cancelSelected() {
        int row = bookingTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Please select a booking to cancel.", "No Selection", JOptionPane.WARNING_MESSAGE); return; }
        String status = (String) tableModel.getValueAt(row, 11);
        if ("CANCELLED".equals(status)) { JOptionPane.showMessageDialog(this, "Already cancelled.", "Info", JOptionPane.INFORMATION_MESSAGE); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Cancel booking " + tableModel.getValueAt(row, 0) + "?", "Confirm Cancel", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) tableModel.setValueAt("CANCELLED", row, 11);
    }

    private boolean validateForm() {
        if (nameField.getText().trim().isEmpty()) { showError("Passenger Name is required."); return false; }
        if (ageField.getText().trim().isEmpty() || !ageField.getText().trim().matches("\\d{1,3}")) { showError("Enter a valid Age."); return false; }
        int age = Integer.parseInt(ageField.getText().trim());
        if (age < 1 || age > 120) { showError("Age must be between 1 and 120."); return false; }
        if (phoneField.getText().trim().isEmpty() || !phoneField.getText().trim().matches("\\d{10}")) { showError("Enter a valid 10-digit Phone Number."); return false; }
        if (journeyDateField.getText().trim().isEmpty() || !journeyDateField.getText().trim().matches("\\d{2}/\\d{2}/\\d{4}")) { showError("Enter Journey Date in DD/MM/YYYY format."); return false; }
        if (fromStationBox.getSelectedItem().equals(toStationBox.getSelectedItem())) { showError("From and To stations cannot be the same."); return false; }
        return true;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, "⚠  " + msg, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }

    private void clearForm() {
        nameField.setText(""); ageField.setText(""); phoneField.setText("");
        emailField.setText(""); addressField.setText(""); journeyDateField.setText("");
        maleBtn.setSelected(true);
        fromStationBox.setSelectedIndex(0); toStationBox.setSelectedIndex(0);
        trainBox.setSelectedIndex(0); classBox.setSelectedIndex(0); quotaBox.setSelectedIndex(0);
        seatsSpinner.setValue(1);
        concessionCheck.setSelected(false); tatkalCheck.setSelected(false);
        pnrLabel.setText("PNR: ---"); totalFareLabel.setText("Total Fare: ₹ 0.00");
    }

    // ── STYLING HELPERS ──────────────────────────────────────────────────────
    private JPanel sectionTitle(String text) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(DARK_BG);
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(ACCENT);
        lbl.setBorder(new EmptyBorder(8, 0, 4, 0));
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_COLOR);
        p.add(lbl, BorderLayout.NORTH);
        p.add(sep, BorderLayout.SOUTH);
        return p;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(TEXT_PRIMARY);
        return l;
    }

    private JLabel infoLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        l.setForeground(SUCCESS);
        return l;
    }

    private JTextField styledField(String placeholder) {
        JTextField f = new JTextField(12) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setColor(TEXT_MUTED);
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    g2.drawString(placeholder, 8, getHeight() / 2 + 5);
                }
            }
        };
        f.setBackground(CARD_BG);
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(ACCENT);
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(4, 8, 4, 8)));
        return f;
    }

    private JComboBox<String> styledCombo(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(CARD_BG);
        cb.setForeground(TEXT_PRIMARY);
        cb.setFont(new Font("SansSerif", Font.PLAIN, 12));
        cb.setBorder(new LineBorder(BORDER_COLOR, 1, true));
        ((JComponent) cb.getRenderer()).setBackground(CARD_BG);
        return cb;
    }

    private JRadioButton styledRadio(String text) {
        JRadioButton r = new JRadioButton(text);
        r.setBackground(DARK_BG);
        r.setForeground(TEXT_PRIMARY);
        r.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return r;
    }

    private JCheckBox styledCheck(String text) {
        JCheckBox c = new JCheckBox(text);
        c.setBackground(DARK_BG);
        c.setForeground(TEXT_PRIMARY);
        c.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return c;
    }

    private void styleSpinner(JSpinner s) {
        s.setBackground(CARD_BG);
        s.setForeground(TEXT_PRIMARY);
        s.getEditor().getComponent(0).setBackground(CARD_BG);
        ((JComponent) s.getEditor().getComponent(0)).setForeground(TEXT_PRIMARY);
        s.setBorder(new LineBorder(BORDER_COLOR, 1, true));
    }

    private JButton actionButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setPreferredSize(new Dimension(160, 38));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(bg.brighter()); }
            public void mouseExited(MouseEvent e)  { b.setBackground(bg); }
        });
        return b;
    }

    private void styleTable(JTable t) {
        t.setBackground(CARD_BG);
        t.setForeground(TEXT_PRIMARY);
        t.setFont(new Font("SansSerif", Font.PLAIN, 12));
        t.setRowHeight(26);
        t.setGridColor(BORDER_COLOR);
        t.setSelectionBackground(ACCENT2);
        t.setSelectionForeground(Color.WHITE);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);
        t.setFillsViewportHeight(true);

        JTableHeader header = t.getTableHeader();
        header.setBackground(PANEL_BG);
        header.setForeground(ACCENT);
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setBorder(new MatteBorder(0, 0, 1, 0, ACCENT));

        // Color cancelled rows
        t.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = (String) tableModel.getValueAt(row, 11);
                if ("CANCELLED".equals(status)) {
                    setForeground(DANGER);
                    setBackground(isSelected ? ACCENT2 : new Color(50, 25, 25));
                } else {
                    setForeground(TEXT_PRIMARY);
                    setBackground(isSelected ? ACCENT2 : (row % 2 == 0 ? CARD_BG : new Color(35, 55, 90)));
                }
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return this;
            }
        });
    }

    // ── MAIN ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        // Force dark title bar on supported systems
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new RailwayReservationForm();
        });
    }
}
    


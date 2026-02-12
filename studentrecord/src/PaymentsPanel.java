import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.List;

public class PaymentsPanel extends JPanel {
    private StudentManager manager;
    private JTable paymentsTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> statusFilter;
    private JLabel totalRevenueLabel, paidLabel, pendingLabel, overdueLabel;

    // Modern Colors
    private final Color CARD_BG = Color.WHITE;
    private final Color PRIMARY = new Color(99, 102, 241);
    private final Color SUCCESS = new Color(34, 197, 94);
    private final Color WARNING = new Color(251, 146, 60);
    private final Color DANGER = new Color(239, 68, 68);
    private final Color TEXT_DARK = new Color(15, 23, 42);
    private final Color TEXT_LIGHT = new Color(100, 116, 139);
    private final Color CONTENT_BG = new Color(248, 250, 252);
    private final Color BORDER = new Color(226, 232, 240);

    public PaymentsPanel(StudentManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout(0, 20));
        setBackground(CONTENT_BG);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        initializeUI();
        loadPaymentData();
    }

    private void initializeUI() {
        // Header
        add(createHeader(), BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(CONTENT_BG);

        // Stats
        mainPanel.add(createStatsPanel(), BorderLayout.NORTH);

        // Table
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(CONTENT_BG);

        JLabel title = new JLabel(" Payment Management");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(TEXT_DARK);

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        filterPanel.setBackground(CONTENT_BG);

        searchField = createSearchField();
        searchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                filterPayments();
            }
        });

        String[] statuses = {"All Status", "Paid", "Pending", "Overdue"};
        statusFilter = new JComboBox<>(statuses);
        statusFilter.setFont(new Font("Arial", Font.PLAIN, 13));
        statusFilter.setPreferredSize(new Dimension(130, 35));
        statusFilter.addActionListener(e -> filterPayments());

        filterPanel.add(new JLabel("Status:"));
        filterPanel.add(statusFilter);
        filterPanel.add(searchField);

        header.add(title, BorderLayout.WEST);
        header.add(filterPanel, BorderLayout.EAST);

        return header;
    }

    private JTextField createSearchField() {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(new Color(241, 245, 249));
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));

                super.paintComponent(g);

                if (getText().isEmpty()) {
                    g2d.setColor(TEXT_LIGHT);
                    g2d.setFont(getFont());
                    g2d.drawString(" Search...", 15, 22);
                }
            }
        };

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(200, 35));
        field.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        field.setOpaque(false);
        field.setForeground(TEXT_DARK);

        return field;
    }

    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        statsPanel.setBackground(CONTENT_BG);
        statsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        totalRevenueLabel = new JLabel("$0");
        paidLabel = new JLabel("0");
        pendingLabel = new JLabel("0");
        overdueLabel = new JLabel("0");

        statsPanel.add(createStatCard(" Total Revenue", totalRevenueLabel, PRIMARY));
        statsPanel.add(createStatCard(" Paid", paidLabel, SUCCESS));
        statsPanel.add(createStatCard(" Pending", pendingLabel, WARNING));
        statsPanel.add(createStatCard(" Overdue", overdueLabel, DANGER));

        return statsPanel;
    }

    private JPanel createStatCard(String title, JLabel valueLabel, Color accentColor) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(CARD_BG);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));

                g2d.setColor(accentColor);
                g2d.fill(new RoundRectangle2D.Float(0, 0, 4, getHeight(), 4, 4));
            }
        };

        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        titleLabel.setForeground(TEXT_LIGHT);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(TEXT_DARK);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(valueLabel);

        return card;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(CARD_BG);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
            }
        };
        tablePanel.setOpaque(false);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        String[] columns = {"Payment ID", "Student", "Date", "Description", "Amount", "Status", "Method"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        paymentsTable = new JTable(tableModel);
        paymentsTable.setFont(new Font("Arial", Font.PLAIN, 13));
        paymentsTable.setRowHeight(45);
        paymentsTable.setShowGrid(false);
        paymentsTable.setIntercellSpacing(new Dimension(0, 0));
        paymentsTable.setBackground(CARD_BG);

        // Custom renderer
        paymentsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (isSelected) {
                    c.setBackground(new Color(219, 234, 254));
                } else {
                    c.setBackground(row % 2 == 0 ? CARD_BG : new Color(249, 250, 251));
                }

                // Color status column
                if (column == 5) {
                    String status = value.toString();
                    if (status.equals("Paid")) {
                        setForeground(SUCCESS);
                    } else if (status.equals("Pending")) {
                        setForeground(WARNING);
                    } else if (status.equals("Overdue")) {
                        setForeground(DANGER);
                    }
                } else {
                    setForeground(TEXT_DARK);
                }

                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

                return c;
            }
        });

        // Header
        JTableHeader header = paymentsTable.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(TEXT_DARK);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));

        JScrollPane scrollPane = new JScrollPane(paymentsTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(CARD_BG);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private void loadPaymentData() {
        tableModel.setRowCount(0);

        List<Student> students = manager.getAllStudents();
        double totalRevenue = 0;
        int paidCount = 0, pendingCount = 0, overdueCount = 0;

        for (Student student : students) {
            for (PaymentRecord payment : student.getPaymentHistory()) {
                Object[] row = {
                        payment.getPaymentId(),
                        student.getFullName(),
                        payment.getDate(),
                        payment.getDescription(),
                        String.format("$%.2f", payment.getAmount()),
                        payment.getStatus(),
                        payment.getPaymentMethod()
                };
                tableModel.addRow(row);

                totalRevenue += payment.getAmount();
                if (payment.getStatus().equals("Paid")) paidCount++;
                else if (payment.getStatus().equals("Pending")) pendingCount++;
                else if (payment.getStatus().equals("Overdue")) overdueCount++;
            }
        }

        totalRevenueLabel.setText(String.format("$%.0f", totalRevenue));
        paidLabel.setText(String.valueOf(paidCount));
        pendingLabel.setText(String.valueOf(pendingCount));
        overdueLabel.setText(String.valueOf(overdueCount));
    }

    private void filterPayments() {
        String searchQuery = searchField.getText().toLowerCase().trim();
        String statusQuery = (String) statusFilter.getSelectedItem();

        tableModel.setRowCount(0);

        List<Student> students = manager.getAllStudents();

        for (Student student : students) {
            for (PaymentRecord payment : student.getPaymentHistory()) {
                // Filter by status
                if (!statusQuery.equals("All Status") && !payment.getStatus().equals(statusQuery)) {
                    continue;
                }

                // Filter by search
                if (!searchQuery.isEmpty()) {
                    String searchText = (payment.getPaymentId() + student.getFullName() +
                            payment.getDescription()).toLowerCase();
                    if (!searchText.contains(searchQuery)) {
                        continue;
                    }
                }

                Object[] row = {
                        payment.getPaymentId(),
                        student.getFullName(),
                        payment.getDate(),
                        payment.getDescription(),
                        String.format("$%.2f", payment.getAmount()),
                        payment.getStatus(),
                        payment.getPaymentMethod()
                };
                tableModel.addRow(row);
            }
        }
    }
}

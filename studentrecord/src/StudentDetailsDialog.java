import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.List;

public class StudentDetailsDialog extends JDialog {
    private Student student;
    
    // Modern Colors
    private final Color CARD_BG = Color.WHITE;
    private final Color PRIMARY = new Color(99, 102, 241);
    private final Color SUCCESS = new Color(34, 197, 94);
    private final Color WARNING = new Color(251, 146, 60);
    private final Color DANGER = new Color(239, 68, 68);
    private final Color TEXT_DARK = new Color(15, 23, 42);
    private final Color TEXT_LIGHT = new Color(100, 116, 139);
    private final Color BG = new Color(248, 250, 252);

    public StudentDetailsDialog(Frame parent, Student student) {
        super(parent, "Student Details", true);
        this.student = student;
        initializeUI();
    }

    private void initializeUI() {
        setSize(900, 700);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Header with student info
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);

        // Tabbed content
        mainPanel.add(createTabbedPane(), BorderLayout.CENTER);

        // Close button
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(CARD_BG);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
            }
        };
        header.setOpaque(false);
        header.setLayout(new BorderLayout(20, 0));
        header.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Avatar placeholder
        JPanel avatarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(PRIMARY);
                g2d.fillOval(0, 0, 80, 80);
                
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 32));
                String initials = "" + student.getFirstName().charAt(0) + student.getLastName().charAt(0);
                FontMetrics fm = g2d.getFontMetrics();
                int x = (80 - fm.stringWidth(initials)) / 2;
                int y = ((80 - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(initials, x, y);
            }
        };
        avatarPanel.setPreferredSize(new Dimension(80, 80));
        avatarPanel.setOpaque(false);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        JLabel nameLabel = new JLabel(student.getFullName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 24));
        nameLabel.setForeground(TEXT_DARK);
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel idLabel = new JLabel("ID: " + student.getStudentId() + " • " + student.getCourse());
        idLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        idLabel.setForeground(TEXT_LIGHT);
        idLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel emailLabel = new JLabel(" " + student.getEmail() + "  " + student.getPhone());
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        emailLabel.setForeground(TEXT_LIGHT);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoPanel.add(nameLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(idLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(emailLabel);

        // Stats
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        statsPanel.setOpaque(false);
        statsPanel.setPreferredSize(new Dimension(350, 70));

        statsPanel.add(createMiniStatCard("Year", String.valueOf(student.getYear()), PRIMARY));
        statsPanel.add(createMiniStatCard("GPA", String.format("%.2f", student.getGpa()), SUCCESS));
        statsPanel.add(createMiniStatCard("Balance", String.format("$%.0f", student.getOutstandingBalance()), 
                                         student.getOutstandingBalance() > 0 ? DANGER : SUCCESS));

        header.add(avatarPanel, BorderLayout.WEST);
        header.add(infoPanel, BorderLayout.CENTER);
        header.add(statsPanel, BorderLayout.EAST);

        return header;
    }

    private JPanel createMiniStatCard(String label, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(248, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(226, 232, 240), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 20));
        valueLabel.setForeground(color);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.PLAIN, 11));
        labelComp.setForeground(TEXT_LIGHT);
        labelComp.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(valueLabel);
        card.add(Box.createRigidArea(new Dimension(0, 3)));
        card.add(labelComp);

        return card;
    }

    private JTabbedPane createTabbedPane() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 13));
        tabbedPane.setBackground(CARD_BG);

        tabbedPane.addTab(" Basic Info", createBasicInfoPanel());
        tabbedPane.addTab(" Study History", createStudyHistoryPanel());
        tabbedPane.addTab(" Payment History", createPaymentHistoryPanel());

        return tabbedPane;
    }

    private JPanel createBasicInfoPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(CARD_BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(createInfoRow("Student ID:", student.getStudentId()));
        panel.add(createInfoRow("First Name:", student.getFirstName()));
        panel.add(createInfoRow("Last Name:", student.getLastName()));
        panel.add(createInfoRow("Email:", student.getEmail()));
        panel.add(createInfoRow("Phone:", student.getPhone()));
        panel.add(createInfoRow("Course/Program:", student.getCourse()));
        panel.add(createInfoRow("Year Level:", "Year " + student.getYear()));
        panel.add(createInfoRow("GPA:", String.format("%.2f", student.getGpa())));
        panel.add(createInfoRow("Address:", student.getFullAddress()));
        panel.add(createInfoRow("Enrollment Date:", student.getEnrollmentDate().isEmpty() ? "N/A" : student.getEnrollmentDate()));

        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createInfoRow(String label, String value) {
        JPanel row = new JPanel(new BorderLayout(15, 0));
        row.setBackground(CARD_BG);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        row.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.BOLD, 14));
        labelComp.setForeground(TEXT_DARK);
        labelComp.setPreferredSize(new Dimension(150, 25));

        JLabel valueComp = new JLabel(value);
        valueComp.setFont(new Font("Arial", Font.PLAIN, 14));
        valueComp.setForeground(TEXT_LIGHT);

        row.add(labelComp, BorderLayout.WEST);
        row.add(valueComp, BorderLayout.CENTER);

        return row;
    }

    private JPanel createStudyHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] columns = {"Semester", "Course Code", "Course Name", "Credits", "Grade", "Points"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        List<StudyRecord> records = student.getStudyHistory();
        for (StudyRecord record : records) {
            Object[] row = {
                record.getSemester(),
                record.getCourseCode(),
                record.getCourseName(),
                record.getCredits(),
                record.getGrade(),
                String.format("%.1f", record.getGradePoint())
            };
            model.addRow(row);
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));

        // Striped rows
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(CARD_BG);
                    } else {
                        c.setBackground(new Color(249, 250, 251));
                    }
                }
                
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(TEXT_DARK);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createPaymentHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] columns = {"Payment ID", "Date", "Description", "Amount", "Status", "Method"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        List<PaymentRecord> records = student.getPaymentHistory();
        for (PaymentRecord record : records) {
            Object[] row = {
                record.getPaymentId(),
                record.getDate(),
                record.getDescription(),
                String.format("$%.2f", record.getAmount()),
                record.getStatus(),
                record.getPaymentMethod()
            };
            model.addRow(row);
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));

        // Custom renderer for status column
        table.getColumn("Status").setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(CARD_BG);
                    } else {
                        c.setBackground(new Color(249, 250, 251));
                    }
                }
                
                String status = value.toString();
                if (status.equals("Paid")) {
                    setForeground(SUCCESS);
                } else if (status.equals("Pending")) {
                    setForeground(WARNING);
                } else if (status.equals("Overdue")) {
                    setForeground(DANGER);
                }
                
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(TEXT_DARK);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240), 1));

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panel.setBackground(BG);

        JButton closeButton = new JButton("Close") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(TEXT_LIGHT);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                
                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(getText(), x, y);
            }
        };
        
        closeButton.setFont(new Font("Arial", Font.BOLD, 13));
        closeButton.setPreferredSize(new Dimension(120, 40));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setContentAreaFilled(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.addActionListener(e -> dispose());

        panel.add(closeButton);

        return panel;
    }
}

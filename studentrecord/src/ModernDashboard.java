import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.List;

public class ModernDashboard extends JFrame {
    private StudentManager manager;
    private AuthenticationManager authManager;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JPanel contentPanel;
    private JLabel totalStudentsLabel, avgGpaLabel, activeLabel, revenueLabel;
    private JPanel currentPanel;
    private JPanel studentsPanel;  // We'll create this
    private PaymentsPanel paymentsPanel;
    private ReportsPanel reportsPanel;



    private final Color SIDEBAR_BG = new Color(15, 23, 42);
    private final Color CONTENT_BG = new Color(248, 250, 252);
    private final Color CARD_BG = Color.WHITE;
    private final Color PRIMARY = new Color(99, 102, 241);
    private final Color PRIMARY_HOVER = new Color(79, 70, 229);
    private final Color SUCCESS = new Color(34, 197, 94);
    private final Color WARNING = new Color(251, 146, 60);
    private final Color DANGER = new Color(239, 68, 68);
    private final Color INFO = new Color(59, 130, 246);
    private final Color TEXT_DARK = new Color(15, 23, 42);
    private final Color TEXT_LIGHT = new Color(100, 116, 139);
    private final Color BORDER = new Color(226, 232, 240);

    public ModernDashboard(AuthenticationManager authManager) {
        this.authManager = authManager;
        this.manager = new StudentManager();

        this.studentsPanel = createMainContent();
        this.paymentsPanel = new PaymentsPanel(manager);
        this.reportsPanel = new ReportsPanel(manager);
        this.currentPanel = studentsPanel;

        initializeUI();
        loadStudentData();
    }

    private void initializeUI() {
        setTitle("Student Management System - Modern Dashboard");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(0, 0));

        // Sidebar
        add(createSidebar(), BorderLayout.WEST);

        // Main content area
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(CONTENT_BG);

        contentPanel.add(createTopBar(), BorderLayout.NORTH);
        contentPanel.add(currentPanel, BorderLayout.CENTER);



        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(260, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Logo section
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(SIDEBAR_BG);
        logoPanel.setMaximumSize(new Dimension(260, 80));

        JLabel logoLabel = new JLabel("Jujutsu University");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 22));
        logoLabel.setForeground(Color.WHITE);
        logoPanel.add(logoLabel);

        sidebar.add(logoPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));

        // Menu items
        sidebar.add(createMenuButton(" Dashboard", true));
        sidebar.add(createMenuButton(" Students", false));
        sidebar.add(createMenuButton(" Payments", false));
        sidebar.add(createMenuButton(" Reports", false));


        sidebar.add(Box.createVerticalGlue());

        // User info at bottom
        JPanel userPanel = new JPanel();
        userPanel.setBackground(new Color(30, 41, 59));
        userPanel.setMaximumSize(new Dimension(240, 60));
        userPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        userPanel.setLayout(new BorderLayout());

        JLabel userLabel = new JLabel("<html><b>" + authManager.getCurrentUser().getFullName() +
                "</b><br><small>" + authManager.getCurrentUser().getRole() + "</small></html>");
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("Arial", Font.BOLD, 16));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBackground(SIDEBAR_BG);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> logout());

        userPanel.add(userLabel, BorderLayout.CENTER);
        userPanel.add(logoutBtn, BorderLayout.EAST);

        sidebar.add(userPanel);

        return sidebar;
    }

    private JPanel createMenuButton(String text, boolean active) {
        JPanel button = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (active) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setColor(PRIMARY);
                    g2d.fill(new RoundRectangle2D.Float(10, 0, getWidth() - 20, getHeight(), 12, 12));
                }
            }
        };

        button.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 12));
        button.setMaximumSize(new Dimension(260, 48));
        button.setOpaque(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(active ? Color.WHITE : new Color(148, 163, 184));

        button.add(label);

        // Add click handler
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMenuClick(text);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                if (!active) {
                    label.setForeground(Color.WHITE);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!active) {
                    label.setForeground(new Color(148, 163, 184));
                }
            }
        });

        return button;
    }

    private void handleMenuClick(String menuText) {

        contentPanel.remove(currentPanel);

        // Switch to selected panel
        if (menuText.contains("Dashboard") || menuText.contains("Students")) {
            currentPanel = studentsPanel;

            if (contentPanel.getComponentCount() > 0 &&
                    contentPanel.getComponent(0) instanceof JPanel) {
                contentPanel.getComponent(0).setVisible(true);
            }
        } else if (menuText.contains("Payments")) {
            currentPanel = paymentsPanel;
            // Hide the top bar for payments view
            if (contentPanel.getComponentCount() > 0 &&
                    contentPanel.getComponent(0) instanceof JPanel) {
                contentPanel.getComponent(0).setVisible(false);
            }
        } else if (menuText.contains("Reports")) {
            currentPanel = reportsPanel;
            // Hide the top bar for reports view
            if (contentPanel.getComponentCount() > 0 &&
                    contentPanel.getComponent(0) instanceof JPanel) {
                contentPanel.getComponent(0).setVisible(false);
            }
        } else if (menuText.contains("Courses")) {
            //  nothing for now
            return;
        } else if (menuText.contains("Settings")) {
            //  nothing for now
            return;
        }


        // Add new panel and refresh
        contentPanel.add(currentPanel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();

        updateSidebarHighlight(menuText);
    }
    private void updateSidebarHighlight(String selectedMenu) {

        System.out.println("Switched to: " + selectedMenu);
    }


    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));

        // Title
        JLabel titleLabel = new JLabel("Student Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_DARK);

        // Search bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        searchPanel.setBackground(Color.WHITE);

        searchField = createModernSearchField();
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                searchStudents();
            }
        });

        JButton addButton = createActionButton("+ Add Student", PRIMARY);
        addButton.addActionListener(e -> showAddDialog());

        searchPanel.add(searchField);
        searchPanel.add(addButton);

        topBar.add(titleLabel, BorderLayout.WEST);
        topBar.add(searchPanel, BorderLayout.EAST);

        return topBar;
    }

    private JTextField createModernSearchField() {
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
                    g2d.drawString(" Search students...", 15, 25);
                }
            }
        };

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 40));
        field.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        field.setOpaque(false);
        field.setForeground(TEXT_DARK);

        return field;
    }

    private JButton createActionButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2d.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(bgColor.brighter());
                } else {
                    g2d.setColor(bgColor);
                }

                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));

                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(getText(), x, y);
            }
        };

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(140, 40));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JPanel createMainContent() {
        JPanel mainContent = new JPanel(new BorderLayout(0, 20));
        mainContent.setBackground(CONTENT_BG);
        mainContent.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Stats cards
        mainContent.add(createStatsPanel(), BorderLayout.NORTH);

        // Table and actions
        mainContent.add(createTableSection(), BorderLayout.CENTER);

        return mainContent;
    }

    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        statsPanel.setBackground(CONTENT_BG);
        statsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        totalStudentsLabel = new JLabel("0");
        avgGpaLabel = new JLabel("0.00");
        activeLabel = new JLabel("0");
        revenueLabel = new JLabel("$0");

        statsPanel.add(createStatCard(" Total Students", totalStudentsLabel, INFO));
        statsPanel.add(createStatCard(" Average GPA", avgGpaLabel, SUCCESS));
        statsPanel.add(createStatCard(" Active", activeLabel, PRIMARY));
        statsPanel.add(createStatCard(" Revenue", revenueLabel, WARNING));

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
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));

                // Accent bar on left
                g2d.setColor(accentColor);
                g2d.fill(new RoundRectangle2D.Float(0, 0, 4, getHeight(), 4, 4));
            }
        };

        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabelComp = new JLabel(title);
        titleLabelComp.setFont(new Font("Arial", Font.PLAIN, 13));
        titleLabelComp.setForeground(TEXT_LIGHT);
        titleLabelComp.setAlignmentX(Component.LEFT_ALIGNMENT);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 32));
        valueLabel.setForeground(TEXT_DARK);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(titleLabelComp);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(valueLabel);

        return card;
    }

    private JPanel createTableSection() {
        JPanel section = new JPanel(new BorderLayout(0, 15));
        section.setBackground(CONTENT_BG);

        // Action buttons
        section.add(createActionButtonsPanel(), BorderLayout.NORTH);

        // Table
        section.add(createModernTable(), BorderLayout.CENTER);

        return section;
    }

    private JPanel createActionButtonsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panel.setBackground(CONTENT_BG);

        JButton editBtn = createActionButton(" Edit", INFO);
        editBtn.addActionListener(e -> showEditDialog());

        JButton deleteBtn = createActionButton(" Delete", DANGER);
        deleteBtn.addActionListener(e -> deleteStudent());

        JButton viewBtn = createActionButton(" View Details", PRIMARY);
        viewBtn.addActionListener(e -> viewStudentDetails());

        JButton refreshBtn = createActionButton(" Refresh", new Color(100, 116, 139));
        refreshBtn.addActionListener(e -> loadStudentData());

        panel.add(editBtn);
        panel.add(deleteBtn);
        panel.add(viewBtn);
        panel.add(refreshBtn);

        return panel;
    }

    private JPanel createModernTable() {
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

        String[] columns = {"ID", "Name", "Email", "Course", "Year", "GPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 13));
        studentTable.setRowHeight(50);
        studentTable.setShowGrid(false);
        studentTable.setIntercellSpacing(new Dimension(0, 0));
        studentTable.setSelectionBackground(new Color(99, 102, 241, 40)); // More visible selection
        studentTable.setSelectionForeground(TEXT_DARK);
        studentTable.setBackground(CARD_BG);
        studentTable.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Hand cursor

//  For SELECTION
        studentTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (isSelected) {

                    c.setBackground(new Color(219, 234, 254)); // Light indigo
                    c.setForeground(TEXT_DARK);
                } else {

                    if (row % 2 == 0) {
                        c.setBackground(CARD_BG);
                    } else {
                        c.setBackground(new Color(249, 250, 251));
                    }
                    c.setForeground(TEXT_DARK);
                }


                setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

                return c;
            }
        });

        // Mouse motion listener for smooth hover effect
        studentTable.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                studentTable.repaint();
            }
        });

        // Mouse listener to clear hover when exiting table
        studentTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                studentTable.repaint();
            }
        });

        // Header styling
        JTableHeader header = studentTable.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 13));
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(TEXT_DARK);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 45));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, BORDER));

        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(JLabel.LEFT);
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setBorder(
                BorderFactory.createEmptyBorder(0, 15, 0, 15)
        );

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(CARD_BG);
        scrollPane.getViewport().setBackground(CARD_BG);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private void loadStudentData() {
        tableModel.setRowCount(0);
        List<Student> students = manager.getAllStudents();

        for (Student student : students) {
            Object[] row = {
                    student.getStudentId(),
                    student.getFullName(),
                    student.getEmail(),
                    student.getCourse(),
                    "Year " + student.getYear(),
                    String.format("%.2f", student.getGpa())
            };
            tableModel.addRow(row);
        }

        updateStats();
    }

    private void updateStats() {
        totalStudentsLabel.setText(String.valueOf(manager.getStudentCount()));
        avgGpaLabel.setText(String.format("%.2f", manager.getAverageGPA()));
        activeLabel.setText(String.valueOf(manager.getActiveStudents()));
        revenueLabel.setText(String.format("$%.0f", manager.getTotalRevenue()));
    }

    private void searchStudents() {
        String query = searchField.getText().trim();
        tableModel.setRowCount(0);

        List<Student> students = query.isEmpty() ?
                manager.getAllStudents() :
                manager.searchStudents(query);

        for (Student student : students) {
            Object[] row = {
                    student.getStudentId(),
                    student.getFullName(),
                    student.getEmail(),
                    student.getCourse(),
                    "Year " + student.getYear(),
                    String.format("%.2f", student.getGpa())
            };
            tableModel.addRow(row);
        }
    }

    private void showAddDialog() {
        AddEditStudentDialog dialog = new AddEditStudentDialog(this, manager, null);
        dialog.setVisible(true);

        if (dialog.isSaveClicked()) {
            Student newStudent = dialog.getStudent();
            manager.addStudent(newStudent);
            loadStudentData();
            JOptionPane.showMessageDialog(this,
                    "Student added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showEditDialog() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student to edit.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = manager.getStudent(selectedRow);
        AddEditStudentDialog dialog = new AddEditStudentDialog(this, manager, student);
        dialog.setVisible(true);

        if (dialog.isSaveClicked()) {
            Student updatedStudent = dialog.getStudent();
            manager.updateStudent(selectedRow, updatedStudent);
            loadStudentData();
            JOptionPane.showMessageDialog(this,
                    "Student updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = manager.getStudent(selectedRow);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete " + student.getFullName() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            manager.deleteStudent(selectedRow);
            loadStudentData();
        }
    }

    private void viewStudentDetails() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student to view.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student student = manager.getStudent(selectedRow);
        new StudentDetailsDialog(this, student).setVisible(true);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            authManager.logout();
            dispose();

            SwingUtilities.invokeLater(() -> {
                ModernLoginScreen loginScreen = new ModernLoginScreen(authManager);
                loginScreen.setVisible(true);
            });
        }
    }
}

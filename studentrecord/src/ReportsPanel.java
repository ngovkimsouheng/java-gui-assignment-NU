import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;

public class ReportsPanel extends JPanel {
    private StudentManager manager;

    // Colors
    private final Color CARD_BG = Color.WHITE;
    private final Color PRIMARY = new Color(99, 102, 241);
    private final Color SUCCESS = new Color(34, 197, 94);
    private final Color WARNING = new Color(251, 146, 60);
    private final Color DANGER = new Color(239, 68, 68);
    private final Color INFO = new Color(59, 130, 246);
    private final Color TEXT_DARK = new Color(15, 23, 42);
    private final Color TEXT_LIGHT = new Color(100, 116, 139);
    private final Color CONTENT_BG = new Color(248, 250, 252);

    public ReportsPanel(StudentManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout(0, 20));
        setBackground(CONTENT_BG);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        initializeUI();
    }

    private void initializeUI() {
        // Header
        JLabel title = new JLabel("Reports & Analytics");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(TEXT_DARK);
        add(title, BorderLayout.NORTH);

        // Main content
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(CONTENT_BG);

        // Overview stats
        mainPanel.add(createOverviewPanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Students by course
        mainPanel.add(createCourseDistribution());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // GPA
        mainPanel.add(createGPADistribution());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // Payment status
        mainPanel.add(createPaymentStatus());

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createOverviewPanel() {
        JPanel panel = createReportCard(" System Overview");
        panel.setLayout(new GridLayout(2, 3, 15, 15));

        Map<String, String> stats = new LinkedHashMap<>();
        stats.put("Total Students", String.valueOf(manager.getStudentCount()));
        stats.put("Average GPA", String.format("%.2f", manager.getAverageGPA()));
        stats.put("Total Revenue", String.format("$%.0f", manager.getTotalRevenue()));
        stats.put("Active Students", String.valueOf(manager.getActiveStudents()));

        long totalPayments = manager.getAllStudents().stream()
                .mapToLong(s -> s.getPaymentHistory().size())
                .sum();
        stats.put("Total Payments", String.valueOf(totalPayments));

        long totalCourses = manager.getAllStudents().stream()
                .mapToLong(s -> s.getStudyHistory().size())
                .sum();
        stats.put("Courses Taken", String.valueOf(totalCourses));

        for (Map.Entry<String, String> entry : stats.entrySet()) {
            panel.add(createStatItem(entry.getKey(), entry.getValue()));
        }

        return panel;
    }

    private JPanel createCourseDistribution() {
        JPanel panel = createReportCard(" Students by Program");
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        Map<String, Long> courseCount = new HashMap<>();
        for (Student student : manager.getAllStudents()) {
            courseCount.put(student.getCourse(),
                    courseCount.getOrDefault(student.getCourse(), 0L) + 1);
        }

        int maxCount = courseCount.values().stream()
                .mapToInt(Long::intValue)
                .max()
                .orElse(1);

        for (Map.Entry<String, Long> entry : courseCount.entrySet()) {
            panel.add(createProgressBar(entry.getKey(), entry.getValue().intValue(), maxCount, PRIMARY));
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        return panel;
    }

    private JPanel createGPADistribution() {
        JPanel panel = createReportCard(" GPA Distribution");
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        int excellent = 0, good = 0, average = 0, poor = 0;

        for (Student student : manager.getAllStudents()) {
            double gpa = student.getGpa();
            if (gpa >= 3.7) excellent++;
            else if (gpa >= 3.0) good++;
            else if (gpa >= 2.5) average++;
            else poor++;
        }

        int total = manager.getStudentCount();

        panel.add(createProgressBar("Excellent (3.7-4.0)", excellent, total, SUCCESS));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createProgressBar("Good (3.0-3.69)", good, total, PRIMARY));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createProgressBar("Average (2.5-2.99)", average, total, WARNING));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createProgressBar("Below Average (<2.5)", poor, total, DANGER));

        return panel;
    }

    private JPanel createPaymentStatus() {
        JPanel panel = createReportCard(" Payment Status Overview");
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        int paid = 0, pending = 0, overdue = 0;

        for (Student student : manager.getAllStudents()) {
            for (PaymentRecord payment : student.getPaymentHistory()) {
                if (payment.getStatus().equals("Paid")) paid++;
                else if (payment.getStatus().equals("Pending")) pending++;
                else if (payment.getStatus().equals("Overdue")) overdue++;
            }
        }

        int total = paid + pending + overdue;

        panel.add(createProgressBar("Paid", paid, total, SUCCESS));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createProgressBar("Pending", pending, total, WARNING));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createProgressBar("Overdue", overdue, total, DANGER));

        return panel;
    }

    private JPanel createReportCard(String title) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(CARD_BG);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
            }
        };

        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_DARK);

        return card;
    }

    private JPanel createStatItem(String label, String value) {
        JPanel item = new JPanel();
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
        item.setOpaque(false);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 28));
        valueLabel.setForeground(TEXT_DARK);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.PLAIN, 12));
        labelComp.setForeground(TEXT_LIGHT);
        labelComp.setAlignmentX(Component.CENTER_ALIGNMENT);

        item.add(valueLabel);
        item.add(Box.createRigidArea(new Dimension(0, 5)));
        item.add(labelComp);

        return item;
    }

    private JPanel createProgressBar(String label, int value, int max, Color color) {
        JPanel container = new JPanel(new BorderLayout(10, 0));
        container.setOpaque(false);
        container.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.PLAIN, 13));
        labelComp.setForeground(TEXT_DARK);
        labelComp.setPreferredSize(new Dimension(200, 25));

        JPanel progressPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Background
                g2d.setColor(new Color(229, 231, 235));
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 8, 8));

                // Progress
                if (max > 0) {
                    int progressWidth = (int) ((double) value / max * getWidth());
                    g2d.setColor(color);
                    g2d.fill(new RoundRectangle2D.Float(0, 0, progressWidth, getHeight(), 8, 8));
                }
            }
        };
        progressPanel.setOpaque(false);
        progressPanel.setPreferredSize(new Dimension(300, 25));

        JLabel valueLabel = new JLabel(String.valueOf(value));
        valueLabel.setFont(new Font("Arial", Font.BOLD, 13));
        valueLabel.setForeground(TEXT_DARK);

        container.add(labelComp, BorderLayout.WEST);
        container.add(progressPanel, BorderLayout.CENTER);
        container.add(valueLabel, BorderLayout.EAST);

        return container;
    }
}

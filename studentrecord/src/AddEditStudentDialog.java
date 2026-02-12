import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class AddEditStudentDialog extends JDialog {
    private StudentManager manager;
    private Student existingStudent;
    private boolean isEditMode;

    private JTextField idField, firstNameField, lastNameField, emailField;
    private JTextField phoneField, courseField, addressField, cityField, zipField;
    private JSpinner yearSpinner, gpaSpinner;

    private boolean saveClicked = false;

    // Modern Colors
    private final Color PRIMARY = new Color(99, 102, 241);
    private final Color SUCCESS = new Color(34, 197, 94);
    private final Color TEXT_DARK = new Color(15, 23, 42);
    private final Color TEXT_LIGHT = new Color(100, 116, 139);
    private final Color BG = new Color(248, 250, 252);
    private final Color CARD_BG = Color.WHITE;

    public AddEditStudentDialog(Frame parent, StudentManager manager, Student student) {
        super(parent, student == null ? "Add New Student" : "Edit Student", true);
        this.manager = manager;
        this.existingStudent = student;
        this.isEditMode = (student != null);
        initializeUI();
    }

    private void initializeUI() {
        setSize(600, 800);
        setLocationRelativeTo(getParent());
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Header
        mainPanel.add(createHeader(), BorderLayout.NORTH);

        // Form in scroll pane
        JScrollPane formScrollPane = new JScrollPane(createFormPanel());
        formScrollPane.setBorder(BorderFactory.createEmptyBorder());
        formScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        formScrollPane.setBackground(BG);
        mainPanel.add(formScrollPane, BorderLayout.CENTER);

        // Buttons
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(PRIMARY);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
            }
        };
        header.setOpaque(false);
        header.setLayout(new FlowLayout(FlowLayout.LEFT));
        header.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel(isEditMode ? " Edit Student Information" : " Add New Student");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        header.add(titleLabel);

        return header;
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(CARD_BG);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 16, 16));
            }
        };
        formPanel.setOpaque(false);
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 5, 8, 5);

        // Initialize text fields
        idField = createTextField(isEditMode ? existingStudent.getStudentId() : "");
        firstNameField = createTextField(isEditMode ? existingStudent.getFirstName() : "");
        lastNameField = createTextField(isEditMode ? existingStudent.getLastName() : "");
        emailField = createTextField(isEditMode ? existingStudent.getEmail() : "");
        phoneField = createTextField(isEditMode ? existingStudent.getPhone() : "");
        courseField = createTextField(isEditMode ? existingStudent.getCourse() : "");
        addressField = createTextField(isEditMode ? existingStudent.getAddress() : "");
        cityField = createTextField(isEditMode ? existingStudent.getCity() : "");


        // Year spinner
        yearSpinner = new JSpinner(new SpinnerNumberModel(
                isEditMode ? existingStudent.getYear() : 1, 1, 6, 1));
        yearSpinner.setFont(new Font("Arial", Font.PLAIN, 14));
        yearSpinner.setPreferredSize(new Dimension(300, 38));
        ((JSpinner.DefaultEditor) yearSpinner.getEditor()).getTextField().setEditable(false);

        // GPA text field
        gpaSpinner = new JSpinner(new SpinnerNumberModel(
                isEditMode ? existingStudent.getGpa() : 0.0, 0.0, 4.0, 0.01));
        gpaSpinner.setFont(new Font("Arial", Font.PLAIN, 14));
        gpaSpinner.setPreferredSize(new Dimension(300, 38));
        //  users can type
        JSpinner.DefaultEditor gpaEditor = (JSpinner.DefaultEditor) gpaSpinner.getEditor();
        gpaEditor.getTextField().setEditable(true);


        int row = 0;
        addFormField(formPanel, gbc, "Student ID: *", idField, row++);
        addFormField(formPanel, gbc, "First Name: *", firstNameField, row++);
        addFormField(formPanel, gbc, "Last Name: *", lastNameField, row++);
        addFormField(formPanel, gbc, "Email: *", emailField, row++);
        addFormField(formPanel, gbc, "Phone:", phoneField, row++);
        addFormField(formPanel, gbc, "Course/Program: *", courseField, row++);
        addFormField(formPanel, gbc, "Year Level:", yearSpinner, row++);
        addFormField(formPanel, gbc, "GPA (0.0-4.0):", gpaSpinner, row++);
        addFormField(formPanel, gbc, "Address:", addressField, row++);
        addFormField(formPanel, gbc, "City:", cityField, row++);

        return formPanel;
    }

    private JTextField createTextField(String text) {
        JTextField field = new JTextField(text);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return field;
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JComponent field, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;

        JLabel labelComp = new JLabel(label);
        labelComp.setFont(new Font("Arial", Font.BOLD, 14));
        labelComp.setForeground(TEXT_DARK);
        panel.add(labelComp, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field, gbc);
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panel.setBackground(BG);

        JButton saveButton = createStyledButton(isEditMode ? "Update Student" : "Add Student", SUCCESS);
        saveButton.addActionListener(e -> saveStudent());

        JButton cancelButton = createStyledButton("Cancel", new Color(100, 116, 139));
        cancelButton.addActionListener(e -> dispose());

        panel.add(cancelButton);
        panel.add(saveButton);

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor) {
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

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(150, 42));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void saveStudent() {
        // Validation
        if (!validateInput()) {
            return;
        }

        String studentId = idField.getText().trim();

        // Check for duplicate ID
        if (!isEditMode || !studentId.equals(existingStudent.getStudentId())) {
            if (manager.isStudentIdExists(studentId)) {
                JOptionPane.showMessageDialog(this,
                        "Student ID already exists!",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        // Create or update student
        Student student = new Student(
                studentId,
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                courseField.getText().trim(),
                (Integer) yearSpinner.getValue(),
                (Double) gpaSpinner.getValue()
        );

        student.setAddress(addressField.getText().trim());
        student.setCity(cityField.getText().trim());


        // Copy payment and study history if editing
        if (isEditMode) {
            for (PaymentRecord payment : existingStudent.getPaymentHistory()) {
                student.addPaymentRecord(payment);
            }
            for (StudyRecord study : existingStudent.getStudyHistory()) {
                student.addStudyRecord(study);
            }
            student.setEnrollmentDate(existingStudent.getEnrollmentDate());
        } else {
            student.setEnrollmentDate(java.time.LocalDate.now().toString());
        }

        saveClicked = true;
        dispose();
    }

    private boolean validateInput() {
        if (idField.getText().trim().isEmpty()) {
            showError("Student ID is required!");
            return false;
        }
        if (firstNameField.getText().trim().isEmpty()) {
            showError("First Name is required!");
            return false;
        }
        if (lastNameField.getText().trim().isEmpty()) {
            showError("Last Name is required!");
            return false;
        }
        if (emailField.getText().trim().isEmpty()) {
            showError("Email is required!");
            return false;
        }
        if (courseField.getText().trim().isEmpty()) {
            showError("Course/Program is required!");
            return false;
        }

        // Validate GPA input
        try {
            double gpa = (Double) gpaSpinner.getValue();
            if (gpa < 0.0 || gpa > 4.0) {
                showError("GPA must be between 0.0 and 4.0!");
                return false;
            }
        } catch (Exception e) {
            showError("Please enter a valid GPA (0.0 - 4.0)!");
            return false;
        }

        return true;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public boolean isSaveClicked() {
        return saveClicked;
    }

    public Student getStudent() {
        if (!saveClicked) return null;

        Student student = new Student(
                idField.getText().trim(),
                firstNameField.getText().trim(),
                lastNameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                courseField.getText().trim(),
                (Integer) yearSpinner.getValue(),
                (Double) gpaSpinner.getValue()
        );

        student.setAddress(addressField.getText().trim());
        student.setCity(cityField.getText().trim());


        if (isEditMode) {
            for (PaymentRecord payment : existingStudent.getPaymentHistory()) {
                student.addPaymentRecord(payment);
            }
            for (StudyRecord study : existingStudent.getStudyHistory()) {
                student.addStudyRecord(study);
            }
            student.setEnrollmentDate(existingStudent.getEnrollmentDate());
        } else {
            student.setEnrollmentDate(java.time.LocalDate.now().toString());
        }

        return student;
    }
}

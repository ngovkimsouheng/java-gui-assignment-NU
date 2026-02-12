import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class ModernLoginScreen extends JFrame {
    private AuthenticationManager authManager;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel messageLabel;


    private final Color BG_GRADIENT_START = new Color(15, 32, 39);
    private final Color BG_GRADIENT_END = new Color(32, 58, 67);
    private final Color CARD_BG = new Color(255, 255, 255, 250);
    private final Color PRIMARY = new Color(99, 102, 241); // Indigo
    private final Color PRIMARY_HOVER = new Color(79, 70, 229);
    private final Color TEXT_DARK = new Color(17, 24, 39);
    private final Color TEXT_LIGHT = new Color(107, 114, 128);
    private final Color ERROR = new Color(239, 68, 68);
    private final Color SUCCESS = new Color(34, 197, 94);

    public ModernLoginScreen(AuthenticationManager authManager) {
        this.authManager = authManager;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Student Management System - Login");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        //  gradient background panel
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, BG_GRADIENT_START,
                    0, getHeight(), BG_GRADIENT_END
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new GridBagLayout());

        // Login card
        JPanel loginCard = createLoginCard();
        mainPanel.add(loginCard);

        add(mainPanel);
    }

    private JPanel createLoginCard() {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(CARD_BG);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 30, 30));
            }
        };
        card.setOpaque(false);
        card.setPreferredSize(new Dimension(400, 520));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Logo/Icon
        JLabel iconLabel = new JLabel("🎓");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title
        JLabel titleLabel = new JLabel("Welcome Back");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Login to your account");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_LIGHT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

// Username section
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        usernameLabel.setForeground(TEXT_DARK);
        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameField = createModernTextField();
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameField.setMaximumSize(new Dimension(340, 48));
        // Press Enter to move to password field
        usernameField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    passwordField.requestFocus();
                }
            }
        });

// Password section
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passwordLabel.setForeground(TEXT_DARK);
        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        passwordField = createModernPasswordField();
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField.setMaximumSize(new Dimension(340, 48));

        // Message label
        messageLabel = new JLabel(" ");
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        messageLabel.setForeground(ERROR);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Login button
        JButton loginButton = createModernButton("Sign In");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> performLogin());

        // Info text
        JLabel infoLabel = new JLabel("<html><center><div style='color:#6B7280; font-size:12px;'>" +
                                     "Demo: admin/admin***</div></center></html>");
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        card.add(iconLabel);
        card.add(Box.createRigidArea(new Dimension(0, 20)));
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 8)));
        card.add(subtitleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 40)));
        
        card.add(usernameLabel);
        card.add(Box.createRigidArea(new Dimension(0, 8)));
        card.add(usernameField);
        card.add(Box.createRigidArea(new Dimension(0, 20)));
        
        card.add(passwordLabel);
        card.add(Box.createRigidArea(new Dimension(0, 8)));
        card.add(passwordField);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        
        card.add(messageLabel);
        card.add(Box.createRigidArea(new Dimension(0, 25)));
        card.add(loginButton);
        card.add(Box.createRigidArea(new Dimension(0, 30)));
        card.add(infoLabel);

        return card;
    }

    private JTextField createModernTextField() {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(243, 244, 246));
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                super.paintComponent(g);
            }
        };
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(320, 45));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        field.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        field.setOpaque(false);
        field.setForeground(TEXT_DARK);
        
        return field;
    }

    private JPasswordField createModernPasswordField() {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(243, 244, 246));
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                super.paintComponent(g);
            }
        };
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(320, 45));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        field.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        field.setOpaque(false);
        field.setForeground(TEXT_DARK);
        
        field.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        });
        
        return field;
    }

    private JButton createModernButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2d.setColor(PRIMARY_HOVER.darker());
                } else if (getModel().isRollover()) {
                    g2d.setColor(PRIMARY_HOVER);
                } else {
                    g2d.setColor(PRIMARY);
                }
                
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                
                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(getText(), x, y);
            }
        };
        
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setPreferredSize(new Dimension(320, 48));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showMessage("Please enter username and password", ERROR);
            return;
        }

        if (authManager.authenticate(username, password)) {
            showMessage("Login successful!", SUCCESS);
            
            Timer timer = new Timer(500, e -> {
                dispose();
                openMainSystem();
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            showMessage("Invalid username or password", ERROR);
            passwordField.setText("");
        }
    }

    private void showMessage(String message, Color color) {
        messageLabel.setText(message);
        messageLabel.setForeground(color);
    }

    private void openMainSystem() {
        SwingUtilities.invokeLater(() -> {
            ModernDashboard dashboard = new ModernDashboard(authManager);
            dashboard.setVisible(true);
        });
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            AuthenticationManager authManager = new AuthenticationManager();
            ModernLoginScreen loginScreen = new ModernLoginScreen(authManager);
            loginScreen.setVisible(true);
        });
    }
}

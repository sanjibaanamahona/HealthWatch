package HealthWatch;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class LoginPage extends JFrame {

    private JTextField emailField;
    private JTextField passwordField;

    public LoginPage() {
        setTitle("Login - HealthWatch");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Color bgColor = new Color(230, 240, 236);
        Color cardColor = new Color(143, 179, 226);
        Color loginBtnColor = new Color(120, 165, 210);
        Color forgotBtnColor = new Color(167, 199, 231);
        Color backBtnColor = new Color(145, 191, 225);
        Color textColor = new Color(40, 70, 90);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgColor);
        mainPanel.setLayout(null);
        add(mainPanel);

        JPanel cardPanel = new JPanel(null);
        cardPanel.setBackground(cardColor);
        cardPanel.setBounds(50, 40, 500, 600);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.add(cardPanel);

        JLabel welcomeLabel = new JLabel("Welcome HealthMate ❣️");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        welcomeLabel.setForeground(textColor);
        welcomeLabel.setBounds(30, 20, 440, 40);
        cardPanel.add(welcomeLabel);

        JLabel loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        loginLabel.setForeground(textColor);
        loginLabel.setBounds(30, 80, 100, 30);
        cardPanel.add(loginLabel);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailLabel.setForeground(textColor);
        emailLabel.setBounds(30, 120, 100, 25);
        cardPanel.add(emailLabel);

        emailField = new JTextField();
        styleRoundedField(emailField);
        setupPlaceholder(emailField, "Email");
        emailField.setBounds(30, 150, 440, 45);
        cardPanel.add(emailField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordLabel.setForeground(textColor);
        passwordLabel.setBounds(30, 210, 100, 25);
        cardPanel.add(passwordLabel);

        passwordField = new JTextField();
        styleRoundedField(passwordField);
        setupPlaceholder(passwordField, "Password");
        passwordField.setBounds(30, 240, 440, 45);
        cardPanel.add(passwordField);

        JButton loginBtn = new JButton("Login");
        styleRoundedButton(loginBtn, loginBtnColor);
        loginBtn.setBounds(180, 310, 140, 40);
        cardPanel.add(loginBtn);

        JButton forgotBtn = new JButton("Forgot Password?");
        styleRoundedButton(forgotBtn, forgotBtnColor);
        forgotBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        forgotBtn.setBounds(160, 360, 180, 30);
        cardPanel.add(forgotBtn);

        JButton backBtn = new JButton("Back to Home");
        styleRoundedButton(backBtn, backBtnColor);
        backBtn.setBounds(320, 540, 150, 40);
        cardPanel.add(backBtn);

        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText().trim();

            if (email.isEmpty() || password.isEmpty() ||
                email.equals("Email") || password.equals("Password")) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean authenticated = UserAuthSystem.authenticate(email, password);
            if (authenticated) {
                JOptionPane.showMessageDialog(this, "Login successful!");

                new CustomerDashboard(email).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid email or password.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        forgotBtn.addActionListener(e -> {
            new ForgetPasswordPage().setVisible(true);
        });

        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            this.dispose();
        });
    }

    private void styleRoundedField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setOpaque(false);
        field.setBackground(Color.WHITE);
        field.setBorder(new EmptyBorder(8, 15, 8, 15));

        field.setUI(new javax.swing.plaf.basic.BasicTextFieldUI() {
            protected void paintSafely(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(field.getBackground());
                g2.fillRoundRect(0, 0, field.getWidth(), field.getHeight(), 30, 30);
                g2.setColor(new Color(100, 160, 190));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, field.getWidth() - 3, field.getHeight() - 3, 30, 30);
                g2.dispose();
                super.paintSafely(g);
            }
        });
    }

    private void styleRoundedButton(JButton button, Color bgColor) {
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(button.getBackground());
                g2.fillRoundRect(0, 0, button.getWidth(), button.getHeight(), 40, 40);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, button.getWidth() - 3, button.getHeight() - 3, 40, 40);
                g2.dispose();
                super.paint(g, c);
            }
        });
    }

    private void setupPlaceholder(JTextField field, String placeholder) {
        field.setText(placeholder);
        field.setForeground(new Color(160, 160, 160));
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(new Color(160, 160, 160));
                    field.setText(placeholder);
                }
            }
        });
    }
}

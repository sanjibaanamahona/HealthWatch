package HealthWatch;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.IOException;

public class RegisterPage extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JTextField passwordField;

    public RegisterPage() {
        setTitle("Register - HealthWatch");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        Color bgColor = new Color(230, 240, 236);          
        Color cardColor = new Color(143, 179, 226);        
        Color registerBtnColor = new Color(145, 191, 225); 
        Color backBtnColor = new Color(167, 199, 231);     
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

        JLabel titleLabel = new JLabel("Create Your Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(textColor);
        titleLabel.setBounds(30, 20, 440, 40);
        cardPanel.add(titleLabel);

        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setBounds(30, 80, 100, 25);
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameLabel.setForeground(textColor);
        cardPanel.add(nameLabel);

        nameField = new JTextField();
        styleRoundedField(nameField);
        setupPlaceholder(nameField, "Enter your full name");
        nameField.setBounds(30, 110, 440, 45);
        cardPanel.add(nameField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(30, 170, 100, 25);
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        emailLabel.setForeground(textColor);
        cardPanel.add(emailLabel);

        emailField = new JTextField();
        styleRoundedField(emailField);
        setupPlaceholder(emailField, "Enter your email");
        emailField.setBounds(30, 200, 440, 45);
        cardPanel.add(emailField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(30, 260, 100, 25);
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        passwordLabel.setForeground(textColor);
        cardPanel.add(passwordLabel);

        passwordField = new JTextField();
        styleRoundedField(passwordField);
        setupPlaceholder(passwordField, "Create a password");
        passwordField.setBounds(30, 290, 440, 45);
        cardPanel.add(passwordField);

        JButton registerBtn = new JButton("Register");
        styleRoundedButton(registerBtn, registerBtnColor);
        registerBtn.setBounds(180, 360, 140, 40);
        cardPanel.add(registerBtn);

        JButton backBtn = new JButton("Back to Login");
        styleRoundedButton(backBtn, backBtnColor);
        backBtn.setBounds(320, 540, 150, 40);
        cardPanel.add(backBtn);

        
        registerBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passwordField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() ||
                name.equals("Enter your full name") ||
                email.equals("Enter your email") ||
                password.equals("Create a password")) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                boolean added = UserAuthSystem.addUser(new UserAuthSystem.User(name, email, password));
                if (added) {
                    JOptionPane.showMessageDialog(this, "Account created successfully! You can now login.");
                    new LoginPage().setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Username or email already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving user: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> {
            new LoginPage().setVisible(true);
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

package HealthWatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AdminLoginPage extends JFrame {
    public AdminLoginPage() {
        setTitle("Admin Login - HealthWatch");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(230, 240, 236));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Admin Login 🛠️");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(40, 70, 90));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField username = new JTextField("Admin ID");
        JPasswordField password = new JPasswordField("admin123");

        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(167, 199, 231));
        loginBtn.setForeground(Color.BLACK);

        loginBtn.addActionListener((ActionEvent e) -> {
            new AdminDashboard().setVisible(true);
            dispose();
        });

        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(username);
        panel.add(Box.createVerticalStrut(10));
        panel.add(password);
        panel.add(Box.createVerticalStrut(20));
        panel.add(loginBtn);

        add(panel);
    }
}

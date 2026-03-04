package HealthWatch;

import javax.swing.*;
import java.awt.*;

public class UserPage extends JFrame {

    private String usernameOrEmail;

    public UserPage(String usernameOrEmail) {
        this.usernameOrEmail = usernameOrEmail;

        setTitle("User Dashboard - HealthWatch");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JLabel welcomeLabel = new JLabel("Welcome, " + usernameOrEmail + "!");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            this.dispose();
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(welcomeLabel, BorderLayout.CENTER);
        panel.add(logoutBtn, BorderLayout.SOUTH);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        add(panel);
    }
}

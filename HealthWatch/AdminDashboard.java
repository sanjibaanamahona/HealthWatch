package HealthWatch;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(230, 240, 236));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        HomePage.ShadowPanel cardShadow = new HomePage.ShadowPanel();
        cardShadow.setLayout(new BorderLayout());
        cardShadow.setPreferredSize(new Dimension(400, 560));
        cardShadow.setOpaque(false);

        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(new Color(143, 179, 226));
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Welcome Admin! 🧑‍💼", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(40, 70, 90));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        titlePanel.add(title);

        JPanel centerBtnPanel = new JPanel();
        centerBtnPanel.setLayout(new BoxLayout(centerBtnPanel, BoxLayout.Y_AXIS));
        centerBtnPanel.setOpaque(false);

        TransparentButton manageProducts = new TransparentButton("Manage Products", "🛠️", "Edit or remove products");
        TransparentButton manageUsers = new TransparentButton("View Registered Users", "👥", "See all users");
        TransparentButton manageServices = new TransparentButton("Manage Services", "🧰", "Edit services");

        for (JComponent btn : new JComponent[]{manageProducts, manageUsers, manageServices}) {
            btn.setBackground(new Color(145, 191, 225));
            btn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            centerBtnPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            centerBtnPanel.add(btn);
        }

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        TransparentButton backBtn = new TransparentButton("Back to Home", "🏠", "Return to Home Page");
        backBtn.setBackground(new Color(145, 191, 225));
        backBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        bottomPanel.add(backBtn);

        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            this.dispose();
        });

        manageProducts.addActionListener(e -> {
            new ManageProductsPage().setVisible(true);
            this.dispose();
        });

        manageUsers.addActionListener(e -> {
            new RegisteredUsersPage().setVisible(true);
            this.dispose();
        });

        manageServices.addActionListener(e -> {
            new ManageServicesPage().setVisible(true);
            this.dispose();
        });

        cardPanel.add(titlePanel, BorderLayout.NORTH);
        cardPanel.add(centerBtnPanel, BorderLayout.CENTER);
        cardPanel.add(bottomPanel, BorderLayout.SOUTH);

        cardShadow.add(cardPanel, BorderLayout.CENTER);
        mainPanel.add(cardShadow, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }
}

package HealthWatch;

import javax.swing.*;
import java.awt.*;

public class CustomerDashboard extends JFrame {
    public CustomerDashboard(String username) {
        setTitle("HealthWatch - Customer Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

       
        JLabel welcomeLabel = new JLabel("Welcome, " + username + " ❣️", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        welcomeLabel.setForeground(new Color(40, 70, 90));

        JPanel welcomePanel = new JPanel();
        welcomePanel.setOpaque(false);
        welcomePanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        welcomePanel.add(welcomeLabel);

        
        JPanel centerBtnPanel = new JPanel();
        centerBtnPanel.setLayout(new BoxLayout(centerBtnPanel, BoxLayout.Y_AXIS));
        centerBtnPanel.setOpaque(false);

        TransparentButton productsBtn = new TransparentButton("Products", "🍭", "View available products");
        TransparentButton aboutBtn = new TransparentButton("About Us", "📖", "Who we are");
        TransparentButton servicesBtn = new TransparentButton("Our Services", "🔧", "Services overview");
        TransparentButton downloadBtn = new TransparentButton("Download App", "📲", "Get our mobile app");

        for (JComponent btn : new JComponent[]{productsBtn, aboutBtn, servicesBtn, downloadBtn}) {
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

        cardPanel.add(welcomePanel, BorderLayout.NORTH);
        cardPanel.add(centerBtnPanel, BorderLayout.CENTER);
        cardPanel.add(bottomPanel, BorderLayout.SOUTH);

        cardShadow.add(cardPanel, BorderLayout.CENTER);
        mainPanel.add(cardShadow, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);

        
        productsBtn.addActionListener(e -> new ProductsPage().setVisible(true));
        aboutBtn.addActionListener(e -> new AboutUsPage().setVisible(true));
        servicesBtn.addActionListener(e -> new ServicesPage().setVisible(true));
        downloadBtn.addActionListener(e -> new DownloadAppPage().setVisible(true));
        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            this.dispose();
        });
    }
}

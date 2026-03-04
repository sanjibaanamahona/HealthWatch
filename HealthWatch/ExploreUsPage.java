package HealthWatch;

import javax.swing.*;
import java.awt.*;

public class ExploreUsPage extends JFrame {

    public ExploreUsPage() {
        setTitle("Explore - Guest Mode");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(230, 240, 236));
        setLayout(new GridBagLayout());  // center the card

        
        JPanel cardPanel = new JPanel() {
            
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(143, 179, 226));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
            }
        };
        cardPanel.setPreferredSize(new Dimension(450, 550)); 
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        
        JLabel title = new JLabel("Welcome Guest", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(40, 70, 90));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(title);
        cardPanel.add(Box.createVerticalStrut(25));

       
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);

        Dimension pillSize = new Dimension(180, 40); 

        TransparentButton productsBtn = new TransparentButton("Products", "⌚", "View smart watches");
        TransparentButton aboutBtn = new TransparentButton("About Us", "🏢", "Learn about us");
        TransparentButton servicesBtn = new TransparentButton("Our Services", "🪺", "Health support");
        TransparentButton downloadBtn = new TransparentButton("Download App", "📲", "Get the app");

        for (JComponent btn : new JComponent[]{productsBtn, aboutBtn, servicesBtn, downloadBtn}) {
            btn.setBackground(new Color(145, 191, 225));
            btn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setMaximumSize(pillSize);
            centerPanel.add(btn);
            centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        cardPanel.add(centerPanel);

        
        JLabel prompt = new JLabel("\uD83D\uDC49 For full access to features & data, please register.", SwingConstants.CENTER);
        prompt.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        prompt.setForeground(Color.WHITE);
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.add(prompt);

        
        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backPanel.setOpaque(false);
        TransparentButton backBtn = new TransparentButton("Back to Home", "🏠", "Go back");
        backBtn.setBackground(new Color(145, 191, 225));
        backBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        backBtn.setPreferredSize(pillSize);
        backBtn.addActionListener(e -> {
            new HomePage().setVisible(true);
            dispose();
        });
        backPanel.add(backBtn);
        cardPanel.add(Box.createVerticalStrut(10));
        cardPanel.add(backPanel);

        
        productsBtn.addActionListener(e -> new ProductsPage(true).setVisible(true));
        aboutBtn.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "\uD83D\uDC49 For full access to About Us details, please register or log in.",
            "Register to Access",
            JOptionPane.INFORMATION_MESSAGE
        ));
        servicesBtn.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "\uD83D\uDC49 To explore all our Services in detail, please register or log in.",
            "Register to Access",
            JOptionPane.INFORMATION_MESSAGE
        ));
        downloadBtn.addActionListener(e -> new DownloadAppPage().setVisible(true));

        add(cardPanel);
    }
}




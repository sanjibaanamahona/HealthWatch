package HealthWatch;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class HomePage extends JFrame {

    public HomePage() {
        setTitle("HealthWatch - Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(230, 240, 236));

        ImageIcon imageIcon = new ImageIcon("C:\\Users\\LENOVO\\Documents\\NE86E9~1\\HEALTH~1\\Images\\NEWAPP~1.JPG");
        Image image = imageIcon.getImage().getScaledInstance(450, 600, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(image));
        imageLabel.setPreferredSize(new Dimension(450, 600));

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        TransparentButton adminBtn = new TransparentButton("Admin", "🛠️", "Manage system as admin");
        adminBtn.setBackground(new Color(167, 199, 231));
        adminBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        JPanel topRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topRightPanel.setOpaque(false);
        topRightPanel.add(adminBtn);
        rightPanel.add(topRightPanel, BorderLayout.NORTH);

        ShadowPanel cardShadow = new ShadowPanel();
        cardShadow.setLayout(new BorderLayout());
        cardShadow.setPreferredSize(new Dimension(400, 460));
        cardShadow.setOpaque(false);

        JPanel cardPanel = new JPanel();
        cardPanel.setBackground(new Color(143, 179, 226));
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Welcome to HealthWatch ⌚");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(40, 70, 90));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel slogan = new JLabel("Stay in Sync, Stay in Control");
        slogan.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        slogan.setForeground(new Color(40, 70, 90));
        slogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        TransparentButton exploreBtn = new TransparentButton("Explore Us", "🍭", "Guest view – browse");
        exploreBtn.setBackground(new Color(167, 199, 231));
        exploreBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        TransparentButton registerBtn = new TransparentButton("Register", "📝", "Create a new account");
        registerBtn.setBackground(new Color(145, 191, 225));
        registerBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        TransparentButton loginBtn = new TransparentButton("Login", "🔐", "Access your account");
        loginBtn.setBackground(new Color(120, 165, 210));
        loginBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        for (JComponent c : new JComponent[]{exploreBtn, registerBtn, loginBtn}) {
            c.setAlignmentX(Component.CENTER_ALIGNMENT);
        }

        cardPanel.add(title);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        cardPanel.add(slogan);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        cardPanel.add(exploreBtn);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        cardPanel.add(registerBtn);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        cardPanel.add(loginBtn);

        cardShadow.add(cardPanel, BorderLayout.CENTER);
        rightPanel.add(cardShadow, BorderLayout.CENTER);

        add(imageLabel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        exploreBtn.addActionListener(e -> {
            new ExploreUsPage().setVisible(true);
            dispose();
        });

        registerBtn.addActionListener(e -> {
            new RegisterPage().setVisible(true);
            dispose();
        });

        loginBtn.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });

        adminBtn.addActionListener(e -> {
            new AdminLoginPage().setVisible(true);
            dispose();
        });
    }

    static class ShadowPanel extends JPanel {
        private static final int SHADOW_SIZE = 12;
        
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int i = 0; i < SHADOW_SIZE; i++) {
                float alpha = (float) (SHADOW_SIZE - i) / (SHADOW_SIZE * SHADOW_SIZE);
                g2.setColor(new Color(0, 0, 0, alpha));
                g2.fillRoundRect(i, i, getWidth() - i * 2, getHeight() - i * 2, 30, 30);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}

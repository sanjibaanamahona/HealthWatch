package HealthWatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AboutUsPage extends JFrame {

    public AboutUsPage() {
        setTitle("📖 About Us - HealthWatch");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(230, 240, 236));
        setLayout(new BorderLayout());

        JLabel headline = new JLabel("About HealthWatch — Your Body Already Knows!", SwingConstants.CENTER);
        headline.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headline.setForeground(new Color(40, 70, 90));
        headline.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(headline, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 40, 40));

        addCard(cardsPanel, "🚀", "Our Mission",
            "Make health monitoring simple & smart.",
            "We design wearables that seamlessly track your vitals & keep you in control.");
        addCard(cardsPanel, "🔮", "Our Vision",
            "AI‑powered alerts & secure doctor sharing.",
            "We aim to predict and prevent health issues before they arise through intelligent insights.");
        addCard(cardsPanel, "👤", "Who We Are",
            "Passionate solo dev building for you.",
            "Founded by a health‑tech enthusiast focused on user‑centric solutions.");
        addCard(cardsPanel, "🌟", "Future",
            "Real doctor support & advanced AI alerts.",
            "AI coaching & SOS alerts already available. Soon: connect to real doctors, improve emergency detection & offer 99% accurate suggestions.");
        addCard(cardsPanel, "🗕️", "How It Works",
            "Download app → Subscribe → Get Smartwatch + Alerts.",
            "Get basic tips from the app. Subscription required. Subscribe to receive your smartwatch. It tracks vitals and gives AI tips + real alerts. Future: 99% accurate insights, emergency warnings, and connect to real doctors.");
        addCard(cardsPanel, "🔊", "What You Get",
            "Tips and alerts according to your body data.",
            "Download the app for basic tips. Subscribe to receive your smartwatch, which detects all body activities. AI generates personalized tips and alerts. Future plans include real doctor support and ultra-accurate health analysis.");

        add(cardsPanel, BorderLayout.CENTER);
    }

    private void addCard(JPanel parent, String emoji, String title, String summary, String detail) {
        JPanel card = new JPanel() {
            
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBackground(new Color(145, 191, 225));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel icon = new JLabel(emoji, SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI", Font.PLAIN, 28));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel summaryLbl = new JLabel(
            "<html><div style='text-align: center; width: 200px;'>" + summary + "</div></html>",
            SwingConstants.CENTER);
        summaryLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        summaryLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryLbl.setForeground(Color.WHITE);
        summaryLbl.setBorder(BorderFactory.createEmptyBorder(0, 10, 5, 10));

        card.add(icon);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(titleLbl);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(summaryLbl);

        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(AboutUsPage.this, detail, title, JOptionPane.INFORMATION_MESSAGE);
            }

            
            public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(120, 165, 210));
                card.repaint();
            }

            
            public void mouseExited(MouseEvent e) {
                card.setBackground(new Color(145, 191, 225));
                card.repaint();
            }
        });

        parent.add(card);
    }

    
    public AboutUsPage(boolean guestMode) {
        this(); 

        if (guestMode) {
            getContentPane().removeAll();

            setLayout(new BorderLayout());
            getContentPane().setBackground(new Color(230, 240, 236));

            JLabel limitedInfo = new JLabel("<html><div style='text-align:center;'>" +
                "Welcome Guest!<br>" +
                "To explore full About Us details, please register or log in.</div></html>", SwingConstants.CENTER);
            limitedInfo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            limitedInfo.setForeground(new Color(40, 70, 90));
            limitedInfo.setBorder(BorderFactory.createEmptyBorder(200, 40, 200, 40));

            add(limitedInfo, BorderLayout.CENTER);

            revalidate();
            repaint();
        }
    }
}

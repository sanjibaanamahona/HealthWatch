package HealthWatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ServicesPage extends JFrame {
    public ServicesPage() {
        setTitle("🔧 Our Services - HealthWatch");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(230, 240, 236));
        setLayout(new BorderLayout());

        JLabel headline = new JLabel("Explore the health monitoring and AI features we offer.", SwingConstants.CENTER);
        headline.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headline.setForeground(new Color(40, 70, 90));
        headline.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(headline, BorderLayout.NORTH);

        JPanel cardsPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 40, 40));

        addCard(cardsPanel, "🧠", "AI Health Insights",
            "Smart tips based on your health habits",
            "Get personalized health insights powered by AI to improve your well-being.");
        addCard(cardsPanel, "❤️‍🔥", "Heart & Stress Alerts",
            "Real-time alerts for irregular heart rate and stress levels",
            "Stay safe with instant notifications about your heart and stress status.");
        addCard(cardsPanel, "🌙", "Sleep Monitoring",
            "Track your sleep patterns and get tips",
            "Understand your sleep quality and receive actionable advice for better rest.");
        addCard(cardsPanel, "👟", "Activity Tracking",
            "Count steps, calories, and movements",
            "Monitor your daily activity to maintain a healthy lifestyle.");
        addCard(cardsPanel, "📡", "Emergency Detection",
            "Automatic alerts during critical events",
            "Our system can send emergency notifications to your contacts if needed.");
        addCard(cardsPanel, "💻", "Access Your Health Data",
            "View your health details anytime on your account",
            "Subscribers get secure online access to all their smartwatch data and insights.");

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
                JOptionPane.showMessageDialog(ServicesPage.this, detail, title, JOptionPane.INFORMATION_MESSAGE);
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

        public ServicesPage(boolean guestMode) {
        this(); // call default constructor

        if (guestMode) {
            getContentPane().removeAll();

            setLayout(new BorderLayout());
            getContentPane().setBackground(new Color(230, 240, 236));

            JLabel limitedInfo = new JLabel("<html><div style='text-align:center;'>" +
                "Welcome Guest!<br>" +
                "To explore full Services details, please register or log in.</div></html>", SwingConstants.CENTER);
            limitedInfo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            limitedInfo.setForeground(new Color(40, 70, 90));
            limitedInfo.setBorder(BorderFactory.createEmptyBorder(200, 40, 200, 40));

            add(limitedInfo, BorderLayout.CENTER);

            revalidate();
            repaint();
        }
    }
}

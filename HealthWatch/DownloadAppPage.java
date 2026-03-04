package HealthWatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class DownloadAppPage extends JFrame {

    public DownloadAppPage() {
        setTitle("📲 Download App - HealthWatch");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(230, 240, 236));
        setLayout(new GridBagLayout()); // To center the card panel

        
        JPanel card = new JPanel() {
            
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(145, 191, 225));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
            }
        };
        card.setPreferredSize(new Dimension(450, 400));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        
        JLabel greeting = new JLabel("📲 Download HealthWatch App Now!", SwingConstants.CENTER);
        greeting.setFont(new Font("Segoe UI", Font.BOLD, 22));
        greeting.setForeground(new Color(40, 70, 90));
        greeting.setAlignmentX(Component.CENTER_ALIGNMENT);

        
        card.add(greeting);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        
        JTextArea info = new JTextArea(
            "\u2022 Monitor heart, stress & sleep in real-time\n" +
            "\u2022 Receive instant alerts & suggestions\n" +
            "\u2022 Access your full health dashboard anywhere\n" +
            "\u2022 Emergency alerts to loved ones"
        );
        info.setEditable(false);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        info.setForeground(Color.WHITE);
        info.setBackground(new Color(145, 191, 225));
        info.setOpaque(false);
        info.setFocusable(false);
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        info.setMaximumSize(new Dimension(400, 200));
        info.setWrapStyleWord(true);
        info.setLineWrap(true);
        info.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        card.add(info);
        card.add(Box.createRigidArea(new Dimension(0, 30)));

        
        TransparentButton downloadBtn = new TransparentButton("Download from Play Store", "⬇️", "Click to open Play Store");
        downloadBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        downloadBtn.setBackground(new Color(145, 191, 225));
        downloadBtn.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        downloadBtn.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new URI("https://play.google.com/store/apps/details?id=com.healthwatch.app"));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Unable to open the link.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        card.add(downloadBtn);

        add(card);
    }
}

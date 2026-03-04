package HealthWatch;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class ForgetPasswordPage extends JFrame {

    private static final String USER_FILE = "users.txt";

    public ForgetPasswordPage() {
        setTitle("Recover Password – HealthWatch");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(new Color(230, 255, 250));
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("🔐 Reset Your Password", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBorder(new EmptyBorder(20, 0, 10, 0));

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(new EmptyBorder(10, 60, 10, 60));

        JTextField emailField = new JTextField();
        emailField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        JPasswordField newPasswordField = new JPasswordField();
        newPasswordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        center.add(new JLabel("Enter your registered email:"));
        center.add(Box.createRigidArea(new Dimension(0, 5)));
        center.add(emailField);
        center.add(Box.createRigidArea(new Dimension(0, 15)));
        center.add(new JLabel("Enter new password:"));
        center.add(Box.createRigidArea(new Dimension(0, 5)));
        center.add(newPasswordField);
        center.add(Box.createRigidArea(new Dimension(0, 20)));

        RoundedButton resetBtn = new RoundedButton("Reset Password");
        resetBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        center.add(resetBtn);

        add(heading, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        resetBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String newPassword = new String(newPasswordField.getPassword()).trim();

            if (email.isEmpty() || newPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both email and new password.");
                return;
            }

            boolean updated = updatePassword(email, newPassword);
            if (updated) {
                JOptionPane.showMessageDialog(this, "✅ Password reset successful.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Email not found.");
            }
        });
    }

    private boolean updatePassword(String email, String newPassword) {
        ArrayList<String> updatedLines = new ArrayList<>();
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3 && parts[1].equalsIgnoreCase(email)) {
                    updatedLines.add(parts[0] + "|" + parts[1] + "|" + newPassword);
                    found = true;
                } else {
                    updatedLines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (found) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(USER_FILE))) {
                for (String updatedLine : updatedLines) {
                    bw.write(updatedLine);
                    bw.newLine();
                }
                return true;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return false;
    }

    static class RoundedButton extends JButton {
        private static final int RADIUS = 22;
        RoundedButton(String text) {
            super(text);
            setFont(new Font("Segoe UI", Font.BOLD, 15));
            setForeground(Color.WHITE);
            setOpaque(false);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setPreferredSize(new Dimension(text.length() * 12 + 40, 44));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
            protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isRollover() ? new Color(95,149,220) : new Color(143,179,226));
            g2.fillRoundRect(0,0,getWidth(),getHeight(),RADIUS,RADIUS);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1,1,getWidth()-2,getHeight()-2,RADIUS,RADIUS);
            super.paintComponent(g2);
            g2.dispose();
        }
            public void paintBorder(Graphics g) { }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ForgetPasswordPage().setVisible(true));
    }
}

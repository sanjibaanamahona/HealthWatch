package HealthWatch;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class RegisteredUsersPage extends JFrame {
    private DefaultTableModel model;
    private final String FILE = UserAuthSystem.USER_FILE;

    public RegisteredUsersPage() {
        setTitle("Registered Users");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230, 240, 236));

        model = new DefaultTableModel(new String[]{"Username", "Email"}, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setGridColor(Color.LIGHT_GRAY);
        table.setShowVerticalLines(false);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);
        loadUsers();

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 240, 236));
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        JTextField userField = new JTextField(10);
        JTextField emailField = new JTextField(12);
        JTextField passField = new JTextField(10);
        JButton addBtn = styledButton("Add ➕");
        JButton deleteBtn = styledButton("Delete ❌");
        JButton saveBtn = styledButton("Save 💾");
        JButton backBtn = styledButton("Back ⬅️");

        bottomPanel.add(new JLabel("User:"));
        bottomPanel.add(userField);
        bottomPanel.add(new JLabel("Email:"));
        bottomPanel.add(emailField);
        bottomPanel.add(new JLabel("Pass:"));
        bottomPanel.add(passField);
        bottomPanel.add(addBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(saveBtn);
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String user = userField.getText().trim();
            String email = emailField.getText().trim();
            String pass = passField.getText().trim();
            if (!user.isEmpty() && !email.isEmpty() && !pass.isEmpty()) {
                try {
                    if (UserAuthSystem.addUser(new UserAuthSystem.User(user, email, pass))) {
                        model.addRow(new String[]{user, email});
                        userField.setText("");
                        emailField.setText("");
                        passField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "User or Email already exists.");
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Failed to add user.");
                }
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
            }
        });

        saveBtn.addActionListener(e -> {
            ArrayList<UserAuthSystem.User> updated = new ArrayList<>();
            for (int i = 0; i < model.getRowCount(); i++) {
                String uname = (String) model.getValueAt(i, 0);
                String email = (String) model.getValueAt(i, 1);
                updated.add(new UserAuthSystem.User(uname, email, "1234"));
            }
            try {
                UserAuthSystem.saveUsers(updated);
                JOptionPane.showMessageDialog(this, "Users saved successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Failed to save users.");
            }
        });

        backBtn.addActionListener(e -> {
            new AdminDashboard().setVisible(true);
            dispose();
        });
    }

    private JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(new Color(145, 191, 225));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void loadUsers() {
        ArrayList<UserAuthSystem.User> users = UserAuthSystem.loadUsers();
        for (UserAuthSystem.User u : users) {
            model.addRow(new String[]{u.getUsername(), u.getEmail()});
        }
    }
}

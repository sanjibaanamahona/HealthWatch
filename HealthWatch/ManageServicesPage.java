package HealthWatch;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ManageServicesPage extends JFrame {
    private DefaultTableModel model;
    private final String FILE = "services.txt";

    public ManageServicesPage() {
        setTitle("Manage Services");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230, 240, 236));

        model = new DefaultTableModel(new String[]{"Service", "Description"}, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setGridColor(Color.LIGHT_GRAY);
        table.setShowVerticalLines(false);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);
        loadData();

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 240, 236));
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));

        JTextField nameField = new JTextField(10);
        JTextField descField = new JTextField(15);
        JButton addBtn = styledButton("Add ➕");
        JButton deleteBtn = styledButton("Delete ❌");
        JButton saveBtn = styledButton("Save 💾");
        JButton backBtn = styledButton("Back ⬅️");

        bottomPanel.add(new JLabel("Name:"));
        bottomPanel.add(nameField);
        bottomPanel.add(new JLabel("Desc:"));
        bottomPanel.add(descField);
        bottomPanel.add(addBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(saveBtn);
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String desc = descField.getText().trim();
            if (!name.isEmpty() && !desc.isEmpty()) {
                model.addRow(new String[]{name, desc});
                nameField.setText("");
                descField.setText("");
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) model.removeRow(row);
        });

        saveBtn.addActionListener(e -> {
            saveData();
            JOptionPane.showMessageDialog(this, "Services saved successfully.");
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

    private void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 2) model.addRow(p);
            }
        } catch (IOException ignored) {}
    }

    private void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(model.getValueAt(i, 0) + "|" + model.getValueAt(i, 1));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save services.");
        }
    }
}

package HealthWatch;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class ManageProductsPage extends JFrame {
    private DefaultTableModel model;
    private final String FILE = "products.txt";

    public ManageProductsPage() {
        setTitle("Manage Products");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230, 240, 236));

        model = new DefaultTableModel(new String[]{"Product", "Price"}, 0);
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
        JTextField priceField = new JTextField(6);
        JButton addBtn = styled("Add ➕");
        JButton delBtn = styled("Delete ❌");
        JButton saveBtn = styled("Save 💾");
        JButton backBtn = styled("Back ⬅️");

        bottomPanel.add(new JLabel("Name:"));
        bottomPanel.add(nameField);
        bottomPanel.add(new JLabel("Price:"));
        bottomPanel.add(priceField);
        bottomPanel.add(addBtn);
        bottomPanel.add(delBtn);
        bottomPanel.add(saveBtn);
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String n = nameField.getText().trim();
            String p = priceField.getText().trim();
            if (!n.isEmpty() && !p.isEmpty()) {
                model.addRow(new String[]{n, p});
                nameField.setText(""); priceField.setText("");
            }
        });

        delBtn.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) model.removeRow(r);
        });

        saveBtn.addActionListener(e -> {
            saveData();
            JOptionPane.showMessageDialog(this, "Products saved.");
        });

        backBtn.addActionListener(e -> {
            new AdminDashboard().setVisible(true);
            dispose();
        });
    }

    private JButton styled(String t) {
        JButton b = new JButton(t);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBackground(new Color(145, 191, 225));
        b.setForeground(Color.BLACK);
        b.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void loadData() {
        File f = new File(FILE);
        try { if (!f.exists()) f.createNewFile(); } catch (IOException ignored) {}
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 2) model.addRow(p);
            }
        } catch (IOException ignored) {}
    }

    private void saveData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (int i = 0; i < model.getRowCount(); i++)
                pw.println(model.getValueAt(i, 0) + "|" + model.getValueAt(i, 1));
        } catch (IOException ignored) {}
    }
}

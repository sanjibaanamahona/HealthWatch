package HealthWatch;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;

public class ProductsPage extends JFrame {
    private JPanel cardsContainer;
    private JComboBox<String> sortDropdown;
    private List<Product> products;
    private boolean guestMode = false;

    public ProductsPage() { this(false); }

    public ProductsPage(boolean guestMode) {
        this.guestMode = guestMode;
        setTitle("⌚ Our Products - HealthWatch");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(230, 240, 236));
        setLayout(new BorderLayout());

        JLabel headline = new JLabel("Explore Our Smart Health Devices", SwingConstants.CENTER);
        headline.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headline.setForeground(new Color(40, 70, 90));
        headline.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(headline, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topPanel.setOpaque(false);
        String[] sortOptions = {"Sort by: Trending", "Sort by: Price ↑", "Sort by: Price ↓"};
        sortDropdown = new JComboBox<>(sortOptions);
        sortDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        topPanel.add(sortDropdown);
        add(topPanel, BorderLayout.BEFORE_FIRST_LINE);

        products = new ArrayList<>(List.of(
                new Product("HealthWatch Pro","🔥 Trending","C:\\Users\\LENOVO\\Documents\\New folder (6)\\HealthWatch\\Images\\Fitbit Alta Goldtone Metal Bracelet ($130) ❤ liked on Polyvore featuring men's fashion, men's jewelry, men's bracelets, gold and fitbit.jpg","AI‑powered health monitor",List.of("Full Heart Monitor","Sleep & Stress Alerts","GPS Enabled"),24999,"Empower your wellness journey."),
                new Product("HealthWatch Lite","⭐ Best Seller","C:\\Users\\LENOVO\\Documents\\New folder (6)\\HealthWatch\\Images\\YoYoFit Egg Pulsera de Actividad Inteligente, Impermeable IP67 Pulsómetros de Muñeca Pulsera Fitness Tracker, Pantalla Táctil a Color Reloj Presion Arterial Podómetros para Hombre Mujer Niños.jpg","Simple, sleek, smart",List.of("Heart & Step Tracker","Long Battery","Health Tips"),12999,"Track your health, simply."),
                new Product("HealthWatch Band","","C:\\Users\\LENOVO\\Documents\\New folder (6)\\HealthWatch\\Images\\28 Fitness Gifts For Your Friend Who Only Wears Black.jpg","Feather‑light wearable",List.of("All‑day Monitor","Emergency SOS","7‑day Battery"),9999,"Light on wrist, heavy on features."),
                new Product("Smart Scale","","C:\\Users\\LENOVO\\Documents\\New folder (6)\\HealthWatch\\Images\\SNOOZEHUB Smartwatch for Men, Wireless Touch Screen Phone Watch and Android Sports Fitness Daily Activity Tracker For Men and Women - Black.jpg","Smart BMI assistant",List.of("Auto Sync","BMI + Weight","App Dashboard"),6999,"Your smart weight companion."),
                new Product("ECG Monitor","","C:\\Users\\LENOVO\\Documents\\New folder (6)\\HealthWatch\\Images\\Boost EBAY Sales!_ How Great Entrepreneurs Can Boost Their EBAY Sales By 200% Using These Tips And Tricks.jpg","Your heart in your hand",List.of("Real‑time ECG","Instant Report","Share with Doctor"),19999,"Peace of mind in your palm.")
        ));
        syncWithFile();

        cardsContainer = new JPanel();
        cardsContainer.setLayout(new BoxLayout(cardsContainer, BoxLayout.Y_AXIS));
        cardsContainer.setOpaque(false);
        loadProductCards();

        JScrollPane scrollPane = new JScrollPane(cardsContainer);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        sortDropdown.addActionListener(e -> {
            switch ((String) sortDropdown.getSelectedItem()) {
                case "Sort by: Price ↑" -> products.sort(Comparator.comparingInt(p -> p.price));
                case "Sort by: Price ↓" -> products.sort((p1, p2) -> p2.price - p1.price);
                case "Sort by: Trending" -> products.sort((p1, p2) -> p2.badge.length() - p1.badge.length());
            }
            loadProductCards();
        });
    }

    private void syncWithFile() {
        File f = new File("products.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\\|");
                if (p.length == 2) {
                    String name = p[0].trim();
                    int price;
                    try { price = Integer.parseInt(p[1].trim()); } catch (NumberFormatException ex) { continue; }
                    Optional<Product> existing = products.stream().filter(prod -> prod.title.equalsIgnoreCase(name)).findFirst();
                    if (existing.isPresent()) existing.get().price = price;
                    else products.add(new Product(name,"","","",List.of(),price,""));
                }
            }
        } catch (IOException ignored) {}
    }

    private void loadProductCards() {
        cardsContainer.removeAll();
        for (Product product : products) {
            JPanel outerCard = new JPanel();
            outerCard.setBackground(new Color(184, 223, 249));
            outerCard.setLayout(new GridBagLayout());
            outerCard.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
            outerCard.setMaximumSize(new Dimension(800, 300));
            outerCard.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel innerCard = new JPanel() {
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(255, 255, 255, 80));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            innerCard.setOpaque(false);
            innerCard.setLayout(new BoxLayout(innerCard, BoxLayout.Y_AXIS));
            innerCard.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            innerCard.setMaximumSize(new Dimension(400, 260));

            if (!product.badge.isEmpty()) {
                JLabel badge = new JLabel(product.badge);
                badge.setFont(new Font("Segoe UI", Font.BOLD, 12));
                badge.setForeground(new Color(255, 80, 80));
                badge.setAlignmentX(Component.CENTER_ALIGNMENT);
                innerCard.add(badge);
            }

            JLabel imageLabel = new JLabel();
            try {
                ImageIcon icon = new ImageIcon(product.imagePath);
                Image img = icon.getImage().getScaledInstance(160, 110, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(img));
            } catch (Exception ex) { imageLabel.setText("Image"); imageLabel.setHorizontalAlignment(SwingConstants.CENTER); }
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            innerCard.add(imageLabel);

            JLabel titleLabel = new JLabel(product.title);
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            innerCard.add(titleLabel);

            JLabel subtitleLabel = new JLabel(product.subtitle);
            subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            subtitleLabel.setForeground(new Color(60, 60, 60));
            subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            innerCard.add(subtitleLabel);

            JTextArea featureList = new JTextArea("• " + String.join("\n• ", product.features));
            featureList.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            featureList.setOpaque(false);
            featureList.setEditable(false);
            featureList.setFocusable(false);
            featureList.setAlignmentX(Component.CENTER_ALIGNMENT);
            innerCard.add(Box.createRigidArea(new Dimension(0, 5)));
            innerCard.add(featureList);

            JLabel priceLabel = new JLabel(guestMode ? "🔒 Register or Login to view price" : "৳" + product.price);
            priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
            priceLabel.setForeground(guestMode ? Color.RED : new Color(0, 120, 80));
            priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            innerCard.add(Box.createRigidArea(new Dimension(0, 4)));
            innerCard.add(priceLabel);

            JLabel taglineLabel = new JLabel("<html><i>" + product.tagline + "</i></html>");
            taglineLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            taglineLabel.setForeground(new Color(80, 80, 80));
            taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            innerCard.add(taglineLabel);

            outerCard.add(innerCard);
            cardsContainer.add(outerCard);
        }
        cardsContainer.revalidate();
        cardsContainer.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductsPage(false).setVisible(true));
    }

    static class Product {
        String title, badge, imagePath, subtitle, tagline;
        List<String> features; int price;
        Product(String t,String b,String i,String s,List<String> f,int p,String tag){title=t;badge=b;imagePath=i;subtitle=s;features=f;price=p;tagline=tag;}
    }
}

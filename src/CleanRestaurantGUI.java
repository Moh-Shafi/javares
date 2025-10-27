import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Clean Restaurant Management System
 * Minimalist design with consistent colors and clean layout
 * Focus on usability and visual harmony
 */
public class CleanRestaurantGUI extends JFrame {
    private Restaurant restaurant;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    // Modern gradient color palette with vibrant colors
    private static final Color GRADIENT_START = new Color(99, 102, 241);     // Indigo
    private static final Color GRADIENT_END = new Color(168, 85, 247);       // Purple
    private static final Color PRIMARY_BLUE = new Color(59, 130, 246);       // Modern Blue
    private static final Color PRIMARY_DARK = new Color(37, 99, 235);        // Darker Blue
    private static final Color SUCCESS_GREEN = new Color(16, 185, 129);      // Emerald Green
    private static final Color WARNING_ORANGE = new Color(251, 146, 60);     // Modern Orange
    private static final Color ACCENT_PINK = new Color(236, 72, 153);        // Pink Accent
    private static final Color ACCENT_CYAN = new Color(6, 182, 212);         // Cyan Accent
    private static final Color NEUTRAL_GRAY = new Color(107, 114, 128);      // Neutral Gray
    private static final Color BACKGROUND_DARK = new Color(17, 24, 39);      // Dark Background
    private static final Color BACKGROUND_CARD = new Color(31, 41, 55);      // Card Background
    private static final Color BACKGROUND_WHITE = Color.WHITE;                // Pure White
    private static final Color TEXT_PRIMARY = new Color(243, 244, 246);      // Light Text
    private static final Color TEXT_SECONDARY = new Color(156, 163, 175);    // Gray Text
    private static final Color BORDER_LIGHT = new Color(55, 65, 81);         // Border Color
    
    public CleanRestaurantGUI() {
        this.restaurant = new Restaurant(
            "Delicious Restaurant", 
            "Valiasr Street, Tehran", 
            "021-12345678"
        );
        
        initializeCleanApp();
    }
    
    private void initializeCleanApp() {
        setTitle("Restaurant Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Modern dark background
        getContentPane().setBackground(BACKGROUND_DARK);
        
        // Initialize modern components with gradient background
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, BACKGROUND_DARK, w, h, new Color(31, 41, 55));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setOpaque(false);
        
        // Create clean pages
        createCleanDashboard();
        createCleanMenuPage();
        createCleanOrderPage();
        createCleanAnalyticsPage();
        
        add(mainPanel);
        
        // Show dashboard
        cardLayout.show(mainPanel, "dashboard");
    }
    
    private void createCleanDashboard() {
        JPanel dashboard = new JPanel(new BorderLayout());
        dashboard.setOpaque(false);
        
        // Clean header
        JPanel header = createCleanHeader("Dashboard", "Restaurant Management Overview");
        dashboard.add(header, BorderLayout.NORTH);
        
        // Main content with modern spacing
        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(40, 40, 40, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        
        // Clean stats section
        JPanel statsSection = createCleanStatsSection();
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        content.add(statsSection, gbc);
        
        // Clean actions section
        JPanel actionsSection = createCleanActionsSection();
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        content.add(actionsSection, gbc);
        
        dashboard.add(content, BorderLayout.CENTER);
        mainPanel.add(dashboard, "dashboard");
    }
    
    private JPanel createCleanStatsSection() {
        JPanel section = new JPanel(new GridLayout(1, 4, 20, 0));
        section.setOpaque(false);
        
        // Calculate stats
        List<Order> orders = restaurant.getOrders();
        double totalSales = orders.stream().mapToDouble(Order::calculateTotal).sum();
        int totalOrders = orders.size();
        double averageOrder = totalOrders > 0 ? totalSales / totalOrders : 0;
        int menuItems = restaurant.getMenu().size();
        
        section.add(createCleanStatCard("Total Revenue", String.format("$%.2f", totalSales), PRIMARY_BLUE));
        section.add(createCleanStatCard("Total Orders", String.valueOf(totalOrders), SUCCESS_GREEN));
        section.add(createCleanStatCard("Average Order", String.format("$%.2f", averageOrder), WARNING_ORANGE));
        section.add(createCleanStatCard("Menu Items", String.valueOf(menuItems), NEUTRAL_GRAY));
        
        return section;
    }
    
    private JPanel createCleanStatCard(String title, String value, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Glassmorphism effect
                g2d.setColor(new Color(31, 41, 55, 200));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                // Gradient border
                GradientPaint gp = new GradientPaint(0, 0, accentColor, getWidth(), getHeight(), accentColor.brighter());
                g2d.setPaint(gp);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 20, 20);
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(30, 30, 30, 30));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleLabel.setForeground(TEXT_SECONDARY);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(accentColor);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createCleanActionsSection() {
        JPanel section = new JPanel(new GridLayout(2, 2, 20, 20));
        section.setOpaque(false);
        
        section.add(createCleanActionCard("Menu Management", "Manage restaurant menu items", 
            PRIMARY_BLUE, e -> cardLayout.show(mainPanel, "menu")));
        section.add(createCleanActionCard("Order Processing", "Create and manage orders", 
            SUCCESS_GREEN, e -> cardLayout.show(mainPanel, "order")));
        section.add(createCleanActionCard("Analytics", "View sales reports", 
            WARNING_ORANGE, e -> cardLayout.show(mainPanel, "analytics")));
        section.add(createCleanActionCard("Settings", "System configuration", 
            NEUTRAL_GRAY, e -> showCleanSettings()));
        
        return section;
    }
    
    private JPanel createCleanActionCard(String title, String description, Color accentColor, ActionListener action) {
        JPanel card = new JPanel(new BorderLayout()) {
            private boolean isHovered = false;
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Glassmorphism with gradient
                GradientPaint gp = new GradientPaint(0, 0, new Color(31, 41, 55, isHovered ? 230 : 200), 
                                                      getWidth(), getHeight(), new Color(55, 65, 81, isHovered ? 230 : 200));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                // Glowing border on hover
                if (isHovered) {
                    g2d.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 150));
                    g2d.setStroke(new BasicStroke(3));
                    g2d.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 20, 20);
                }
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(30, 30, 30, 30));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Inter", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Inter", Font.PLAIN, 14));
        descLabel.setForeground(TEXT_SECONDARY);
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Clean accent line
        JPanel accentLine = new JPanel();
        accentLine.setBackground(accentColor);
        accentLine.setPreferredSize(new Dimension(0, 4));
        
        card.add(accentLine, BorderLayout.NORTH);
        card.add(titleLabel, BorderLayout.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        // Modern hover effect with animation
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                try {
                    java.lang.reflect.Field field = card.getClass().getDeclaredField("isHovered");
                    field.setAccessible(true);
                    field.setBoolean(card, true);
                } catch (Exception e) {}
                card.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                try {
                    java.lang.reflect.Field field = card.getClass().getDeclaredField("isHovered");
                    field.setAccessible(true);
                    field.setBoolean(card, false);
                } catch (Exception e) {}
                card.repaint();
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                action.actionPerformed(new ActionEvent(card, ActionEvent.ACTION_PERFORMED, "click"));
            }
        });
        
        return card;
    }
    
    private void createCleanMenuPage() {
        JPanel menuPage = new JPanel(new BorderLayout());
        menuPage.setOpaque(false);
        
        // Clean header
        JPanel header = createCleanHeader("Menu Management", "Manage restaurant menu items");
        menuPage.add(header, BorderLayout.NORTH);
        
        // Content with modern styling
        JPanel content = new JPanel(new BorderLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Clean menu table
        JTable menuTable = createCleanMenuTable();
        JScrollPane scrollPane = new JScrollPane(menuTable);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        
        content.add(scrollPane, BorderLayout.CENTER);
        
        // Modern action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        
        JButton addButton = createCleanButton("Add Item", PRIMARY_BLUE);
        JButton editButton = createCleanButton("Edit Item", SUCCESS_GREEN);
        JButton deleteButton = createCleanButton("Delete Item", WARNING_ORANGE);
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        
        content.add(buttonPanel, BorderLayout.SOUTH);
        
        menuPage.add(content, BorderLayout.CENTER);
        mainPanel.add(menuPage, "menu");
    }
    
    private JTable createCleanMenuTable() {
        String[] columns = {"ID", "Name", "Category", "Price", "Description", "Status"};
        Object[][] data = new Object[restaurant.getMenu().size()][6];
        
        List<MenuItem> menuItems = restaurant.getMenu();
        for (int i = 0; i < menuItems.size(); i++) {
            MenuItem item = menuItems.get(i);
            data[i][0] = i + 1;
            data[i][1] = item.getName();
            data[i][2] = item.getCategory();
            data[i][3] = String.format("$%.2f", item.getPrice());
            data[i][4] = item.getDescription();
            data[i][5] = item.isAvailable() ? "Available" : "Unavailable";
        }
        
        JTable table = new JTable(data, columns);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(50);
        table.setSelectionBackground(new Color(59, 130, 246, 50));
        table.setGridColor(BORDER_LIGHT);
        table.setBackground(new Color(31, 41, 55, 200));
        table.setForeground(TEXT_PRIMARY);
        
        // Modern header styling
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(55, 65, 81));
        table.getTableHeader().setForeground(TEXT_PRIMARY);
        table.getTableHeader().setBorder(new LineBorder(BORDER_LIGHT, 1));
        
        return table;
    }
    
    private void createCleanOrderPage() {
        JPanel orderPage = new JPanel(new BorderLayout());
        orderPage.setOpaque(false);
        
        // Clean header
        JPanel header = createCleanHeader("Order Processing", "Create and manage customer orders");
        orderPage.add(header, BorderLayout.NORTH);
        
        // Modern two-panel layout
        JPanel content = new JPanel(new GridLayout(1, 2, 20, 0));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Left panel - Menu selection
        JPanel menuPanel = createCleanOrderMenuPanel();
        content.add(menuPanel);
        
        // Right panel - Order details
        JPanel orderPanel = createCleanOrderDetailsPanel();
        content.add(orderPanel);
        
        orderPage.add(content, BorderLayout.CENTER);
        mainPanel.add(orderPage, "order");
    }
    
    private JPanel createCleanOrderMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(31, 41, 55, 200));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel title = new JLabel("Select Menu Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_PRIMARY);
        panel.add(title, BorderLayout.NORTH);
        
        JList<MenuItem> menuList = new JList<>(restaurant.getMenu().toArray(new MenuItem[0]));
        menuList.setCellRenderer(new CleanMenuItemRenderer());
        menuList.setBackground(new Color(31, 41, 55, 150));
        menuList.setForeground(TEXT_PRIMARY);
        menuList.setSelectionBackground(new Color(59, 130, 246, 100));
        
        JScrollPane scrollPane = new JScrollPane(menuList);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCleanOrderDetailsPanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(31, 41, 55, 200));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel title = new JLabel("Order Details");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT_PRIMARY);
        panel.add(title, BorderLayout.NORTH);
        
        JPanel detailsPanel = new JPanel(new GridBagLayout());
        detailsPanel.setOpaque(false);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Clean form fields
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setFont(new Font("Inter", Font.PLAIN, 14));
        nameLabel.setForeground(TEXT_SECONDARY);
        detailsPanel.add(nameLabel, gbc);
        
        gbc.gridx = 1;
        JTextField nameField = createCleanTextField();
        detailsPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(new Font("Inter", Font.PLAIN, 14));
        phoneLabel.setForeground(TEXT_SECONDARY);
        detailsPanel.add(phoneLabel, gbc);
        
        gbc.gridx = 1;
        JTextField phoneField = createCleanTextField();
        detailsPanel.add(phoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel totalLabel = new JLabel("Order Total:");
        totalLabel.setFont(new Font("Inter", Font.PLAIN, 14));
        totalLabel.setForeground(TEXT_SECONDARY);
        detailsPanel.add(totalLabel, gbc);
        
        gbc.gridx = 1;
        JLabel totalValueLabel = new JLabel("$0.00");
        totalValueLabel.setFont(new Font("Inter", Font.BOLD, 20));
        totalValueLabel.setForeground(SUCCESS_GREEN);
        detailsPanel.add(totalValueLabel, gbc);
        
        panel.add(detailsPanel, BorderLayout.CENTER);
        
        // Modern action buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        
        JButton processButton = createCleanButton("Process Order", SUCCESS_GREEN);
        JButton clearButton = createCleanButton("Clear Order", WARNING_ORANGE);
        
        buttonPanel.add(clearButton);
        buttonPanel.add(processButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JTextField createCleanTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(new Color(55, 65, 81));
        field.setForeground(TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(BORDER_LIGHT, 1),
            new EmptyBorder(8, 12, 8, 12)
        ));
        field.setCaretColor(TEXT_PRIMARY);
        return field;
    }
    
    private void createCleanAnalyticsPage() {
        JPanel analyticsPage = new JPanel(new BorderLayout());
        analyticsPage.setOpaque(false);
        
        // Clean header
        JPanel header = createCleanHeader("Analytics", "View detailed sales reports and analytics");
        analyticsPage.add(header, BorderLayout.NORTH);
        
        // Modern analytics grid
        JPanel content = new JPanel(new GridLayout(2, 2, 20, 20));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        content.add(createCleanAnalyticsCard("Daily Sales", "View today's sales performance", PRIMARY_BLUE));
        content.add(createCleanAnalyticsCard("Weekly Summary", "View weekly sales trends", SUCCESS_GREEN));
        content.add(createCleanAnalyticsCard("Monthly Analysis", "View monthly performance", WARNING_ORANGE));
        content.add(createCleanAnalyticsCard("Customer Insights", "View customer behavior", NEUTRAL_GRAY));
        
        analyticsPage.add(content, BorderLayout.CENTER);
        mainPanel.add(analyticsPage, "analytics");
    }
    
    private JPanel createCleanAnalyticsCard(String title, String description, Color accentColor) {
        JPanel card = new JPanel(new BorderLayout()) {
            private boolean isHovered = false;
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(31, 41, 55, isHovered ? 230 : 200), 
                                                      getWidth(), getHeight(), new Color(55, 65, 81, isHovered ? 230 : 200));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                if (isHovered) {
                    g2d.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 150));
                    g2d.setStroke(new BasicStroke(3));
                    g2d.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 20, 20);
                }
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(40, 40, 40, 40));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        descLabel.setForeground(TEXT_SECONDARY);
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Modern gradient accent line
        JPanel accentLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, accentColor, getWidth(), 0, accentColor.brighter());
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        accentLine.setOpaque(false);
        accentLine.setPreferredSize(new Dimension(0, 4));
        
        card.add(accentLine, BorderLayout.NORTH);
        card.add(titleLabel, BorderLayout.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        // Modern hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                try {
                    java.lang.reflect.Field field = card.getClass().getDeclaredField("isHovered");
                    field.setAccessible(true);
                    field.setBoolean(card, true);
                } catch (Exception e) {}
                card.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                try {
                    java.lang.reflect.Field field = card.getClass().getDeclaredField("isHovered");
                    field.setAccessible(true);
                    field.setBoolean(card, false);
                } catch (Exception e) {}
                card.repaint();
            }
        });
        
        return card;
    }
    
    private JPanel createCleanHeader(String title, String subtitle) {
        JPanel header = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(31, 41, 55, 220), 
                                                      getWidth(), 0, new Color(55, 65, 81, 220));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // دکمه Back با دیزاین بهتر و فاصله مناسب
        JButton backButton = createModernBackButton();
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "dashboard"));
        
        // پنل wrapper برای اضافه کردن فاصله
        JPanel backButtonWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        backButtonWrapper.setOpaque(false);
        backButtonWrapper.add(backButton);
        backButtonWrapper.setBorder(new EmptyBorder(0, 0, 0, 30)); // فاصله 30 پیکسل از راست
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        header.add(backButtonWrapper, BorderLayout.WEST);
        header.add(titlePanel, BorderLayout.CENTER);
        
        return header;
    }
    
    private JButton createModernBackButton() {
        JButton button = new JButton("← Back") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // افکت گلو در حالت hover
                if (getModel().isRollover()) {
                    // سایه درخشان
                    g2d.setColor(new Color(59, 130, 246, 50));
                    g2d.fillRoundRect(-2, -2, getWidth()+4, getHeight()+4, 14, 14);
                }
                
                // پس‌زمینه با گرادیانت
                if (getModel().isPressed()) {
                    g2d.setColor(new Color(37, 99, 235));
                } else if (getModel().isRollover()) {
                    GradientPaint gp = new GradientPaint(0, 0, new Color(59, 130, 246), 
                                                          getWidth(), getHeight(), new Color(37, 99, 235));
                    g2d.setPaint(gp);
                } else {
                    GradientPaint gp = new GradientPaint(0, 0, new Color(55, 65, 81), 
                                                          getWidth(), getHeight(), new Color(75, 85, 99));
                    g2d.setPaint(gp);
                }
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                // Border رنگی در حالت hover
                if (getModel().isRollover()) {
                    g2d.setColor(new Color(59, 130, 246));
                    g2d.setStroke(new BasicStroke(2));
                    g2d.drawRoundRect(1, 1, getWidth()-3, getHeight()-3, 12, 12);
                }
                
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
        
        return button;
    }
    
    private JButton createCleanButton(String text, Color backgroundColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2d.setColor(backgroundColor.darker().darker());
                } else if (getModel().isRollover()) {
                    GradientPaint gp = new GradientPaint(0, 0, backgroundColor.brighter(), 
                                                          getWidth(), getHeight(), backgroundColor);
                    g2d.setPaint(gp);
                } else {
                    GradientPaint gp = new GradientPaint(0, 0, backgroundColor, 
                                                          getWidth(), getHeight(), backgroundColor.darker());
                    g2d.setPaint(gp);
                }
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(12, 24, 12, 24));
        
        return button;
    }
    
    private void showCleanSettings() {
        JOptionPane.showMessageDialog(this, 
            "Settings Panel\n\nThis feature will be implemented with:\n• Clean Theme Options\n• User Preferences\n• System Configuration\n• Export Settings", 
            "Settings", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Modern renderer for menu items
    private class CleanMenuItemRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            
            if (value instanceof MenuItem) {
                MenuItem item = (MenuItem) value;
                setText(String.format("%s - $%.2f (%s)", item.getName(), item.getPrice(), item.getCategory()));
                setFont(new Font("Segoe UI", Font.PLAIN, 14));
                setForeground(TEXT_PRIMARY);
                setBackground(isSelected ? new Color(59, 130, 246, 100) : new Color(31, 41, 55, 150));
                setBorder(new EmptyBorder(10, 15, 10, 15));
            }
            
            return this;
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CleanRestaurantGUI().setVisible(true);
        });
    }
}

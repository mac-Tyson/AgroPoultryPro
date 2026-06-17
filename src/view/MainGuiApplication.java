package view;

import database.UserDAO;
import database.FeedInventoryDAO;
import model.FeedAsset;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainGuiApplication extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainContainer = new JPanel(cardLayout);

    // DAO Objects
    private UserDAO userDAO = new UserDAO();
    private FeedInventoryDAO feedDAO = new FeedInventoryDAO();

    // Selected Row Variable for Update/Delete operations
    private int selectedFeedId = -1;

    public MainGuiApplication() {
        setTitle("Precision Agribusiness & Poultry Farm Lifecycle Planner");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Build panels
        buildLoginPanel();
        buildDashboardPanel();

        add(mainContainer);
        cardLayout.show(mainContainer, "LoginView");
    }

    private void buildLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(43, 43, 43));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLbl = new JLabel("SYSTEM AUTHENTICATION LOGIN", JLabel.CENTER);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 18));
        titleLbl.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLbl, gbc);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setForeground(Color.WHITE);
        gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(userLbl, gbc);

        JTextField userTxt = new JTextField(15);
        gbc.gridx = 1;
        panel.add(userTxt, gbc);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(passLbl, gbc);

        JPasswordField passTxt = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(passTxt, gbc);

        JButton loginBtn = new JButton("Login");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> {
            String user = userTxt.getText().trim();
            String pass = new String(passTxt.getPassword()).trim();

            // MANDATORY REQUIREMENT: Input Validation Rule
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Validation Error: Input text fields cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // FIXED: Safely processing your specific User object return structure
            User authenticatedUser = userDAO.authenticateUser(user, pass);
            if (authenticatedUser != null) {
                cardLayout.show(mainContainer, "DashboardView");
            } else {
                JOptionPane.showMessageDialog(this, "Access Denied: Invalid System Credentials.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        mainContainer.add(panel, "LoginView");
    }

    private void buildDashboardPanel() {
        JPanel dashboardPanel = new JPanel(new BorderLayout());

        // Header Panel layout
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(28, 54, 32));
        JLabel headerTitle = new JLabel("  PRECISION POULTRY STOCK LIFECYCLE MANAGER", JLabel.LEFT);
        headerTitle.setFont(new Font("Arial", Font.BOLD, 16));
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setPreferredSize(new Dimension(450, 45));
        headerPanel.add(headerTitle, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        headerPanel.add(logoutBtn, BorderLayout.EAST);

        // Central CRUD Workspace Split Setup
        JPanel workspace = new JPanel(new GridLayout(1, 2, 10, 10));
        workspace.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form Component Inputs (Left Side Layout)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Manage Item Form Records"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0;
        formPanel.add(new JLabel("Feed Name:"), c);
        JTextField nameTxt = new JTextField();
        c.gridx = 1;
        formPanel.add(nameTxt, c);

        c.gridx = 0; c.gridy = 1;
        formPanel.add(new JLabel("Stock Quantity:"), c);
        JTextField qtyTxt = new JTextField();
        c.gridx = 1;
        formPanel.add(qtyTxt, c);

        c.gridx = 0; c.gridy = 2;
        formPanel.add(new JLabel("Measurement Unit:"), c);
        JTextField unitTxt = new JTextField();
        c.gridx = 1;
        formPanel.add(unitTxt, c);

        // Grid Actions Controls
        JPanel actionsGrid = new JPanel(new GridLayout(2, 2, 5, 5));
        JButton addBtn = new JButton("Create (Add)");
        JButton updateBtn = new JButton("Update (Edit)");
        JButton deleteBtn = new JButton("Delete (Remove)");
        JButton clearBtn = new JButton("Clear Input Fields");
        actionsGrid.add(addBtn); actionsGrid.add(updateBtn);
        actionsGrid.add(deleteBtn); actionsGrid.add(clearBtn);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 2;
        formPanel.add(actionsGrid, c);
        workspace.add(formPanel);

        // Table Grid Repository Display (Right Side Layout)
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Live Database Grid Repository"));

        // MANDATORY REQUIREMENT: Interactive Search Bar Panel Component
        JPanel searchBarPanel = new JPanel(new BorderLayout(5, 5));
        searchBarPanel.add(new JLabel("Search Feed Name: "), BorderLayout.WEST);
        JTextField searchTxt = new JTextField();
        searchBarPanel.add(searchTxt, BorderLayout.CENTER);
        JButton searchBtn = new JButton("Search");
        searchBarPanel.add(searchBtn, BorderLayout.EAST);
        tablePanel.add(searchBarPanel, BorderLayout.NORTH);

        DefaultTableModel tableModel = new DefaultTableModel(new String[]{"ID", "Feed Name", "Quantity", "Unit"}, 0);
        JTable dataTable = new JTable(tableModel);
        tablePanel.add(new JScrollPane(dataTable), BorderLayout.CENTER);
        workspace.add(tablePanel);

        dashboardPanel.add(headerPanel, BorderLayout.NORTH);
        dashboardPanel.add(workspace, BorderLayout.CENTER);

        // UI Refresh Sync Lambda Strategy
        Runnable refreshTableData = () -> {
            tableModel.setRowCount(0);
            String searchFilter = searchTxt.getText().trim();
            List<FeedAsset> feeds = feedDAO.getAllOrSearchFeed(searchFilter);
            for (FeedAsset f : feeds) {
                tableModel.addRow(new Object[]{f.getId(), f.getName(), f.getQuantity(), f.getUnit()});
            }
            selectedFeedId = -1;
            nameTxt.setText(""); qtyTxt.setText(""); unitTxt.setText("");
        };

        // Event Triggers
        searchBtn.addActionListener(e -> refreshTableData.run());

        dataTable.getSelectionModel().addListSelectionListener(e -> {
            int row = dataTable.getSelectedRow();
            if (row != -1) {
                selectedFeedId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                nameTxt.setText(tableModel.getValueAt(row, 1).toString());
                qtyTxt.setText(tableModel.getValueAt(row, 2).toString());
                unitTxt.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        // MANDATORY REQUIREMENT: CRUD - Create operation with validation
        addBtn.addActionListener(e -> {
            String name = nameTxt.getText().trim();
            String qtyStr = qtyTxt.getText().trim();
            String unit = unitTxt.getText().trim();

            if (name.isEmpty() || qtyStr.isEmpty() || unit.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Validation Warning: Fields cannot be blank!", "Input error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                double qty = Double.parseDouble(qtyStr);
                if (feedDAO.addFeed(name, qty, unit)) {
                    JOptionPane.showMessageDialog(this, "Record successfully added into the database.");
                    refreshTableData.run();
                }
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Validation Error: Quantity must be a proper numeric decimal format!", "Data Type Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // MANDATORY REQUIREMENT: CRUD - Update operation with Exception Handling
        updateBtn.addActionListener(e -> {
            if (selectedFeedId == -1) {
                JOptionPane.showMessageDialog(this, "Please select an item row from the table view grid to update.", "Selection Missing", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                String name = nameTxt.getText().trim();
                double qty = Double.parseDouble(qtyTxt.getText().trim());
                String unit = unitTxt.getText().trim();

                if (feedDAO.updateFeed(selectedFeedId, name, qty, unit)) {
                    JOptionPane.showMessageDialog(this, "Record row updated successfully.");
                    refreshTableData.run();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Exception caught during update execution: Check number formatting values.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // MANDATORY REQUIREMENT: CRUD - Delete operation
        deleteBtn.addActionListener(e -> {
            if (selectedFeedId == -1) {
                JOptionPane.showMessageDialog(this, "Please select an item row from the table view grid to delete.", "Selection Missing", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to permanently delete this row record?", "Confirm delete", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                if (feedDAO.deleteFeed(selectedFeedId)) {
                    JOptionPane.showMessageDialog(this, "Record row removed successfully.");
                    refreshTableData.run();
                }
            }
        });

        clearBtn.addActionListener(e -> {
            dataTable.clearSelection();
            selectedFeedId = -1;
            nameTxt.setText(""); qtyTxt.setText(""); unitTxt.setText("");
        });

        mainContainer.add(dashboardPanel, "DashboardView");
        logoutBtn.addActionListener(e -> cardLayout.show(mainContainer, "LoginView"));

        // Populate initial data grid display items
        refreshTableData.run();
    }
}
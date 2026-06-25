package Project;

import javax.swing.*;
import java.awt.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDashboard extends JFrame {
    private JTextArea userArea;
    private JTextField usernameField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;

    // Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/exp15";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "372063352";

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeUI();
        loadUsers(); // Load users on startup
        setVisible(true);
    }

    // Initialize the UI components
    private void initializeUI() {
        userArea = new JTextArea(15, 50);
        usernameField = new JTextField(15);
        nameField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);

        // Set font for text area
        userArea.setFont(new Font("Arial", Font.PLAIN, 14));
        userArea.setBackground(new Color(240, 240, 240)); // Light gray background for text area
        userArea.setEditable(false);

        // Create buttons and add action listeners
        JButton refreshButton = createButton("Refresh Users", e -> loadUsers());
        JButton deleteButton = createButton("Delete User", e -> deleteUser());
        JButton updateButton = createButton("Update User", e -> updateUser());
        JButton logoutButton = createButton("Logout", e -> logout());

        // Layout configuration
        setLayout(new BorderLayout());
        add(new JScrollPane(userArea), BorderLayout.CENTER);
        add(createUserInputPanel(), BorderLayout.NORTH);
        add(createButtonPanel(refreshButton, deleteButton, updateButton, logoutButton), BorderLayout.SOUTH);
    }

    // Create button with common properties
    private JButton createButton(String text, java.awt.event.ActionListener actionListener) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Set font for buttons
        button.setBackground(new Color(70, 130, 180)); // Steel blue background
        button.setForeground(Color.WHITE); // White text
        button.addActionListener(actionListener);
        return button;
    }

    // Create user input panel
    private JPanel createUserInputPanel() {
        JPanel userInputPanel = new JPanel(new GridLayout(5, 2));
        userInputPanel.setBackground(new Color(220, 220, 220)); // Light gray background for the input panel
        userInputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding around the panel

        // Set labels with custom font
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Arial", Font.BOLD, 14));

        userInputPanel.add(usernameLabel);
        userInputPanel.add(usernameField);
        userInputPanel.add(nameLabel);
        userInputPanel.add(nameField);
        userInputPanel.add(emailLabel);
        userInputPanel.add(emailField);
        userInputPanel.add(phoneLabel);
        userInputPanel.add(phoneField);

        return userInputPanel;
    }

    // Create button panel
    private JPanel createButtonPanel(JButton... buttons) {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240)); // Light gray background for button panel
        for (JButton button : buttons) {
            buttonPanel.add(button);
        }
        return buttonPanel;
    }

    // Load users from the database
    private void loadUsers() {
        String sql = "SELECT username, name, email, phone FROM users";
        StringBuilder usersList = new StringBuilder();

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                usersList.append(String.format("Username: %s, Name: %s, Email: %s, Phone: %s%n",
                        rs.getString("username"), rs.getString("name"), rs.getString("email"), rs.getString("phone")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        userArea.setText(usersList.toString());
    }

    // Delete a user
    private void deleteUser() {
        String username = JOptionPane.showInputDialog(this, "Enter username to delete:");

        if (username != null && !username.trim().isEmpty()) {
            String sql = "DELETE FROM users WHERE username = ?";
            executeUpdate(sql, username, "User deleted successfully.", "User not found.");
        }
    }

    // Update a user
    private void updateUser() {
        String username = usernameField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username is required to update user.");
            return;
        }

        String sql = "UPDATE users SET name = ?, email = ?, phone = ? WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, username);

            int rowsAffected = pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, rowsAffected > 0 ? "User updated successfully." : "User not found.");
            loadUsers(); // Refresh the user list
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Common method for executing update queries
    private void executeUpdate(String sql, String username, String successMessage, String failureMessage) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            int rowsAffected = pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, rowsAffected > 0 ? successMessage : failureMessage);
            loadUsers(); // Refresh the user list
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Logout method
    private void logout() {
        dispose(); // Close the admin dashboard
        new AdminLogin(); // Open the admin login window
    }

}

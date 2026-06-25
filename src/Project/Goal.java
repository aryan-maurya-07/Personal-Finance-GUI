package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;

public class Goal extends JFrame {
    private String username;
    private JTextField goalField;
    private JButton saveButton;
    private static final DecimalFormat GOAL_FORMAT = new DecimalFormat("0.##");

    public Goal(String username) {
        this.username = username;
        setTitle("Set Financial Goal");
        setSize(400, 200);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set background color
        getContentPane().setBackground(new Color(240, 240, 240)); // Light gray background

        // Create UI components
        goalField = new JTextField(15);
        goalField.setFont(new Font("Arial", Font.PLAIN, 14)); // Font for the text field

        saveButton = createButton("Save Goal");

        saveButton.addActionListener(e -> saveGoal());

        // Create a panel for layout
        JPanel panel = new JPanel();
        panel.setBackground(new Color(255, 255, 255)); // White background for the panel
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding around panel
        panel.setLayout(new GridLayout(3, 1, 10, 10)); // Grid layout with gaps

        panel.add(new JLabel("Enter your financial goal:"));
        panel.add(goalField);
        panel.add(saveButton);

        // Add panel to frame
        add(panel);

        loadCurrentGoal();

        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for buttons
        button.setBackground(new Color(70, 130, 180)); // Steel blue background
        button.setForeground(Color.WHITE); // White text color
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // Padding for button
        return button;
    }

    private void loadCurrentGoal() {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String sql = "SELECT goal FROM users WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                double goal = rs.getDouble("goal");
                if (!rs.wasNull()) {
                    goalField.setText(GOAL_FORMAT.format(goal));
                } else {
                    goalField.setText(""); // No goal set
                }
            } else {
                JOptionPane.showMessageDialog(this, "User not found while loading goal.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Could not load goal: " + ex.getMessage());
        }
    }

    private void saveGoal() {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String goalStr = goalField.getText().trim();

        if (!goalStr.isEmpty()) {
            try {
                double goal = Double.parseDouble(goalStr);
                if (goal < 0) {
                    JOptionPane.showMessageDialog(this, "Goal cannot be negative.");
                    return;
                }

                String sql = "UPDATE users SET goal = ? WHERE username = ?";

                try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
                     PreparedStatement pstmt = conn.prepareStatement(sql)) {

                    pstmt.setDouble(1, goal);
                    pstmt.setString(2, username);
                    int rowsAffected = pstmt.executeUpdate();

                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "Goal saved successfully.");
                        new Dashboard(username);
                        dispose(); // Close the goal window
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to save goal. User not found.");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for the goal.");
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Could not save goal: " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Goal cannot be empty.");
        }
    }


}

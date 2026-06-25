package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Dashboard extends JFrame {
    private String username;
    private JLabel balanceLabel;
    private JTextArea expenseArea;
    private JTextArea savingArea;
    private JButton updateDetailsButton;
    private double goal;

    public Dashboard(String username) {
        this.username = username;
        setTitle("Dashboard");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set background color for the main frame
        getContentPane().setBackground(new Color(245, 245, 245)); // Light gray background

        // Create UI components
        balanceLabel = new JLabel();
        balanceLabel.setFont(new Font("Segoe UI", Font.BOLD, 24)); // Modern font for balance label
        balanceLabel.setForeground(Color.yellow); // Darker color for better contrast

        expenseArea = new JTextArea(5, 30);
        expenseArea.setFont(new Font("Segoe UI", Font.PLAIN, 14)); // Modern font for text areas
        expenseArea.setLineWrap(true);
        expenseArea.setWrapStyleWord(true);
        expenseArea.setBackground(new Color(255, 255, 255)); // White background for text area

        savingArea = new JTextArea(5, 30);
        savingArea.setFont(new Font("Segoe UI", Font.PLAIN, 14)); // Modern font for text areas
        savingArea.setLineWrap(true);
        savingArea.setWrapStyleWord(true);
        savingArea.setBackground(new Color(255, 255, 255)); // White background for text area

        JButton addExpenseButton = createStyledButton("Add Expense");
        JButton addSavingButton = createStyledButton("Add Saving");
        JButton manageGoalButton = createStyledButton("Manage Goal");
        JButton reportButton = createStyledButton("Report");
        JButton logoutButton = createStyledButton("Logout");
        updateDetailsButton = createStyledButton("Update Details");




        // Action listeners for buttons
        addExpenseButton.addActionListener(e -> addExpense());
        addSavingButton.addActionListener(e -> addSaving());
        manageGoalButton.addActionListener(e -> openManageGoal());
        reportButton.addActionListener(e -> openReport());
        logoutButton.addActionListener(e -> logout());
        updateDetailsButton.addActionListener(e -> updateDetails());

        // Layout setup
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(30, 60, 90)); // Dark panel background
        topPanel.add(balanceLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 1));
        centerPanel.setBackground(new Color(245, 245, 245)); // Match the main frame background
        centerPanel.add(new JScrollPane(expenseArea));
        centerPanel.add(new JScrollPane(savingArea));

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(30, 60, 90)); // Dark panel background
        bottomPanel.add(addExpenseButton);
        bottomPanel.add(addSavingButton);
        bottomPanel.add(manageGoalButton);
        bottomPanel.add(reportButton);
        bottomPanel.add(logoutButton);
        bottomPanel.add(updateDetailsButton);
        add(bottomPanel, BorderLayout.SOUTH);

        loadUserData();
        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE); // White text color
        button.setBackground(new Color(70, 130, 180)); // Steel blue background color
        button.setFocusPainted(false); // Remove focus outline
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1)); // White border
        button.setPreferredSize(new Dimension(120, 30)); // Set a preferred size for buttons
        return button;
    }



    private void loadUserData() {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String sql = "SELECT balance, expense, saving, goal FROM users WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                String expense = rs.getString("expense");
                String saving = rs.getString("saving");
                goal = rs.getDouble("goal");

                balanceLabel.setText("Balance: Rs" + balance);
                expenseArea.setText(expense != null ? expense : "No expenses recorded.");
                savingArea.setText(saving != null ? saving : "No savings recorded.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void addExpense() {
        String amountStr = JOptionPane.showInputDialog(this, "Enter expense amount:");
        String reason = JOptionPane.showInputDialog(this, "Enter expense reason:");

        if (amountStr != null && !amountStr.trim().isEmpty() && reason != null && !reason.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(amountStr);
                String dateTime = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
                String expenseDetails = amount + " " + reason + " " + dateTime;

                updateExpense(expenseDetails);
                updateBalance(-amount); // Deduct from balance
                loadUserData(); // Reload user data to refresh display

                // Prompt about the goal
                double remaining = goal - getCurrentBalance(); // Calculate remaining amount needed
                if (remaining > 0) {
                    JOptionPane.showMessageDialog(this, "You are " + remaining + " away from your goal!");
                } else {
                    JOptionPane.showMessageDialog(this, "You have exceeded your goal by " + Math.abs(remaining) + "!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for the expense amount.");
            }
        }
    }

    private void addSaving() {
        String amountStr = JOptionPane.showInputDialog(this, "Enter saving amount:");
        String reason = JOptionPane.showInputDialog(this, "Enter saving reason:");

        if (amountStr != null && !amountStr.trim().isEmpty() && reason != null && !reason.trim().isEmpty()) {
            try {
                double amount = Double.parseDouble(amountStr);
                String dateTime = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
                String savingDetails = amount + " " + reason + " " + dateTime;

                updateSaving(savingDetails);
                updateBalance(amount); // Add to balance
                loadUserData(); // Reload user data to refresh display

                // Prompt about the goal
                double remaining = goal - getCurrentBalance(); // Calculate remaining amount needed
                if (remaining > 0) {
                    JOptionPane.showMessageDialog(this, "You are " + remaining + " away from your goal!");
                } else {
                    JOptionPane.showMessageDialog(this, "You have reached or exceeded your goal!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for the saving amount.");
            }
        }
    }

    private double getCurrentBalance() {
        double balance = 0;
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String sql = "SELECT balance FROM users WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                balance = rs.getDouble("balance");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return balance;
    }

    private void updateExpense(String expense) {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String sql = "UPDATE users SET expense = IFNULL(CONCAT(expense, '\\n'), '') WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.executeUpdate();

            // Append the new expense
            String appendSql = "UPDATE users SET expense = CONCAT(expense, ?) WHERE username = ?";
            try (PreparedStatement appendStmt = conn.prepareStatement(appendSql)) {
                appendStmt.setString(1, expense + "\n");
                appendStmt.setString(2, username);
                appendStmt.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void updateBalance(double amount) {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String sql = "UPDATE users SET balance = balance + ? WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, amount);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void updateSaving(String saving) {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String sql = "UPDATE users SET saving = IFNULL(CONCAT(saving, '\\n'), '') WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.executeUpdate();

            // Append the new saving
            String appendSql = "UPDATE users SET saving = CONCAT(saving, ?) WHERE username = ?";
            try (PreparedStatement appendStmt = conn.prepareStatement(appendSql)) {
                appendStmt.setString(1, saving + "\n");
                appendStmt.setString(2, username);
                appendStmt.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void openManageGoal() {
        new Goal(username); // Open the Goal window
    }

    private void openReport() {
        new Report(username); // Open the Report window
    }

    private void updateDetails() {
        // Prompt the user to select which detail to update
        String[] options = {"Name", "Email", "Phone Number", "Password"};
        String choice = (String) JOptionPane.showInputDialog(this,
                "Select the detail you want to update:",
                "Update Details",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]); // Default selection is the first option

        if (choice != null) {
            String newValue;

            if ("Password".equals(choice)) {
                // Special handling for password update
                newValue = JOptionPane.showInputDialog(this, "Enter new password:");
                if (newValue != null && newValue.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "New password cannot be empty.");
                    return;
                }
            } else {
                newValue = JOptionPane.showInputDialog(this, "Enter new " + choice + ":");
                if (newValue != null && newValue.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "New " + choice + " cannot be empty.");
                    return;
                }
            }

            String columnName = "";
            switch (choice) {
                case "Name":
                    columnName = "name";
                    break;
                case "Email":
                    columnName = "email";
                    break;
                case "Phone Number":
                    columnName = "phone";
                    break;
                case "Password":
                    columnName = "password"; // Assuming you have a password field in your database
                    break;
            }

            String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
            String dbUser = "root"; // Your SQL username
            String dbPassword = "372063352"; // Your SQL password

            String sql = "UPDATE users SET " + columnName + " = ? WHERE username = ?";

            try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, newValue);
                pstmt.setString(2, username);
                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, choice + " updated successfully.");
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update " + choice + ". User not found.");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "No detail selected to update.");
        }
    }


    private void logout() {
        // Implement your logout logic here
        new First();
        dispose(); // Close the dashboard

    }

    public static void main(String[] args) {
        new Dashboard("aryan");
    }

}

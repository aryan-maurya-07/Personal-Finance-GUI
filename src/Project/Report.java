package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Report extends JFrame {
    private String username;

    public Report(String username) {
        this.username = username;
        setTitle("Financial Report");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // Ensuring the application exits

        // Set the overall background color
        getContentPane().setBackground(new Color(240, 240, 240)); // Light gray background

        // Create report area
        JTextArea reportArea = new JTextArea(20, 40);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Arial", Font.PLAIN, 14)); // Font for the report area
        reportArea.setBackground(Color.WHITE); // White background for readability
        reportArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY)); // Light border
        JScrollPane scrollPane = new JScrollPane(reportArea);
        add(scrollPane, BorderLayout.CENTER);

        // Create buttons for sorting
        JButton lastWeekButton = createButton("Last Week");
        JButton lastMonthButton = createButton("Last Month");
        JButton lastYearButton = createButton("Last Year");
        JButton backButton = createButton("Back");

        // Button actions
        lastWeekButton.addActionListener(e -> generateReport(reportArea, "week"));
        lastMonthButton.addActionListener(e -> generateReport(reportArea, "month"));
        lastYearButton.addActionListener(e -> generateReport(reportArea, "year"));
        backButton.addActionListener(e -> {
            dispose(); // Close current window
            new Dashboard(username); // Open the dashboard
        });

        // Button panel with padding
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240)); // Match panel color with frame
        buttonPanel.add(lastWeekButton);
        buttonPanel.add(lastMonthButton);
        buttonPanel.add(lastYearButton);
        buttonPanel.add(backButton);
        add(buttonPanel, BorderLayout.SOUTH);

        generateReport(reportArea, "all"); // Initial report for all data
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for buttons
        button.setBackground(new Color(70, 130, 180)); // Steel blue background
        button.setForeground(Color.WHITE); // White text color
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20)); // Padding for buttons
        return button;
    }

    private void generateReport(JTextArea reportArea, String period) {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Your database name
        String dbUser = "root"; // Your SQL username
        String dbPassword = "372063352"; // Your SQL password

        String expenseSql = "SELECT expense FROM users WHERE username = ?";
        String savingSql = "SELECT saving FROM users WHERE username = ?";
        StringBuilder report = new StringBuilder();

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {
            // Fetching expenses
            PreparedStatement expensePstmt = conn.prepareStatement(expenseSql);
            expensePstmt.setString(1, username);
            ResultSet expenseRs = expensePstmt.executeQuery();

            if (expenseRs.next()) {
                String expense = expenseRs.getString("expense");
                report.append("Report for ").append(username).append(":\n\n");

                if (expense != null) {
                    report.append("Expenses:\n");
                    report.append(filterByDate(expense, period)).append("\n\n");
                } else {
                    report.append("No expenses recorded.\n\n");
                }
            }

            // Fetching savings
            PreparedStatement savingPstmt = conn.prepareStatement(savingSql);
            savingPstmt.setString(1, username);
            ResultSet savingRs = savingPstmt.executeQuery();

            if (savingRs.next()) {
                String saving = savingRs.getString("saving");

                if (saving != null) {
                    report.append("Savings:\n");
                    report.append(filterByDate(saving, period)).append("\n");
                } else {
                    report.append("No savings recorded.\n");
                }
            } else {
                report.append("No data found for the user.");
            }

            reportArea.setText(report.toString());
        } catch (SQLException ex) {
            ex.printStackTrace();
            reportArea.setText("Error retrieving report.");
        }
    }

    private String filterByDate(String records, String period) {
        StringBuilder filteredRecords = new StringBuilder();
        String[] entries = records.split("\n");

        // Get the current date
        Date today = new Date();
        Calendar calendar = Calendar.getInstance();

        for (String entry : entries) {
            String[] parts = entry.split(" "); // Assuming entry format is "<amount> <reason> <date>"
            if (parts.length < 3) continue; // Skip if entry format is incorrect

            String dateStr = parts[parts.length - 1]; // The last part is assumed to be the date
            try {
                Date recordDate = new SimpleDateFormat("dd-MM-yyyy").parse(dateStr);

                // Check based on the period selected
                if ("week".equals(period)) {
                    calendar.setTime(today);
                    calendar.add(Calendar.DAY_OF_MONTH, -7); // Get the date 7 days ago
                    if (!recordDate.before(calendar.getTime())) {
                        filteredRecords.append(entry).append("\n");
                    }
                } else if ("month".equals(period)) {
                    calendar.setTime(today);
                    calendar.add(Calendar.MONTH, -1); // Get the date 1 month ago
                    if (!recordDate.before(calendar.getTime())) {
                        filteredRecords.append(entry).append("\n");
                    }
                } else if ("year".equals(period)) {
                    calendar.setTime(today);
                    calendar.add(Calendar.YEAR, -1); // Get the date 1 year ago
                    if (!recordDate.before(calendar.getTime())) {
                        filteredRecords.append(entry).append("\n");
                    }
                } else {
                    // Default case to show all records
                    filteredRecords.append(entry).append("\n");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return filteredRecords.length() > 0 ? filteredRecords.toString() : "No records found for the selected period.";
    }


}

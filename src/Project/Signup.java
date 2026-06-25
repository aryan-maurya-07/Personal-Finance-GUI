package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class Signup extends JFrame {
    private JTextField usernameField, nameField, emailField, phoneField;
    private JPasswordField passwordField;

    public Signup() {
        setTitle("Signup");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create UI components
        JLabel usernameLabel = createLabel("Username:");
        usernameField = createTextField();

        JLabel nameLabel = createLabel("Name:");
        nameField = createTextField();

        JLabel passwordLabel = createLabel("Password:");
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel emailLabel = createLabel("Email:");
        emailField = createTextField();

        JLabel phoneLabel = createLabel("Phone:");
        phoneField = createTextField();

        JButton signupButton = createButton("Signup");
        signupButton.addActionListener(new SignupAction());

        JButton backButton = createButton("Back");
        backButton.addActionListener(e -> {
            dispose(); // Close the signup window
            new First(); // Open the login window
        });

        // Layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2, 10, 10));
        panel.setBackground(new Color(240, 248, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(phoneLabel);
        panel.add(phoneField);
        panel.add(signupButton);
        panel.add(backButton);

        add(panel);
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(new Color(25, 25, 112));
        return label;
    }

    private JTextField createTextField() {
        JTextField textField = new JTextField();
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return textField;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(70, 130, 180));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        return button;
    }

    private class SignupAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText();
            String name = nameField.getText();
            String password = new String(passwordField.getPassword());
            String email = emailField.getText();
            String phone = phoneField.getText();

            if (username.trim().isEmpty() || name.trim().isEmpty() || password.trim().isEmpty()
                    || email.trim().isEmpty() || phone.trim().isEmpty()) {
                JOptionPane.showMessageDialog(Signup.this, "Please fill all signup fields.");
                return;
            }

            try {
                registerUser(username, name, password, email, phone);
                JOptionPane.showMessageDialog(null, "Signup successful!");
                dispose(); // Close the signup window
                new Login();
            } catch (SQLIntegrityConstraintViolationException ex) {
                JOptionPane.showMessageDialog(Signup.this, "Signup failed. Username or email already exists.");
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(Signup.this, "Signup failed: " + ex.getMessage());
            }
        }
    }
    private void registerUser(String username, String name, String password, String email, String phone) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/exp15"; // Update with your DB URL
        String dbUser = "root"; // Update with your DB username
        String dbPassword = "372063352"; // Update with your DB password

        String sql = "INSERT INTO users (username, name, password, email, phone, balance, expense, saving, goal) " +
                "VALUES (?, ?, ?, ?, ?, 0.00, '', '', 0)";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, name);
            pstmt.setString(3, password); // Note: Ideally, hash this password
            pstmt.setString(4, email);
            pstmt.setString(5, phone);

            pstmt.executeUpdate();
        }
    }
}

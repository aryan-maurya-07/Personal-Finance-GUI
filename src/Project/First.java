package Project;

import javax.swing.*;
import java.awt.*;

class First extends JFrame {
    First() {
        setTitle("Personal Finance GUI"); // Set title
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Set layout to null for absolute positioning
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255)); // Light background color

        // Title label
        JLabel titleLabel = new JLabel("Personal Finance Manager", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Calibri", Font.BOLD, 24));
        titleLabel.setBounds(0, 20, 800, 30); // Position and size
        add(titleLabel);

        // Button font
        Font buttonFont = new Font("Calibri", Font.BOLD, 18);

        // Create buttons with styling
        JButton signupButton = createButton("Signup", buttonFont);
        JButton loginButton = createButton("Login", buttonFont);
        JButton adminLoginButton = createButton("Admin Login", buttonFont);

        // Set button bounds
        signupButton.setBounds(300, 100, 200, 50); // x, y, width, height
        loginButton.setBounds(300, 170, 200, 50);
        adminLoginButton.setBounds(300, 240, 200, 50);

        signupButton.addActionListener(e -> new Signup());
        loginButton.addActionListener(e -> new Login());
        adminLoginButton.addActionListener(e -> new AdminLogin());

        // Add buttons to the frame
        add(signupButton);
        add(loginButton);
        add(adminLoginButton);

        setVisible(true);
    }

    private JButton createButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setForeground(Color.WHITE); // White text color
        button.setBackground(new Color(70, 130, 180)); // Steel blue background color
        button.setFocusPainted(false); // Remove focus outline
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1)); // White border
        return button;
    }
}

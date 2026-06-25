package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class AdminLogin extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public AdminLogin() {
        setTitle("Admin Login");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create UI components with a new look
        JLabel usernameLabel = new JLabel("Admin Username:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for labels
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14)); // Plain font for text fields

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for labels
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14)); // Plain font for password field

        JButton loginButton = createButton("Login", new AdminLoginAction());
        JButton backButton = createButton("Back", e -> {
            dispose(); // Close the admin login window
            new First(); // Open the user login window
        });

        // Layout with padding
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10)); // Adding gaps between components
        panel.setBackground(new Color(240, 240, 240)); // Light gray background
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Padding around the panel

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(backButton);

        // Adding the main panel to the frame
        add(panel);

        setVisible(true);
    }

    // Method to create buttons with consistent styling
    private JButton createButton(String text, ActionListener actionListener) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14)); // Bold font for buttons
        button.setBackground(new Color(70, 130, 180)); // Steel blue background
        button.setForeground(Color.WHITE); // White text color
        button.addActionListener(actionListener);
        return button;
    }

    private class AdminLoginAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            // Validate admin credentials (for example, hardcoded admin)
            if (username.equals("admin") && password.equals("admin123")) {
                dispose(); // Close the login window
                new AdminDashboard(); // Open admin dashboard
            } else {
                JOptionPane.showMessageDialog(null, "Invalid admin credentials. Please try again.");
            }
        }
    }


}

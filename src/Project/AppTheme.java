package Project;

import javax.swing.*;
import java.awt.*;

class AppTheme {
    static final Color BACKGROUND_TOP = new Color(16, 24, 48);
    static final Color BACKGROUND_BOTTOM = new Color(31, 91, 107);
    static final Color PANEL = new Color(238, 247, 246);
    static final Color PANEL_DARK = new Color(29, 48, 72);
    static final Color PRIMARY = new Color(20, 132, 142);
    static final Color PRIMARY_DARK = new Color(13, 81, 96);
    static final Color ACCENT = new Color(247, 174, 72);
    static final Color TEXT = new Color(28, 35, 45);
    static final Color MUTED = new Color(91, 105, 117);
    static final Color BORDER = new Color(177, 202, 205);

    static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 30);
    static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 15);
    static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 15);

    private AppTheme() {
    }

    static JPanel createPage() {
        JPanel page = new JPanel(new GridBagLayout());
        page.setBackground(BACKGROUND_TOP);
        page.setLayout(new GridBagLayout());
        page.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        return page;
    }

    static JPanel createPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)
        ));
        return panel;
    }

    static JPanel createDarkPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL_DARK);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createEmptyBorder(18, 22, 18, 22)
        ));
        return panel;
    }

    static JLabel createTitle(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);
        label.setForeground(TEXT);
        return label;
    }

    static JLabel createLightTitle(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(TITLE_FONT);
        label.setForeground(Color.WHITE);
        return label;
    }

    static JLabel createAccentLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(ACCENT);
        return label;
    }

    static JLabel createSubtitle(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(SUBTITLE_FONT);
        label.setForeground(MUTED);
        return label;
    }

    static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(PRIMARY_DARK);
        return label;
    }

    static JTextField createTextField() {
        JTextField field = new JTextField();
        styleField(field);
        return field;
    }

    static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        styleField(field);
        return field;
    }

    static JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(PRIMARY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createRaisedBevelBorder(),
                BorderFactory.createEmptyBorder(10, 18, 10, 18)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    static JButton createSecondaryButton(String text) {
        JButton button = createButton(text);
        button.setForeground(PRIMARY_DARK);
        button.setBackground(new Color(225, 235, 243));
        return button;
    }

    private static void styleField(JTextField field) {
        field.setFont(FIELD_FONT);
        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    static JTextArea createTextArea() {
        JTextArea area = new JTextArea();
        area.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        area.setForeground(TEXT);
        area.setBackground(new Color(250, 253, 252));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return area;
    }

    static JScrollPane createScrollPane(Component component) {
        JScrollPane scrollPane = new JScrollPane(component);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLoweredBevelBorder(),
                BorderFactory.createLineBorder(BORDER, 1)
        ));
        return scrollPane;
    }
}

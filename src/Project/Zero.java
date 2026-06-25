package Project;

import javax.swing.SwingUtilities;

public class Zero {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(First::new);
    }
}
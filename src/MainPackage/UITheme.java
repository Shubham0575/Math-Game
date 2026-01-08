package MainPackage;

import java.awt.*;
import javax.swing.*;   // ⭐ important for JPanel, BoxLayout, BorderFactory

public class UITheme {

    // MAIN ACCENT COLOR (Teal)
    public static final Color ACCENT = new Color(0x1ABC9C);

    // BACKGROUNDS
    public static final Color BACKGROUND = new Color(0xF7F9FA);
    public static final Color PANEL_BG = Color.WHITE;

    // TEXT COLORS
    public static final Color TITLE = new Color(40, 40, 40);
    public static final Color TEXT = new Color(60, 60, 60);

    // BORDERS
    public static final Color BORDER = new Color(0xD8DDE0);

    // BUTTON STYLE
    public static void styleButton(JButton btn) {
        btn.setBackground(ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
    }

    // TITLE LABEL STYLE
    public static void styleTitle(JLabel lbl) {
        lbl.setFont(new Font("Arial", Font.BOLD, 30));
        lbl.setForeground(ACCENT.darker());
    }

    // PANEL CARD STYLE
    public static JPanel cardPanel() {
        JPanel p = new JPanel();
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        return p;
    }
}

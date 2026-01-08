package MainPackage;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class MainFrame extends JFrame {

    private CardLayout layout = new CardLayout();
    private JPanel container = new JPanel(layout);
    private HashMap<String, JPanel> screens = new HashMap<>();

    public MainFrame() {
        setTitle("Math Learning Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);  // Starting size
        setLocationRelativeTo(null);
        setResizable(true);

        add(container);

        addScreen(new HomeScreen(this), "home");
        showScreen("home");

        setVisible(true);
    }

    public void addScreen(JPanel screen, String name) {
        screens.put(name, screen);
        container.add(screen, name);
    }

    public void showScreen(String name) {
        layout.show(container, name);
    }
}

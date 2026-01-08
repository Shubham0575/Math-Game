package MainPackage;

import javax.swing.*;
import java.awt.*;

public class HomeScreen extends JPanel {

    public HomeScreen(MainFrame mainFrame) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // TITLE
        JLabel title = new JLabel("Math Learning Game", SwingConstants.CENTER);
        UITheme.styleTitle(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(40));

        // BUTTONS
        JButton singleBtn = new JButton("Single Player");
        UITheme.styleButton(singleBtn);
        singleBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton multiBtn = new JButton("Multiplayer");
        UITheme.styleButton(multiBtn);
        multiBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton exitBtn = new JButton("Exit");
        UITheme.styleButton(exitBtn);
        exitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(singleBtn);
        add(Box.createVerticalStrut(20));
        add(multiBtn);
        add(Box.createVerticalStrut(20));
        add(exitBtn);

        // ACTIONS
        singleBtn.addActionListener(e -> {
            mainFrame.addScreen(new SinglePlayerSetupScreen(mainFrame), "singleSetup");
            mainFrame.showScreen("singleSetup");
        });

        multiBtn.addActionListener(e -> {
            mainFrame.addScreen(new MultiplayerSetupScreen(mainFrame), "multiSetup");
            mainFrame.showScreen("multiSetup");
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }
}

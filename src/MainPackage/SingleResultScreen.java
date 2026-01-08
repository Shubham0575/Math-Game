package MainPackage;

import javax.swing.*;
import java.awt.*;

public class SingleResultScreen extends JPanel {

    public SingleResultScreen(MainFrame mainFrame, Game game) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Single Player Results");
        UITheme.styleTitle(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(20));

        // CARD PANEL
        JPanel card = UITheme.cardPanel();
        add(card);

        JLabel scoreLabel = new JLabel("Score: " + game.getScore());
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(scoreLabel);

        JLabel timeLabel = new JLabel("Time: " + game.getElapsedTimeSeconds() + " seconds");
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(timeLabel);

        card.add(Box.createVerticalStrut(15));

        // SUMMARY
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));

        String[] sum = game.getSummary();
        int count = game.getSummaryCount();
        for (int i = 0; i < count; i++) {
            area.append(sum[i] + "\n");
        }

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(550, 250));
        card.add(scroll);

        add(Box.createVerticalStrut(20));

        // BUTTONS
        JButton playAgain = new JButton("Play Again");
        JButton home = new JButton("Home");

        UITheme.styleButton(playAgain);
        UITheme.styleButton(home);

        playAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
        home.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(playAgain);
        add(Box.createVerticalStrut(10));
        add(home);

        playAgain.addActionListener(e -> mainFrame.showScreen("singleSetup"));
        home.addActionListener(e -> mainFrame.showScreen("home"));
    }
}

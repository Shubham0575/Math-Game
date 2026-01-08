package MainPackage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MultiplayerSetupScreen extends JPanel {

    public MultiplayerSetupScreen(MainFrame mainFrame) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // ----- TITLE -----
        JLabel title = new JLabel("Multiplayer Setup");
        UITheme.styleTitle(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(25));

        // ----- CARD PANEL -----
        JPanel card = UITheme.cardPanel();
        add(card);

        // NUMBER OF PLAYERS
        JLabel playersLabel = new JLabel("Number of Players:");
        playersLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        card.add(playersLabel);

        JTextField playerCountField = new JTextField();
        playerCountField.setMaximumSize(new Dimension(200, 30));
        card.add(playerCountField);

        card.add(Box.createVerticalStrut(15));

        // MODE OPTIONS
        JLabel modeLabel = new JLabel("Select Mode:");
        modeLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        card.add(modeLabel);

        JRadioButton wishBtn = new JRadioButton("Make A Wish (choose number of questions)");
        JRadioButton noMistBtn = new JRadioButton("No Mistakes");
        JRadioButton takeBtn = new JRadioButton("Take Chances (3 lives)");
        JRadioButton timeBtn = new JRadioButton("Time Trial (choose time)");

        wishBtn.setBackground(UITheme.PANEL_BG);
        noMistBtn.setBackground(UITheme.PANEL_BG);
        takeBtn.setBackground(UITheme.PANEL_BG);
        timeBtn.setBackground(UITheme.PANEL_BG);

        ButtonGroup group = new ButtonGroup();
        group.add(wishBtn);
        group.add(noMistBtn);
        group.add(takeBtn);
        group.add(timeBtn);

        card.add(wishBtn);
        card.add(noMistBtn);
        card.add(takeBtn);
        card.add(timeBtn);

        card.add(Box.createVerticalStrut(15));

        // EXTRA FIELD FOR QUESTIONS / TIME
        JLabel extraLabel = new JLabel(" ");
        extraLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        extraLabel.setVisible(false);
        card.add(extraLabel);

        JTextField extraField = new JTextField();
        extraField.setMaximumSize(new Dimension(200, 30));
        extraField.setVisible(false);
        card.add(extraField);

        // MODE ACTIONS
        wishBtn.addActionListener(e -> {
            extraLabel.setText("Number of Questions:");
            extraLabel.setVisible(true);
            extraField.setVisible(true);
        });

        timeBtn.addActionListener(e -> {
            extraLabel.setText("Time Limit (seconds):");
            extraLabel.setVisible(true);
            extraField.setVisible(true);
        });

        noMistBtn.addActionListener(e -> {
            extraLabel.setVisible(false);
            extraField.setVisible(false);
        });

        takeBtn.addActionListener(e -> {
            extraLabel.setVisible(false);
            extraField.setVisible(false);
        });

        add(Box.createVerticalStrut(25));

        // BUTTONS
        JButton nextBtn = new JButton("Next");
        UITheme.styleButton(nextBtn);
        nextBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton backBtn = new JButton("Back");
        UITheme.styleButton(backBtn);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(nextBtn);
        add(Box.createVerticalStrut(15));
        add(backBtn);

        backBtn.addActionListener(e -> mainFrame.showScreen("home"));

        // NEXT BUTTON ACTION
        nextBtn.addActionListener(e -> {
            int playerCount;

            try {
                playerCount = Integer.parseInt(playerCountField.getText().trim());
                if (playerCount <= 0) throw new Exception();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Enter a valid number of players.");
                return;
            }

            Game.Mode mode = null;
            int extraValue = 0;

            if (wishBtn.isSelected()) mode = Game.Mode.MAKE_A_WISH;
            else if (noMistBtn.isSelected()) mode = Game.Mode.NO_MISTAKES;
            else if (takeBtn.isSelected()) mode = Game.Mode.TAKE_CHANCES;
            else if (timeBtn.isSelected()) mode = Game.Mode.TIME_TRIAL;

            if (mode == null) {
                JOptionPane.showMessageDialog(mainFrame, "Select a mode.");
                return;
            }

            if (wishBtn.isSelected() || timeBtn.isSelected()) {
                try {
                    extraValue = Integer.parseInt(extraField.getText().trim());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Enter a valid number.");
                    return;
                }
            }

            // Go to player name entry screen
            MultiplayerNamesScreen nameScreen = new MultiplayerNamesScreen(mainFrame, playerCount, mode, extraValue);

            mainFrame.addScreen(nameScreen, "mpNames");
            mainFrame.showScreen("mpNames");
        });
    }
}

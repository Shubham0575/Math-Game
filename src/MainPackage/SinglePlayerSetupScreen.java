package MainPackage;

import javax.swing.*;
import java.awt.*;

public class SinglePlayerSetupScreen extends JPanel {

    public SinglePlayerSetupScreen(MainFrame mainFrame) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Single Player Setup");
        UITheme.styleTitle(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(25));

        // CARD PANEL
        JPanel card = UITheme.cardPanel();
        add(card);

        // NAME FIELD
        JLabel nameLabel = new JLabel("Enter Your Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        card.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(300, 30));
        card.add(nameField);

        card.add(Box.createVerticalStrut(15));

        // MODE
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

        // EXTRA VALUE FIELD
        JLabel extraLabel = new JLabel(" ");
        extraLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        extraLabel.setVisible(false);
        card.add(extraLabel);

        JTextField extraField = new JTextField();
        extraField.setMaximumSize(new Dimension(200, 28));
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
        JButton startBtn = new JButton("Start Game");
        UITheme.styleButton(startBtn);
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton homeBtn = new JButton("Back");
        UITheme.styleButton(homeBtn);
        homeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(startBtn);
        add(Box.createVerticalStrut(15));
        add(homeBtn);

        // ACTIONS
        homeBtn.addActionListener(e -> mainFrame.showScreen("home"));

        startBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Enter your name.");
                return;
            }

            Game.Mode mode = null;
            int extra = 0;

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
                    extra = Integer.parseInt(extraField.getText().trim());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Enter a valid number.");
                    return;
                }
            }

            Game game = new Game();
            game.startGame(mode, extra);

            GameScreen gs = new GameScreen(mainFrame, game, name, mode, extra);
            mainFrame.addScreen(gs, "game");
            mainFrame.showScreen("game");
        });
    }
}

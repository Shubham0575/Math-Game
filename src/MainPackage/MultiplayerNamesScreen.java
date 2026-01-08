package MainPackage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MultiplayerNamesScreen extends JPanel {

    public MultiplayerNamesScreen(MainFrame mainFrame, int count, Game.Mode mode, int extraValue) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Enter Player Names");
        UITheme.styleTitle(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(20));

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(UITheme.PANEL_BG);

        ArrayList<JTextField> nameFields = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            JLabel lbl = new JLabel("Player " + i + ":");
            lbl.setFont(new Font("Arial", Font.PLAIN, 16));
            listPanel.add(lbl);

            JTextField tf = new JTextField();
            tf.setMaximumSize(new Dimension(300, 30));
            listPanel.add(tf);

            nameFields.add(tf);

            listPanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setPreferredSize(new Dimension(500, 350));
        add(scroll);

        add(Box.createVerticalStrut(20));

        JButton startBtn = new JButton("Start Multiplayer Game");
        UITheme.styleButton(startBtn);
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(startBtn);

        JButton backBtn = new JButton("Back");
        UITheme.styleButton(backBtn);
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(backBtn);

        backBtn.addActionListener(e -> mainFrame.showScreen("multiSetup"));

        startBtn.addActionListener(e -> {

            ArrayList<Player> players = new ArrayList<>();

            for (JTextField tf : nameFields) {
                String name = tf.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(mainFrame, "All players must have names.");
                    return;
                }
                players.add(new Player(name));
            }

            Game game = new Game();
            game.startGame(mode, extraValue);

            GameScreen gs = new GameScreen(mainFrame, game, players, 0, mode, extraValue);
            mainFrame.addScreen(gs, "mpGame");
            mainFrame.showScreen("mpGame");
        });
    }
}

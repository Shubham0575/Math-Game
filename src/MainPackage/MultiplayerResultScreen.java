package MainPackage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MultiplayerResultScreen extends JPanel {

    public MultiplayerResultScreen(MainFrame mainFrame, ArrayList<Player> players) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Multiplayer Results");
        UITheme.styleTitle(title);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        add(Box.createVerticalStrut(25));

        players.sort((a, b) -> b.Score - a.Score);

        JPanel list = new JPanel();
        list.setBackground(UITheme.BACKGROUND);
        list.setLayout(new BoxLayout(list, BoxLayout.Y_AXIS));

        int rank = 1;
        for (Player p : players) {

            JPanel card = UITheme.cardPanel();

            JLabel header = new JLabel(
                    (rank == 1 ? "🏆 Winner! " : "") +
                    "Player " + rank + ": " + p.Name +
                    " — Score: " + p.Score
            );
            header.setFont(new Font("Arial", Font.BOLD, 18));
            card.add(header);

            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Arial", Font.PLAIN, 14));

            if (p.Summary != null) {
                for (String s : p.Summary) {
                    if (s != null) area.append(s + "\n");
                }
            }

            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new Dimension(550, 150));
            card.add(scroll);

            list.add(card);
            list.add(Box.createVerticalStrut(20));

            rank++;
        }

        JScrollPane outerScroll = new JScrollPane(list);
        outerScroll.setPreferredSize(new Dimension(600, 400));
        add(outerScroll);

        add(Box.createVerticalStrut(20));

        JButton playAgain = new JButton("Play Again");
        JButton home = new JButton("Home");

        UITheme.styleButton(playAgain);
        UITheme.styleButton(home);

        playAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
        home.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(playAgain);
        add(Box.createVerticalStrut(10));
        add(home);

        playAgain.addActionListener(e -> mainFrame.showScreen("multiSetup"));
        home.addActionListener(e -> mainFrame.showScreen("home"));
    }
}

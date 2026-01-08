package MainPackage;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GameScreen extends JPanel {

    private MainFrame mainFrame;
    private Game game;

    private boolean multiplayer;
    private ArrayList<Player> players;
    private int index;

    private Game.Mode mode;
    private int extra;

    private JLabel titleLabel;
    private JLabel questionLabel;
    private JTextField answerField;
    private JLabel statusLabel;
    private JLabel timerLabel;
    private JLabel livesLabel;   

    private Timer timer;

    // SINGLE PLAYER
    public GameScreen(MainFrame mainFrame, Game game, String name, Game.Mode mode, int extra) {
        this.mainFrame = mainFrame;
        this.game = game;

        this.mode = mode;
        this.extra = extra;

        this.multiplayer = false;
        this.players = null;
        this.index = 0;

        setupUI(name);
        startTimerIfNeeded();
    }

    //  MULTIPLAYER 
    public GameScreen(MainFrame mainFrame, Game game, ArrayList<Player> players,
                      int index, Game.Mode mode, int extra) {

        this.mainFrame = mainFrame;
        this.game = game;
        this.players = players;
        this.index = index;

        this.mode = mode;
        this.extra = extra;

        this.multiplayer = true;

        setupUI(players.get(index).Name);
        startTimerIfNeeded();
    }

    // ---------------- UI SETUP ----------------
    private void setupUI(String playerName) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Title
        titleLabel = new JLabel(
                multiplayer ? ("Player Turn: " + playerName)
                            : ("Single Player: " + playerName)
        );
        UITheme.styleTitle(titleLabel);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(titleLabel);

        add(Box.createVerticalStrut(25));

        // Card Panel
        JPanel card = UITheme.cardPanel();
        add(card);

        // Question Label
        questionLabel = new JLabel(game.getCurrentQuestion());
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));
        card.add(questionLabel);

        card.add(Box.createVerticalStrut(10));

        // ⭐ LIVES LEFT LABEL (only for TAKE_CHANCES mode)
        if (mode == Game.Mode.TAKE_CHANCES) {
            livesLabel = new JLabel("Lives Left: " + game.getLives(), SwingConstants.CENTER);
            livesLabel.setFont(new Font("Arial", Font.BOLD, 18));
            livesLabel.setForeground(new Color(200, 60, 60)); // red-ish accent
            livesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            card.add(livesLabel);
            card.add(Box.createVerticalStrut(10));
        }

        // Answer Field
        answerField = new JTextField();
        answerField.setMaximumSize(new Dimension(300, 35));
        card.add(answerField);

        card.add(Box.createVerticalStrut(20));

        // Submit Button
        JButton submitBtn = new JButton("Submit");
        UITheme.styleButton(submitBtn);
        submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(submitBtn);

        card.add(Box.createVerticalStrut(15));

        // Status Label
        statusLabel = new JLabel(" ", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        statusLabel.setForeground(new Color(70, 70, 70));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(statusLabel);

        // Timer Label
        timerLabel = new JLabel(" ", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(UITheme.ACCENT.darker());
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(timerLabel);

        submitBtn.addActionListener(e -> handleSubmit());
    }

    // ---------------- TIMER ----------------
    private void startTimerIfNeeded() {
        if (mode != Game.Mode.TIME_TRIAL) return;

        timer = new Timer(300, e -> {
            long elapsed = game.getElapsedTimeSeconds();
            timerLabel.setText("Time: " + elapsed + " sec");

            if (game.isGameOver()) {
                timer.stop();
                finishGame();
            }
        });

        timer.start();
    }

    // ---------------- SUBMIT LOGIC ----------------
    private void handleSubmit() {

        double ans;

        try {
            ans = Double.parseDouble(answerField.getText().trim());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(mainFrame, "Enter a valid number.");
            return;
        }

        boolean correct = game.checkAnswer(ans);

        statusLabel.setText(correct ? "Correct!" : "Incorrect!");

        // ⭐ Update lives display (only for TAKE_CHANCES)
        if (mode == Game.Mode.TAKE_CHANCES && livesLabel != null) {
            livesLabel.setText("Lives Left: " + game.getLives());
        }

        // End game conditions
        if (game.isGameOver()) {
            finishGame();
            return;
        }

        // Next Question
        game.generateNextQuestion();
        questionLabel.setText(game.getCurrentQuestion());
        answerField.setText("");
    }

    // ---------------- FINISH GAME ----------------
    private void finishGame() {

        if (timer != null) timer.stop();

        // SINGLE PLAYER RESULT
        if (!multiplayer) {
            SingleResultScreen rs = new SingleResultScreen(mainFrame, game);
            mainFrame.addScreen(rs, "singleResult");
            mainFrame.showScreen("singleResult");
            return;
        }

        // MULTIPLAYER RESULT
        Player p = players.get(index);
        p.Score = game.getScore();
        p.Summary = game.getSummary();

        int next = index + 1;

        if (next >= players.size()) {
            MultiplayerResultScreen rs = new MultiplayerResultScreen(mainFrame, players);
            mainFrame.addScreen(rs, "multiResult");
            mainFrame.showScreen("multiResult");
            return;
        }

        // Next player
        Game newGame = new Game();
        newGame.startGame(mode, extra);

        GameScreen nextScreen =
                new GameScreen(mainFrame, newGame, players, next, mode, extra);

        mainFrame.addScreen(nextScreen, "mpGame" + next);
        mainFrame.showScreen("mpGame" + next);
    }
}

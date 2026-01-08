package MainPackage;

import java.util.Random;

public class Game {

    public enum Mode {
        MAKE_A_WISH,
        NO_MISTAKES,
        TAKE_CHANCES,
        TIME_TRIAL
    }

    private Random rand = new Random();

    private Mode mode;

    private int score;
    private int lives;

    private int totalQuestions;
    private int questionsAsked;

    private boolean noMistakesFailed;

    private long startTime;
    private long timeLimitMs;

    private String currentQuestion;
    private double currentAnswer;

    private String[] summary = new String[500];
    private int summaryIndex = 0;

    // ------------------ ROUNDING ------------------
    private double round(double x) {
        return Math.round(x * 100.0) / 100.0;
    }

    // ------------------ START GAME ------------------
    public void startGame(Mode m, int value) {
        this.mode = m;

        this.score = 0;
        this.summaryIndex = 0;
        this.questionsAsked = 0;
        this.noMistakesFailed = false;

        this.lives = 0;
        this.totalQuestions = 0;
        this.timeLimitMs = 0;

     
        this.startTime = System.currentTimeMillis();

        switch (m) {
            case MAKE_A_WISH:
                this.totalQuestions = value;
                break;

            case NO_MISTAKES:
                break;

            case TAKE_CHANCES:
                this.lives = 3;
                break;

            case TIME_TRIAL:
                this.timeLimitMs = value * 1000L;
                break;
        }

        generateNextQuestion();
    }

    //QUESTION GENERATION 
    private void generateAdd() {
        int a = rand.nextInt(20) + 1;
        int b = rand.nextInt(20) + 1;
        currentQuestion = "What is " + a + " + " + b + "?";
        currentAnswer = a + b;
    }

    private void generateSub() {
        int a = rand.nextInt(20) + 1;
        int b = rand.nextInt(20) + 1;
        int big = Math.max(a, b);
        int small = Math.min(a, b);
        currentQuestion = "What is " + big + " - " + small + "?";
        currentAnswer = big - small;
    }

    private void generateMult() {
        int a = rand.nextInt(20) + 1;
        int b = rand.nextInt(20) + 1;
        currentQuestion = "What is " + a + " × " + b + "?";
        currentAnswer = a * b;
    }

    private void generateDiv() {
        int divisor = rand.nextInt(9) + 1;
        int dividend = rand.nextInt(50) + 1;
        currentQuestion = "What is " + dividend + " / " + divisor + "?";
        currentAnswer = round((double) dividend / divisor);
    }

    public void generateNextQuestion() {
        int op = rand.nextInt(4);
        if (op == 0) generateAdd();
        else if (op == 1) generateSub();
        else if (op == 2) generateMult();
        else generateDiv();
    }

    //CHECK ANSWER
    public boolean checkAnswer(double userAnswer) {

        boolean correct =
                Math.abs(round(userAnswer) - round(currentAnswer)) < 0.001;

        summary[summaryIndex++] =
                currentQuestion + " : " + userAnswer + " : " + (correct ? "true" : "false");

        if (correct) {
            score++;
        } else {
            if (mode == Mode.TAKE_CHANCES) {
                lives--;
            }
            if (mode == Mode.NO_MISTAKES) {
                noMistakesFailed = true;
            }
        }

        questionsAsked++;
        return correct;
    }

    // GAME OVER
    public boolean isGameOver() {

        long now = System.currentTimeMillis();

        switch (mode) {
            case MAKE_A_WISH:
                return questionsAsked >= totalQuestions;

            case NO_MISTAKES:
                return noMistakesFailed;

            case TAKE_CHANCES:
                return lives <= 0;

            case TIME_TRIAL:
                return (now - startTime) >= timeLimitMs;
        }

        return false;
    }

    // GETTERS 
    public String getCurrentQuestion() { return currentQuestion; }
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public String[] getSummary() { return summary; }
    public int getSummaryCount() { return summaryIndex; }

   
    public long getElapsedTimeSeconds() {
        return (System.currentTimeMillis() - startTime) / 1000;
    }

    public long getTimeLimitMs() { return timeLimitMs; }

    public Mode getMode() { return mode; }
}

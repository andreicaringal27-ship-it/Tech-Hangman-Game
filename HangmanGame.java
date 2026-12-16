import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class HangmanGame extends JFrame {

    private String word;
    private String hiddenWord;
    private String selectedCategory;
    private String selectedDifficulty;

    private int attempts;
    private int score = 0;
    private int winStreak;
    private int freeHints;

    private final JLabel lblCategory;
    private final JLabel lblDifficulty;
    private final JLabel lblWord;
    private final JLabel lblAttempts;
    private final JLabel lblScore;
    private final JLabel lblStreak;

    private final JTextField txtGuess;
    private final JButton btnGuess;
    private final JButton btnHint;
    private final JButton btnRestart;
    private final JButton btnRules;

    public HangmanGame() {

        chooseSettings();
        initializeGame();

        setTitle("Hangman Game");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(8, 1));

        lblCategory = new JLabel("Category: " + selectedCategory,
                SwingConstants.CENTER);

        lblDifficulty = new JLabel("Difficulty: " + selectedDifficulty,
                SwingConstants.CENTER);

        lblWord = new JLabel(displayWord(),
                SwingConstants.CENTER);

        lblWord.setFont(new Font("Arial", Font.BOLD, 28));

        lblAttempts = new JLabel(
                "Attempts Left: " + attempts,
                SwingConstants.CENTER);

        lblScore = new JLabel(
                "Score: " + score,
                SwingConstants.CENTER);

        lblStreak = new JLabel("", SwingConstants.CENTER);
        updateStreakLabel();

        JPanel panel = new JPanel();

        txtGuess = new JTextField(5);
        btnGuess = new JButton("Guess");
        btnHint = new JButton("Hint (50 points)");

        panel.add(new JLabel("Enter Letter: "));
        panel.add(txtGuess);
        panel.add(btnGuess);
        panel.add(btnHint);

        btnRestart = new JButton("Restart");
        btnRules = new JButton("?");
        btnRules.setToolTipText("View game rules");

        JPanel controlPanel = new JPanel();
        controlPanel.add(btnRestart);
        controlPanel.add(btnRules);

        add(lblCategory);
        add(lblDifficulty);
        add(lblWord);
        add(lblAttempts);
        add(lblScore);
        add(lblStreak);
        add(panel);
        add(controlPanel);

        btnGuess.addActionListener(e -> checkGuess());
        btnHint.addActionListener(e -> useHint());

        btnRestart.addActionListener(e -> {
            chooseSettings();
            restartGame();
        });

        btnRules.addActionListener(e -> new Rules(true));

        setVisible(true);
    }

    private void chooseSettings() {

        String[] categories = {
                "Food",
                "Vehicle",
                "Home",
                "IT",
                "Countries"
        };

        selectedCategory =
                (String) JOptionPane.showInputDialog(
                        this,
                        "Choose Category",
                        "Hangman",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        categories,
                        categories[0]);

        String[] difficulties = {
                "Easy",
                "Medium",
                "Hard"
        };

        selectedDifficulty =
                (String) JOptionPane.showInputDialog(
                        this,
                        "Choose Difficulty",
                        "Hangman",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        difficulties,
                        difficulties[0]);

        if (selectedCategory == null || selectedDifficulty == null) {
            System.exit(0);
        }
    }

    private void initializeGame() {

        ArrayList<String> matchingWords = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader("words.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length == 3) {

                    String category = parts[0];
                    String difficulty = parts[1];
                    String loadedWord = parts[2];

                    if (category.equalsIgnoreCase(selectedCategory)
                            && difficulty.equalsIgnoreCase(selectedDifficulty)) {

                        matchingWords.add(loadedWord.trim());
                    }
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load words.txt");

            System.exit(0);
        }

        if (matchingWords.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No words found for this category.");

            System.exit(0);
        }

        Random random = new Random();

        word = matchingWords.get(
                random.nextInt(matchingWords.size()))
                .toLowerCase();

        hiddenWord = "";

        for (int i = 0; i < word.length(); i++) {
            hiddenWord += "_";
        }

        attempts = switch (selectedDifficulty.toLowerCase()) {

            case "easy" -> 8;
            case "medium" -> 6;
            case "hard" -> 4;
            default -> 6;
        };
    }

    private String displayWord() {

        StringBuilder sb = new StringBuilder();

        for (char c : hiddenWord.toCharArray()) {
            sb.append(c).append(" ");
        }

        return sb.toString();
    }

    private void checkGuess() {

        String input = txtGuess.getText().trim().toLowerCase();

        if (input.length() != 1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter one letter only!");

            return;
        }

        char guess = input.charAt(0);

        if (!Character.isLetter(guess)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Letters only!");

            return;
        }

        boolean found = false;

        StringBuilder newHidden =
                new StringBuilder(hiddenWord);

        for (int i = 0; i < word.length(); i++) {

            if (word.charAt(i) == guess) {

                newHidden.setCharAt(i, guess);
                found = true;
            }
        }

        hiddenWord = newHidden.toString();

        if (!found) {
            attempts--;
        }

        lblWord.setText(displayWord());
        lblAttempts.setText(
                "Attempts Left: " + attempts);

        txtGuess.setText("");

        if (hiddenWord.equals(word)) {
            handleWin();
            return;
        }

        if (attempts <= 0) {
            winStreak = 0;
            updateStreakLabel();

            JOptionPane.showMessageDialog(
                    this,
                    "Game Over!\nThe word was: " + word);

            chooseSettings();
            restartGame();
        }
    }

    private void useHint() {

        ArrayList<Character> unrevealedLetters = new ArrayList<>();

        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);

            if (hiddenWord.charAt(i) == '_' && !unrevealedLetters.contains(letter)) {
                unrevealedLetters.add(letter);
            }
        }

        if (unrevealedLetters.isEmpty()) {
            return;
        }

        if (freeHints > 0) {
            freeHints--;
        } else if (score >= 50) {
            score -= 50;
            lblScore.setText("Score: " + score);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "You need 50 points to use a hint.");
            return;
        }

        char hint = unrevealedLetters.get(
                new Random().nextInt(unrevealedLetters.size()));
        StringBuilder newHidden = new StringBuilder(hiddenWord);

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == hint) {
                newHidden.setCharAt(i, hint);
            }
        }

        hiddenWord = newHidden.toString();
        lblWord.setText(displayWord());
        updateStreakLabel();

        if (hiddenWord.equals(word)) {
            handleWin();
        }
    }

    private void handleWin() {

        switch (selectedDifficulty.toLowerCase()) {
            case "easy" -> score += 10;
            case "medium" -> score += 20;
            case "hard" -> score += 30;
        }

        winStreak++;
        boolean earnedFreeHint = winStreak % 5 == 0;

        if (earnedFreeHint) {
            freeHints++;
        }

        lblScore.setText("Score: " + score);
        updateStreakLabel();

        String message = "Congratulations!\nThe word was: " + word;
        if (earnedFreeHint) {
            message += "\nYou earned a free hint!";
        }

        JOptionPane.showMessageDialog(this, message);

        chooseSettings();
        restartGame();
    }

    private void updateStreakLabel() {
        lblStreak.setText(
                "Win Streak: " + winStreak + " | Free Hints: " + freeHints);
    }

    private void restartGame() {

        initializeGame();

        lblCategory.setText(
                "Category: " + selectedCategory);

        lblDifficulty.setText(
                "Difficulty: " + selectedDifficulty);

        lblWord.setText(displayWord());

        lblAttempts.setText(
                "Attempts Left: " + attempts);

        txtGuess.setText("");
        updateStreakLabel();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new HangmanGame());
    }
}
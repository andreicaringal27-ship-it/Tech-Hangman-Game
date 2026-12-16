import java.awt.*;
import javax.swing.*;

public class Rules extends JFrame {

    private JTextArea txtRules;
    private JButton btnStart;
    private JButton btnExit;

    public Rules() {
        this(false);
    }

    public Rules(boolean openedFromGame) {
        setTitle("Tech Hangman - Rules");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(
                openedFromGame ? JFrame.DISPOSE_ON_CLOSE : JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel(
                "TECH HANGMAN",
                SwingConstants.CENTER);

        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));

        add(lblTitle, BorderLayout.NORTH);

        txtRules = new JTextArea();

        txtRules.setEditable(false);

        txtRules.setFont(new Font("Arial", Font.PLAIN, 16));

        txtRules.setText("""
                WELCOME TO TECH HANGMAN!

                RULES OF THE GAME

                1. Select a Category:
                   • Food
                   • Brand of Vehicles
                   • Things in Home
                   • IT World
                   • Countries

                2. Select a Difficulty:
                   • Easy
                   • Medium
                   • Hard

                3. The game will randomly
                   choose a word based on
                   your selected category
                   and difficulty.

                4. Guess one letter at a time.

                5. If your guess is correct,
                   the letter will appear
                   in the hidden word.

                6. If your guess is wrong,
                   you lose one attempt.

                7. Number of Attempts:
                   Easy = 8 Attempts
                   Medium = 6 Attempts
                   Hard = 4 Attempts

                8. Scoring System:
                   Easy = 10 Points
                   Medium = 20 Points
                   Hard = 30 Points

                9. Win by guessing the
                   complete word before
                   all attempts are used.

                10. Press Restart to play again.

                11. Hints:
                   Use a hint to reveal one
                   unrevealed letter. A hint
                   costs 50 points unless you
                   have a free hint available.

                12. Win Streak Rewards:
                   Earn 1 free hint after
                   every 5 consecutive wins.
                   Any category or difficulty
                   counts toward your streak.
                   Losing resets your streak.
                   Free hints are saved until used.

                GOOD LUCK AND HAVE FUN!
                """);

        JScrollPane scrollPane =
                new JScrollPane(txtRules);

        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        btnStart = new JButton(openedFromGame ? "BACK TO GAME" : "START GAME");
        btnExit = new JButton("EXIT");

        buttonPanel.add(btnStart);
        buttonPanel.add(btnExit);

        add(buttonPanel, BorderLayout.SOUTH);

        btnStart.addActionListener(e -> {

            if (!openedFromGame) {
                new HangmanGame();
            }

            dispose();

        });

        btnExit.addActionListener(e -> {

            System.exit(0);

        });

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new Rules();

        });

    }
}

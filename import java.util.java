import java.util.Random;
import java.util.Scanner;

public class RoosterRumble {

    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    static class Rooster {
        String name;
        int strength;
        int speed;
        int stamina;

        Rooster(String name, int strength, int speed, int stamina) {
            this.name = name;
            this.strength = strength;
            this.speed = speed;
            this.stamina = stamina;
        }

        double getBaseScore() {
            return (strength + speed + stamina) / 3.0;
        }

        void displayStats() {
            System.out.println("\nRooster: " + name);
            System.out.println("Strength: " + strength);
            System.out.println("Speed: " + speed);
            System.out.println("Stamina: " + stamina);
            System.out.printf("Base Score: %.2f%n", getBaseScore());
        }
    }

    static class FortuneEvent {
        String name;
        int bonus;

        FortuneEvent(String name, int bonus) {
            this.name = name;
            this.bonus = bonus;
        }
    }

    static Rooster[] roosters = {
        new Rooster("Red Phoenix", 90, 70, 75),
        new Rooster("Black Shadow", 75, 95, 80),
        new Rooster("Golden King", 85, 80, 95),
        new Rooster("White Storm", 80, 85, 85),
        new Rooster("Blue Thunder", 95, 75, 70)
    };

    static FortuneEvent[] fortunes = {
        new FortuneEvent("Lucky Day", 15),
        new FortuneEvent("Perfect Weather", 10),
        new FortuneEvent("Energy Boost", 12),
        new FortuneEvent("Unlucky Day", -10),
        new FortuneEvent("Focus Mode", 😎,
        new FortuneEvent("Mystery Fortune", 20),
        new FortuneEvent("Normal Day", 0)
    };

    static int playerWins = 0;
    static int computerWins = 0;
    static int draws = 0;

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("         ROOSTER RUMBLE");
        System.out.println("==================================");

        System.out.print("Enter Trainer Name: ");
        String trainer = input.nextLine();

        boolean running = true;

        while (running) {

            System.out.println("\n==================================");
            System.out.println("           MAIN MENU");
            System.out.println("==================================");
            System.out.println("1. Start Competition");
            System.out.println("2. View Rooster Collection");
            System.out.println("3. View Statistics");
            System.out.println("4. Exit");

            int choice = getNumber("Choose: ", 1, 4);

            switch (choice) {

                case 1:
                    startCompetition(trainer);
                    break;

                case 2:
                    displayCollection();
                    break;

                case 3:
                    displayStatistics(trainer);
                    break;

                case 4:
                    running = false;
                    System.out.println("\nThank you for playing ROOSTER RUMBLE!");
                    break;
            }
        }

        input.close();
    }

    static void startCompetition(String trainer) {

        System.out.println("\n==================================");
        System.out.println("       CHOOSE YOUR ROOSTER");
        System.out.println("==================================");

        displayCollection();

        int choice = getNumber(
            "\nSelect your rooster (1-5): ", 1, roosters.length
        );

        Rooster player = roosters[choice - 1];

        // Computer selects a different rooster
        int computerChoice;

        do {
            computerChoice = random.nextInt(roosters.length);
        } while (computerChoice == choice - 1);

        Rooster computer = roosters[computerChoice];

        System.out.println("\n==================================");
        System.out.println("       COMPETITION PREPARATION");
        System.out.println("==================================");

        System.out.println(trainer + " selected: " + player.name);
        System.out.println("Computer selected: " + computer.name);

        System.out.println("\nPreparing competition...");
        System.out.println("Calculating performance...");

        // Generate separate fortune events
        FortuneEvent playerFortune =
            fortunes[random.nextInt(fortunes.length)];

        FortuneEvent computerFortune =
            fortunes[random.nextInt(fortunes.length)];

        // Random performance bonus
        int playerRandom = random.nextInt(21);
        int computerRandom = random.nextInt(21);

        // Calculate final scores
        double playerScore =
            player.getBaseScore() + playerRandom
            + playerFortune.bonus;

        double computerScore =
            computer.getBaseScore() + computerRandom
            + computerFortune.bonus;

        // Display results
        System.out.println("\n==================================");
        System.out.println("       FORTUNE RESULTS");
        System.out.println("==================================");

        System.out.println("\nPLAYER: " + player.name);
        System.out.println("Fortune: " + playerFortune.name);
        System.out.println("Random Bonus: +" + playerRandom);
        System.out.println("Fortune Bonus: " + playerFortune.bonus);
        System.out.printf("Final Score: %.2f%n", playerScore);

        System.out.println("\nCOMPUTER: " + computer.name);
        System.out.println("Fortune: " + computerFortune.name);
        System.out.println("Random Bonus: +" + computerRandom);
        System.out.println("Fortune Bonus: " + computerFortune.bonus);
        System.out.printf("Final Score: %.2f%n", computerScore);

        System.out.println("\n==================================");
        System.out.println("       COMPETITION RESULT");
        System.out.println("==================================");

        if (playerScore > computerScore) {

            System.out.println("WINNER: " + trainer + "!");
            System.out.println("Your rooster is the champion!");
            playerWins++;

        } else if (computerScore > playerScore) {

            System.out.println("WINNER: COMPUTER!");
            System.out.println("The computer takes the trophy!");
            computerWins++;

        } else {

            System.out.println("RESULT: DRAW!");
            draws++;
        }

        System.out.println("\nPress ENTER to continue...");
        input.nextLine();
    }

    static void displayCollection() {

        System.out.println("\n==================================");
        System.out.println("       ROOSTER COLLECTION");
        System.out.println("==================================");

        for (int i = 0; i < roosters.length; i++) {

            System.out.println("\n[" + (i + 1) + "] "
                + roosters[i].name);

            System.out.println("Strength: " + roosters[i].strength);
            System.out.println("Speed: " + roosters[i].speed);
            System.out.println("Stamina: " + roosters[i].stamina);
        }
    }

    static void displayStatistics(String trainer) {

        System.out.println("\n==================================");
        System.out.println("       PLAYER STATISTICS");
        System.out.println("==================================");

        System.out.println("Trainer: " + trainer);
        System.out.println("Player Wins: " + playerWins);
        System.out.println("Computer Wins: " + computerWins);
        System.out.println("Draws: " + draws);

        int total = playerWins + computerWins + draws;

        System.out.println("Total Competitions: " + total);

        if (total > 0) {
            double winRate = (playerWins * 100.0) / total;
            System.out.printf("Win Rate: %.2f%%%n", winRate);
        } else {
            System.out.println("Win Rate: 0.00%");
        }
    }

    static int getNumber(String message, int min, int max) {

        while (true) {

            System.out.print(message);

            try {
                int number = Integer.parseInt(input.nextLine());

                if (number >= min && number <= max) {
                    return number;
                }

                System.out.println(
                    "Please enter a number from " + min + " to " + max
                );

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }
}
C

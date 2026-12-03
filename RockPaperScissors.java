
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    static String getChoice(int choice) {
        switch (choice) {
            case 1:
                return "Rock";
            case 2:
                return "Paper";
            case 3:
                return "Scissors";
            default:
                return "Invalid";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int playerScore = 0;
        int computerScore = 0;
        int round = 1;

        System.out.println("==================================");
        System.out.println("     ROCK PAPER SCISSORS GAME");
        System.out.println("==================================");
        System.out.println("First to 3 points wins!");
        
        while (playerScore < 3 && computerScore < 3) {

            System.out.println("\n---------- ROUND " + round + " ----------");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");

            System.out.print("Enter your choice (1-3): ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            int player = sc.nextInt();

            if (player < 1 || player > 3) {
                System.out.println("Please enter 1, 2, or 3.");
                continue;
            }

            int computer = random.nextInt(3) + 1;

            System.out.println("Your Choice: " + getChoice(player));
            System.out.println("Computer Choice: " + getChoice(computer));

            if (player == computer) {
                System.out.println("Result: It's a Draw!");
            } 
            else if ((player == 1 && computer == 3) ||
                     (player == 2 && computer == 1) ||
                     (player == 3 && computer == 2)) {

                System.out.println("Result: You Win This Round!");
                playerScore++;
            } 
            else {
                System.out.println("Result: Computer Wins This Round!");
                computerScore++;
            }

            System.out.println("\n------ SCOREBOARD ------");
            System.out.println("Player Score: " + playerScore);
            System.out.println("Computer Score: " + computerScore);

            round++;
        }

        System.out.println("\n==================================");

        if (playerScore == 3) {
            System.out.println("🎉 CONGRATULATIONS! YOU WON!");
        } else {
            System.out.println("COMPUTER WON THE MATCH!");
        }

        System.out.println("Final Player Score: " + playerScore);
        System.out.println("Final Computer Score: " + computerScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}

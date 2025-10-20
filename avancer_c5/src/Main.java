import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(10) + 1;
        int guess;

        System.out.println("I'm thinking of a number between 1 and 10...");

        do {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            } else {
                System.out.println("🎉 Congratulations! You guessed it!");
            }

        } while (guess != secretNumber);

        input.close();
    }
}

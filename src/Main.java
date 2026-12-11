import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in, "UTF-8");
        System.out.println("Игра «Угадай число»");
        playRound(input, new Random().nextInt(100) + 1);
    }

    static void playRound(Scanner input, int secret) {
        System.out.println("Угадайте число от 1 до 100.");
        int attempts = 0;
        while (input.hasNextLine()) {
            int guess;
            try {
                guess = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число от 1 до 100.");
                continue;
            }
            if (guess < 1 || guess > 100) {
                System.out.println("Введите целое число от 1 до 100.");
                continue;
            }

            attempts++;
            if (guess == secret) {
                System.out.println("Число угадано! Попыток: " + attempts);
                return;
            }
            System.out.println(guess < secret ? "Больше." : "Меньше.");
        }
    }
}

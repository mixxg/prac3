import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in, "UTF-8");
        System.out.println("Игра «Угадай число»");
        Random random = new Random();
        do {
            if (playRound(input, random.nextInt(100) + 1) == 0) {
                return;
            }
            System.out.println("Сыграть ещё раз? (да/нет)");
        } while (input.hasNextLine()
                && input.nextLine().trim().equalsIgnoreCase("да"));
    }

    static int playRound(Scanner input, int secret) {
        System.out.println("Угадайте число от 1 до 100.");
        int attempts = 0;
        int guess = 0;
        while (guess != secret) {
            if (!input.hasNextLine()) {
                return 0;
            }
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
            if (guess != secret) {
                System.out.println(guess < secret ? "Больше." : "Меньше.");
            }
        }
        System.out.println("Число угадано! Попыток: " + attempts);
        return attempts;
    }
}

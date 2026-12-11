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
        if (input.hasNextInt() && input.nextInt() == secret) {
            System.out.println("Число угадано!");
        }
    }
}

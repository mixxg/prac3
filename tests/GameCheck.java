import java.util.Scanner;

public class GameCheck {
    public static void main(String[] args) {
        try (Scanner input = new Scanner("abc\n0\n101\n10\n90\n50\n")) {
            int attempts = Main.playRound(input, 50);
            if (attempts != 3) {
                throw new AssertionError("Ожидалось три попытки, получено " + attempts);
            }
        }
        try (Scanner input = new Scanner("1\n")) {
            if (Main.playRound(input, 100) != 0) {
                throw new AssertionError("Незавершённый раунд дал результат");
            }
        }
        System.out.println("Проверки GameCheck пройдены.");
    }
}

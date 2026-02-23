import java.util.Random;
import java.util.Scanner;

// Статуси гри
enum GameStatus { WIN, LOSS }

// Запис результату
record GameResult(String playerName, int attempts, GameStatus status) {}

public class SafeCracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Генерація числа від 1 до 10
        int secretCode = random.nextInt(10) + 1;
        int maxAttempts = 3;
        boolean hasWon = false;

        System.out.println("🔐 СЕЙФ ЗАБЛОКОВАНО! У тебе є 3 спроби, щоб вгадати код (1-10).");
        System.out.print("Введи своє ім'я: ");
        String name = scanner.nextLine();

        for (int i = 1; i <= maxAttempts; i++) {
            System.out.print("Спроба №" + i + ". Твій варіант: ");
            int guess = scanner.nextInt();

            if (guess == secretCode) {
                System.out.println("🎊 БУМ! Сейф відчинено! Код дійсно був: " + secretCode);
                hasWon = true;

                // Зберегти результат у Record
                GameResult result = new GameResult(name, i, GameStatus.WIN);
                System.out.println("Дані місії: " + result);
                break;
            } else if (guess < secretCode) {
                System.out.println("❌ Невірно. Код більший за " + guess);
            } else {
                System.out.println("❌ Невірно. Код менший за " + guess);
            }
        }

        if (!hasWon) {
            System.out.println("\n💀 ТИ ПРОГРАВ. Сейф самознищився! Код був: " + secretCode);
            GameResult result = new GameResult(name, maxAttempts, GameStatus.LOSS);
            System.out.println("Дані місії: " + result);
        }

        scanner.close();
    }
}
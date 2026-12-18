package Lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class EasyTask {
    private static int countWords(String line) {
        if (line.isBlank()) {
            return 0;
        }
        String[] words = line.strip().split("\\p{javaWhitespace}+");
        return words.length;
    }

    public static String findLine(String file) throws IOException {
        String bestLine = null;
        int maxWords = 0;

        try (BufferedReader reader = FileManager.openText(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                int words = countWords(line);
                if (bestLine == null || words > maxWords) {
                    bestLine = line;
                    maxWords = words;
                }
            }
        }
        return bestLine;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Шлях до текстового файлу: ");
        String file = scanner.nextLine();

        try {
            String line = findLine(file);
            if (line == null) {
                System.out.println("Файл порожній.");
                return;
            }
            System.out.println("Рядок із найбільшою кількістю слів:");
            System.out.println(line);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не вдалося прочитати файл: " + e.getMessage());
        }
    }
}

package Lab05;

import java.io.FilterReader;
import java.io.FilterWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Scanner;

public class CipherTask {
    public static String encrypt(String text, char key) throws IOException {
        StringWriter result = new StringWriter();
        FilterWriter writer = new FilterWriter(result) {
            @Override
            public void write(int symbol) throws IOException {
                super.write((char) (symbol + key));
            }
        };

        for (char symbol : text.toCharArray()) {
            writer.write(symbol);
        }
        return result.toString();
    }

    public static String decrypt(String text, char key) throws IOException {
        FilterReader reader = new FilterReader(new StringReader(text)) {
            @Override
            public int read() throws IOException {
                int symbol = super.read();
                if (symbol == -1) {
                    return -1;
                }
                return (char) (symbol - key);
            }
        };

        StringBuilder result = new StringBuilder();
        int symbol;
        while ((symbol = reader.read()) != -1) {
            result.append((char) symbol);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть текст: ");
        String text = scanner.nextLine();
        System.out.print("Введіть один символ ключа: ");
        String key = scanner.nextLine();
        if (key.length() != 1) {
            System.out.println("Ключ має складатися з одного символу.");
            return;
        }

        System.out.print("Шлях для збереження шифру: ");
        String file = scanner.nextLine();
        try {
            String encrypted = encrypt(text, key.charAt(0));
            FileManager.save(file, encrypted);
            System.out.println("Зашифровано: " + encrypted);
            String saved = FileManager.load(file);
            System.out.println("Розшифровано з файлу: " + decrypt(saved, key.charAt(0)));
        } catch (IOException | ClassNotFoundException | IllegalArgumentException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }
}

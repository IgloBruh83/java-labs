package Lab06;

import java.util.Arrays;
import java.util.Scanner;

public class HardTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введіть цілі числа через пробіл. Повторні значення ігноруються.");
        int[] values = readNumbers(scanner, "Числа (Enter для прикладу): ");
        if (values.length == 0) {
            values = new int[]{40, 15, 60, 10, 25, 50, 80, 20};
        }

        System.out.println("< - лівий нащадок, > - правий, B - чорний, R - червоний.");
        System.out.println("\nПочатковий порядок:");
        RedBlackTree tree = buildTree(values);
        System.out.println("\nЗа зростанням:");
        Arrays.sort(values);
        buildTree(values);

        System.out.println("\nВидалення з першого дерева.");
        int[] removals = readNumbers(scanner, "Числа для видалення (Enter для завершення): ");
        for (int value : removals) {
            tree.remove(value);
            System.out.println("\nПісля спроби видалити " + value + ":");
            showTree(tree);
        }
    }

    private static int[] readNumbers(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return new int[0];
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return new int[0];
            }
            String[] parts = line.split("\\s+");
            int[] numbers = new int[parts.length];
            try {
                for (int i = 0; i < parts.length; i++) {
                    numbers[i] = Integer.parseInt(parts[i]);
                }
                return numbers;
            } catch (NumberFormatException e) {
                System.out.println("Потрібні цілі числа типу int. Повторіть введення.");
            }
        }
    }

    private static RedBlackTree buildTree(int[] values) {
        System.out.println("Порядок додавання: " + Arrays.toString(values));
        RedBlackTree tree = new RedBlackTree();
        for (int value : values) {
            tree.add(value);
        }
        showTree(tree);
        return tree;
    }

    private static void showTree(RedBlackTree tree) {
        tree.printTree();
        System.out.println("Симетричний обхід: " + tree.inOrder());
    }
}

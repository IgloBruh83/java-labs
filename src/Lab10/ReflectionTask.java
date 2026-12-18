package Lab10;

import java.lang.reflect.Field;
import java.util.Scanner;

public class ReflectionTask {
    private static Field stringField(String name) throws NoSuchFieldException {
        Field field = String.class.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }

    private static void replaceValue(String text, String replacement) throws ReflectiveOperationException {
        Field value = stringField("value");
        if (value.getType() == byte[].class) {
            Field coder = stringField("coder");
            coder.setByte(text, coder.getByte(replacement));
            stringField("hashIsZero").setBoolean(text, false);
        }
        value.set(text, value.get(replacement));
        stringField("hash").setInt(text, 0);
    }

    private static void demonstrate(String text, String replacement) throws ReflectiveOperationException {
        System.out.println("До зміни: " + text);
        replaceValue(text, replacement);
        System.out.println("Після зміни: " + text);
    }

    public static void main(String[] args) throws ReflectiveOperationException {
        if (!String.class.getModule().isOpen("java.lang", ReflectionTask.class.getModule())) {
            System.out.println("Додайте до VM options: --add-opens=java.base/java.lang=ALL-UNNAMED");
            return;
        }

        String literal = "Lab10 literal";
        demonstrate(literal, "Змінений літерал");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть рядок: ");
        String input = new String(scanner.nextLine());
        demonstrate(input, "Новий текст");
    }
}

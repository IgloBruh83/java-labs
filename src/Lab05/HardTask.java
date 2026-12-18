package Lab05;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HardTask {
    public static String readPage(String url) throws IOException {
        URLConnection connection = URI.create(url).toURL().openConnection();
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        try (InputStream input = connection.getInputStream()) {
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    public static Map<String, Integer> countTags(String html) {
        Map<String, Integer> counts = new TreeMap<>();
        html = html.replaceAll("(?s)<!--.*?-->", "");
        html = html.replaceAll("(?is)(<(script|style)\\b[^>]*>).*?</\\2>", "$1");
        Pattern openingTag = Pattern.compile("<([a-zA-Z][\\w:-]*)(?=[\\s/>])");
        Matcher matcher = openingTag.matcher(html);
        while (matcher.find()) {
            String tag = matcher.group(1).toLowerCase(Locale.ROOT);
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }
        return counts;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть URL сторінки (Enter для https://example.com): ");
        String url = scanner.nextLine().trim();
        if (url.isEmpty()) {
            url = "https://example.com";
        }

        try {
            String html = readPage(url);
            Map<String, Integer> counts = countTags(html);
            System.out.println("\nЗа назвою тегу:");
            for (String tag : counts.keySet()) {
                System.out.println(tag + " — " + counts.get(tag));
            }

            var entries = new ArrayList<>(counts.entrySet());
            entries.sort(Map.Entry.comparingByValue());
            System.out.println("\nЗа зростанням частоти:");
            for (var entry : entries) {
                System.out.println(entry.getKey() + " — " + entry.getValue());
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Не вдалося відкрити сторінку: " + e.getMessage());
        }
    }
}

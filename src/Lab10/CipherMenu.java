package Lab10;

import Lab05.CipherTask;
import Lab05.FileManager;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class CipherMenu {
    private static final Logger logger = Logger.getLogger(CipherMenu.class.getName());
    private static final String BUNDLE = "Lab10.resources.location.Messages";
    private final Scanner scanner = new Scanner(System.in);
    private ResourceBundle messages = ResourceBundle.getBundle(BUNDLE, Locale.forLanguageTag("uk"));

    private void configureLogging() {
        logger.setUseParentHandlers(false);
        logger.setLevel(Level.FINE);

        ConsoleHandler console = new ConsoleHandler();
        console.setLevel(Level.INFO);
        logger.addHandler(console);

        try {
            FileHandler file = new FileHandler("Lab10.log", true);
            file.setEncoding("UTF-8");
            file.setFormatter(new SimpleFormatter());
            file.setLevel(Level.FINE);
            logger.addHandler(file);
        } catch (IOException e) {
            logger.severe(messages.getString("logError") + e.getMessage());
        }
    }

    private String read(String key) {
        System.out.print(messages.getString(key) + " ");
        return scanner.nextLine();
    }

    private void selectLanguage() {
        String choice = read("languages").trim();
        switch (choice) {
            case "1" -> messages = ResourceBundle.getBundle(BUNDLE, Locale.forLanguageTag("uk"));
            case "2" -> messages = ResourceBundle.getBundle(BUNDLE, Locale.ENGLISH);
            default -> {
                logger.warning(messages.getString("invalidChoice"));
                return;
            }
        }
        logger.info(messages.getString("languageChanged"));
    }

    private void runCipher() {
        String text = read("text");
        String key = read("key");
        if (key.length() != 1) {
            logger.warning(messages.getString("invalidKey"));
            return;
        }

        String path = read("path");
        try {
            String encrypted = CipherTask.encrypt(text, key.charAt(0));
            logger.fine(messages.getString("saving"));
            FileManager.save(path, encrypted);
            System.out.println(messages.getString("encrypted") + encrypted);

            logger.fine(messages.getString("loading"));
            String saved = FileManager.load(path);
            String decrypted = CipherTask.decrypt(saved, key.charAt(0));
            System.out.println(messages.getString("decrypted") + decrypted);
            logger.info(messages.getString("completed"));
        } catch (IOException | ClassNotFoundException | IllegalArgumentException e) {
            logger.severe(messages.getString("fileError") + e.getMessage());
        }
    }

    private void run() {
        logger.info(messages.getString("started"));
        while (true) {
            String choice = read("menu").trim();
            logger.finer(messages.getString("choice") + choice);
            switch (choice) {
                case "1" -> runCipher();
                case "2" -> selectLanguage();
                case "0" -> {
                    logger.info(messages.getString("finished"));
                    return;
                }
                default -> logger.warning(messages.getString("invalidChoice"));
            }
        }
    }

    public static void main(String[] args) {
        CipherMenu menu = new CipherMenu();
        menu.configureLogging();
        menu.run();
    }
}

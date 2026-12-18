package Lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {
    public static BufferedReader openText(String file) throws IOException {
        return Files.newBufferedReader(Path.of(file));
    }

    public static void save(String file, String text) throws IOException {
        try (ObjectOutputStream output = new ObjectOutputStream(Files.newOutputStream(Path.of(file)))) {
            output.writeObject(text);
        }
    }

    public static String load(String file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(Path.of(file)))) {
            return (String) input.readObject();
        }
    }
}

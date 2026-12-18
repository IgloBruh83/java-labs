package Lab01;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;
import static java.nio.file.StandardWatchEventKinds.ENTRY_CREATE;
import static java.nio.file.StandardWatchEventKinds.ENTRY_MODIFY;
import static java.nio.file.StandardWatchEventKinds.OVERFLOW;

public class HardTask {
    private static final String MODULE_FILE = "TestModule.java";
    private static final String MODULE_CLASS = "Lab01.TestModule";
    private static final Path DEFAULT_SOURCE = Path.of("src", "Lab01", MODULE_FILE);

    public static void main(String[] args) throws IOException, InterruptedException {
        Path source = args.length == 0 ? DEFAULT_SOURCE : Path.of(args[0]);
        source = source.toAbsolutePath().normalize();
        if (!Files.isRegularFile(source)) {
            System.err.println("Source file not found: " + source);
            return;
        }

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        Path directory = source.getParent();
        Path fileName = source.getFileName();

        try (WatchService watcher = source.getFileSystem().newWatchService()) {
            directory.register(watcher, ENTRY_CREATE, ENTRY_MODIFY);
            System.out.println("Watching " + source + " (Ctrl+C to stop)");
            byte[] lastAttempt = reloadIfChanged(compiler, source, null);

            while (true) {
                WatchKey key = watcher.take();
                List<WatchEvent<?>> events = key.pollEvents();
                if (!key.reset()) {
                    System.err.println("Cannot watch the source directory anymore.");
                    return;
                }
                if (sourceMayHaveChanged(events, fileName)) {
                    lastAttempt = reloadIfChanged(compiler, source, lastAttempt);
                }
            }
        }
    }

    private static boolean sourceMayHaveChanged(List<WatchEvent<?>> events, Path fileName) {
        for (WatchEvent<?> event : events) {
            if (event.kind() == OVERFLOW || fileName.equals(event.context())) {
                return true;
            }
        }
        return false;
    }

    private static byte[] reloadIfChanged(JavaCompiler compiler, Path source, byte[] lastAttempt) {
        byte[] current;
        try {
            current = Files.readAllBytes(source);
        } catch (NoSuchFileException exception) {
            return lastAttempt;
        } catch (IOException exception) {
            System.err.println("Cannot read the source: " + exception);
            return lastAttempt;
        }

        if (Arrays.equals(current, lastAttempt)) {
            return lastAttempt;
        }

        String sourceText = new String(current, UTF_8);
        if (sourceText.isBlank()) {
            return lastAttempt;
        }

        try {
            compileAndPrint(compiler, current);
        } catch (IOException | ReflectiveOperationException | LinkageError | RuntimeException exception) {
            System.err.println("Cannot reload the module: " + exception);
        }
        return current;
    }

    private static void compileAndPrint(JavaCompiler compiler, byte[] source)
            throws IOException, ReflectiveOperationException {
        Path build = Files.createTempDirectory("lab1-module-");
        try {
            Path snapshot = build.resolve(MODULE_FILE);
            Files.write(snapshot, source);
            int exitCode = compiler.run(null, System.out, System.err,
                    "-encoding", "UTF-8",
                    "-classpath", build.toString(),
                    "-d", build.toString(),
                    snapshot.toString());
            if (exitCode != 0) {
                System.err.println("Compilation failed. Waiting for the next save.");
                return;
            }

            String classFileName = MODULE_CLASS.replace('.', '/') + ".class";
            Path classFile = build.resolve(classFileName);
            if (!Files.isRegularFile(classFile)) {
                System.err.println("Compilation produced no " + MODULE_CLASS + " class. Waiting for the next save.");
                return;
            }

            ModuleClassLoader loader = new ModuleClassLoader(build);
            Class<?> moduleClass = loader.loadClass(MODULE_CLASS);
            var constructor = moduleClass.getDeclaredConstructor();
            Object module = constructor.newInstance();
            System.out.println(module);
        } finally {
            deleteBuildDirectory(build);
        }
    }

    private static void deleteBuildDirectory(Path build) throws IOException {
        List<Path> pathsToDelete;
        try (var paths = Files.walk(build)) {
            pathsToDelete = paths.sorted(Comparator.reverseOrder()).toList();
        }
        for (Path path : pathsToDelete) {
            Files.deleteIfExists(path);
        }
    }
}

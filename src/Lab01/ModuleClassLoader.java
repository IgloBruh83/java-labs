package Lab01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModuleClassLoader extends ClassLoader {
    private final Path classesDirectory;

    public ModuleClassLoader(Path classesDirectory) {
        super(ClassLoader.getPlatformClassLoader());
        this.classesDirectory = classesDirectory;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        String relativePath = name.replace('.', '/') + ".class";
        Path classFile = classesDirectory.resolve(relativePath);
        byte[] bytecode;
        try {
            bytecode = Files.readAllBytes(classFile);
        } catch (IOException exception) {
            throw new ClassNotFoundException(name, exception);
        }
        return defineClass(name, bytecode, 0, bytecode.length);
    }
}

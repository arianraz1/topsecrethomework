import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileHandler {
    private final Path dataDir;
    private List<Path> files = List.of();

    public FileHandler() {
        this(FileSystems.getDefault().getPath("data"));
    }

    public FileHandler(Path path) {
        this.dataDir = path;
        loadFiles();
    }

    public FileHandler(String path) {
        this(FileSystems.getDefault().getPath("data"));
    }

    public List<Path> getFiles() {
        return List.copyOf(files); // copy of list to prevent tampering with internal data
    }

    public void loadFiles() {
        if (!Files.isDirectory(dataDir)) {
            throw new IllegalStateException("Data directory not found: " + dataDir);
        }

        try (Stream<Path> paths = Files.list(dataDir)) {
            files = paths
                    .filter(Files::isRegularFile)
                    .sorted()
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read data directory", e);
        }
    }
}


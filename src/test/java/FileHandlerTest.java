import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileHandlerTest {

    @TempDir
    Path testDir;

    @Test
    void testDirectoryExists() throws Exception {
        assertTrue(Files.exists(testDir));
        assertTrue(Files.isDirectory(testDir));
    }

    @Test
    void testSetFilesInDirectory() throws IOException {
       Path file1 = testDir.resolve("message.txt");
       Files.writeString(file1, "Hello world");

       Path file2 = testDir.resolve("random.txt");
       Files.writeString(file2, "Random text");

       Path file3 = testDir.resolve("abcdefg");
       Files.writeString(file3, "Random information.");

       FileHandler fileHandler = new FileHandler(testDir);

       List<Path> files = fileHandler.getFiles();
       List<String> expected = new ArrayList<>(List.of("abcdefg", "message.txt", "random.txt"));
       List<String> actual = new ArrayList<>();

       for (Path path : files) actual.add(String.valueOf(path.getFileName()));

       assertEquals(expected, actual);
    }
}
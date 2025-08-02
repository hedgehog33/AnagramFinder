import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FileImporter {
    public static List<String> readFile(String path) {
        try {
            return Files.readAllLines(Paths.get(path));
        } catch (Exception e) {
            return List.of();
        }
    }
}

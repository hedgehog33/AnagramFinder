import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        // Get the Java runtime
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();
        long beforeUsedMem = runtime.totalMemory() - runtime.freeMemory();

        long startImportTime = System.nanoTime();
//        Choose a file to import:
//        List<String> words = FileImporter.readFile("src/sample.txt");
//        List<String> words = FileImporter.readFile("src/words.txt");
        List<String> words = FileImporter.readFile("src/words_10_mil.txt");
        long endImportTime = System.nanoTime();
        System.out.println("Imported words: " + words.size());

        long startProcessTime = System.nanoTime();
        DataProcessor.groupAnagrams(words);
        long endProcessTime = System.nanoTime();

        System.out.println("Import time: " + (endImportTime - startImportTime) / 1_000_000_000.0 + " s");
        System.out.println("Data process time: " + (endProcessTime - startProcessTime) / 1_000_000_000.0 + " s");

        long afterUsedMem = runtime.totalMemory() - runtime.freeMemory();
        long usedMemInBytes = afterUsedMem - beforeUsedMem;
        System.out.println("Memory used: " + usedMemInBytes / (1024 * 1024.0) + " MB");
    }
}
import java.util.*;

public class DataProcessor {
    public static void groupAnagrams(List<String> words) {
        Map<String, List<String>> anagramGroups = new HashMap<>();

        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedWord = new String(chars);

            anagramGroups.computeIfAbsent(sortedWord, k -> new ArrayList<>()).add(word);
        }

        for (List<String> group : anagramGroups.values()) {
            if (!group.isEmpty()) {
                System.out.println(String.join(" ", group));
            }
        }
    }
}

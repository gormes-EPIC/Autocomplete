import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AutocompleteBenchmark {

    public static void main(String[] args) {
        // 1. SETUP DATA
        String filename = "words.txt"; // Ensure this file is in your project root
        List<String> dictionary = loadWords(filename);

        // Define test prefixes (common ones that hit many results)
        String[] prefixes = {"th", "pro", "con", "a", "st", "int", "re", "com", "de"};
        int iterations = 100; // Repeat the test to make the timing noticeable

        System.out.println("Loaded " + dictionary.size() + " words.");
        System.out.println("Starting Benchmark...\n");

        // 2. RUN NAIVE TEST
        NaiveAutocomplete naive = new NaiveAutocomplete();
        runBenchmark("Naive (List)", naive, dictionary, prefixes, iterations);

        // 3. RUN SMART TEST
        SmartAutocomplete smart = new SmartAutocomplete();
        runBenchmark("Smart (Trie)", smart, dictionary, prefixes, iterations);
    }

    private static void runBenchmark(String name, AutocompleteSystem system,
                                     List<String> words, String[] prefixes, int iterations) {
        System.out.println("--- Testing " + name + " ---");

        // Measure Load Time
        long startLoad = System.currentTimeMillis();
        for (String word : words) {
            system.insertWord(word);
        }
        long endLoad = System.currentTimeMillis();
        System.out.println("Loading Time: " + (endLoad - startLoad) + " ms");

        // Measure Search Time
        long startSearch = System.currentTimeMillis();
        long totalMatches = 0;

        for (int i = 0; i < iterations; i++) {
            for (String prefix : prefixes) {
                List<String> results = system.getSuggestions(prefix);
                totalMatches += results.size();
            }
        }

        long endSearch = System.currentTimeMillis();
        System.out.println("Search Time (" + (prefixes.length * iterations) + " lookups): "
                + (endSearch - startSearch) + " ms");
        System.out.println("Total Matches Found: " + totalMatches);
        System.out.println("------------------------------------------------\n");
    }

    private static List<String> loadWords(String filename) {
        List<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    words.add(line.trim().toLowerCase());
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + filename);
            System.err.println("Make sure 'words.txt' is in the project folder.");
            System.exit(1);
        }
        return words;
    }
}
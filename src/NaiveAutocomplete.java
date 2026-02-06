import java.util.ArrayList;
import java.util.List;

public class NaiveAutocomplete implements AutocompleteSystem {

    private List<String> words;

    public NaiveAutocomplete() {
        this.words = new ArrayList<>();
    }

    @Override
    public void insertWord(String word) {
        // O(1) - Just add to the end
        this.words.add(word);
    }

    @Override
    public List<String> getSuggestions(String prefix) {
        // O(N) - Scan the entire list every single time
        List<String> results = new ArrayList<>();
        for (String word : words) {
            if (word.startsWith(prefix)) {
                results.add(word);
            }
        }
        return results;
    }
}
import java.util.List;

public interface AutocompleteSystem {

    // Add a word to the dataset
    void insertWord(String word);

    // Return all words that start with the given prefix
    List<String> getSuggestions(String prefix);
}
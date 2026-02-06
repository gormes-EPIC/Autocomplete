import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class SmartAutocomplete implements AutocompleteSystem {

    // Inner class for the Trie Node
    private class TrieNode {
        // TODO: Define your node structure.
        // Hint: You need a way to store children (Map or Array) 
        // and a boolean to mark the end of a word.

        public TrieNode() {
            // TODO: Initialize your node
        }
    }

    private TrieNode root;

    public SmartAutocomplete() {
        // TODO: Initialize the root
        // this.root = new TrieNode();
    }

    @Override
    public void insertWord(String word) {
        // TODO: Iterate through characters and build nodes
    }

    @Override
    public List<String> getSuggestions(String prefix) {
        // TODO: 1. Traverse down to the node matching the prefix
        // TODO: 2. Perform a DFS/BFS from that node to find all child words
        return new ArrayList<>(); // Placeholder
    }
}
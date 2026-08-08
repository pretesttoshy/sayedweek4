package com.iti.dictionary;

import java.util.*;

/**
 * Simple Word Dictionary Application
 * Stores words in a map organized by their starting letter
 */
public class WordDictionary {
    
    // Map that uses alphabets as keys and sorted collections of words as values
    private Map<Character, TreeSet<String>> wordsMap;
    
    public WordDictionary() {
        wordsMap = new TreeMap<>();
    }
    
    /**
     * Add a word to the dictionary
     * @param word the word to add
     */
    public void addWord(String word) {
        if (word == null || word.trim().isEmpty()) {
            return;
        }
        
        word = word.trim();
        char firstLetter = Character.toLowerCase(word.charAt(0));
        
        if (Character.isLetter(firstLetter)) {
            wordsMap.computeIfAbsent(firstLetter, k -> new TreeSet<>(String.CASE_INSENSITIVE_ORDER))
                    .add(word);
        }
    }
    
    /**
     * Add multiple words from an array
     * @param words array of words to add
     */
    public void addWords(String[] words) {
        for (String word : words) {
            addWord(word);
        }
    }
    
    /**
     * Print all letters and their corresponding words
     */
    public void printAllLettersAndWords() {
        if (wordsMap.isEmpty()) {
            System.out.println("Dictionary is empty.");
            return;
        }
        
        for (Map.Entry<Character, TreeSet<String>> entry : wordsMap.entrySet()) {
            System.out.println("Letter: " + Character.toUpperCase(entry.getKey()));
            for (String word : entry.getValue()) {
                System.out.println("  - " + word);
            }
            System.out.println();
        }
    }
    
    /**
     * Print words for a given letter
     * @param letter the letter to search for
     */
    public void printWordsForLetter(char letter) {
        char lowerLetter = Character.toLowerCase(letter);
        
        if (!wordsMap.containsKey(lowerLetter)) {
            System.out.println("No words found for letter: " + Character.toUpperCase(letter));
            return;
        }
        
        System.out.println("Words starting with '" + Character.toUpperCase(letter) + "':");
        for (String word : wordsMap.get(lowerLetter)) {
            System.out.println("  - " + word);
        }
    }
    
    /**
     * Get words for a given letter
     * @param letter the letter to search for
     * @return sorted set of words, or empty set if none found
     */
    public Set<String> getWordsForLetter(char letter) {
        char lowerLetter = Character.toLowerCase(letter);
        return wordsMap.getOrDefault(lowerLetter, new TreeSet<>());
    }
    
    /**
     * Get the total number of words in the dictionary
     * @return total word count
     */
    public int getTotalWordCount() {
        int count = 0;
        for (TreeSet<String> words : wordsMap.values()) {
            count += words.size();
        }
        return count;
    }
    
    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        WordDictionary dictionary = new WordDictionary();
        
        // Sample words array
        String[] words = {
            "Apple", "Ant", "Aeroplane", "Algorithm", "Android",
            "Banana", "Ball", "Book", "Battery", "Bridge",
            "Cat", "Car", "Computer", "Camera", "Cake",
            "Dog", "Door", "Desk", "Doctor", "Dance",
            "Elephant", "Eagle", "Egg", "Engine", "Energy",
            "Fish", "Flower", "Food", "Friend", "Forest"
        };
        
        // Add words to dictionary
        dictionary.addWords(words);
        
        System.out.println("=== WORD DICTIONARY ===\n");
        System.out.println("Total words: " + dictionary.getTotalWordCount() + "\n");
        
        // Print all letters and words
        System.out.println("--- All Words Organized by Letter ---");
        dictionary.printAllLettersAndWords();
        
        // Print words for specific letters
        System.out.println("--- Specific Letter Searches ---");
        dictionary.printWordsForLetter('A');
        System.out.println();
        dictionary.printWordsForLetter('C');
        System.out.println();
        dictionary.printWordsForLetter('Z'); // Non-existent letter
    }
}

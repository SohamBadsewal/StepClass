import java.util.*;
public class TextProcessor {
    public static String cleanInput(String input) {
        input = input.trim();
        if (!input.isEmpty()) {
            input = input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
        }

        return input;
    }
    public static void analyzeText(String text) {
        // Count words
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        String[] sentences = text.split("[.!?]+");
        int sentenceCount = sentences.length;
        int charCount = text.replace(" ", "").length();
        String longestWord = "";
        for (String word : words) {
            String cleanedWord = word.replaceAll("[^a-zA-Z]", ""); // remove punctuation
            if (cleanedWord.length() > longestWord.length()) {
                longestWord = cleanedWord;
            }
        }
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                c = Character.toLowerCase(c);
                freq.put(c, freq.getOrDefault(c, 0) + 1);
            }
        }
        char mostCommonChar = ' ';
        int maxCount = 0;
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostCommonChar = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        System.out.println("\n=== TEXT ANALYSIS ===");
        System.out.println("Words: " + wordCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Characters (no spaces): " + charCount);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Most common character: '" + mostCommonChar + "' (" + maxCount + " times)");
    }
    public static String[] getWordsSorted(String text) {
        String[] words = text.split("\\s+");
        for (int i = 0; i < words.length; i++) {
            words[i] = words[i].replaceAll("[^a-zA-Z]", "").toLowerCase();
        }
        Arrays.sort(words);
        return words;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String input = scanner.nextLine();
        String cleaned = cleanInput(input);
        analyzeText(cleaned);
        String[] sortedWords = getWordsSorted(cleaned);
        System.out.println("\n=== SORTED WORDS ===");
        for (String word : sortedWords) {
            if (!word.isEmpty()) {
                System.out.println(word);
            }
        }
        System.out.print("\nEnter a word to search: ");
        String searchWord = scanner.nextLine().toLowerCase();
        boolean found = Arrays.asList(sortedWords).contains(searchWord);

        if (found) {
            System.out.println("The word '" + searchWord + "' is present in the text.");
        } else {
            System.out.println("The word '" + searchWord + "' was NOT found in the text.");
        }
        scanner.close();
    }
}

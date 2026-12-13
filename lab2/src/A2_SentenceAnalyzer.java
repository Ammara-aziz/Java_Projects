
import java.util.Scanner;

public class A2_SentenceAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String[] words = sentence.trim().split("\\s+");

        int wordCount = 0;
        String longestWord = "";
        String reversedSentence = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (word.length() == 0) {
                continue;
            }

            wordCount++;

            if (word.length() > longestWord.length()) {
                longestWord = word;
            }

            String reversedWord = "";

            for (int j = word.length() - 1; j >= 0; j--) {
                reversedWord += word.charAt(j);
            }

            if (wordCount > 1) {
                reversedSentence += " ";
            }

            reversedSentence += reversedWord;
        }

        System.out.println("Number of words: " + wordCount);
        System.out.println("Longest word: " + longestWord);
        System.out.println("Reversed words: " + reversedSentence);

        sc.close();
    }
}

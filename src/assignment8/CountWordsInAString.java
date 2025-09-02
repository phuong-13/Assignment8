package assignment8;

import java.util.Scanner;

public class CountWordsInAString {

    public static int countWords(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String[] words = input.trim().split("\\s+");

        return words.length;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        int wordCount = countWords(input);
        System.out.println("The number of words in the string is: " + wordCount);

        scanner.close();
    }
}

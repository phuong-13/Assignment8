package assignment8;

import java.util.Scanner;

public class CreateAnAcronym {

    public static String generateAcronym(String phrase) {
        if (phrase == null || phrase.isEmpty()) {
            return "";
        }

        String[] words = phrase.split(" ");
        StringBuilder acronym = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                acronym.append(Character.toUpperCase(word.charAt(0)));
            }
        }

        return acronym.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a phrase: ");
        String input = scanner.nextLine();

        String acronym = generateAcronym(input);
        System.out.println("Acronym: " + acronym);

        scanner.close();
    }
}

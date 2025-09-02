package assignment8;

import java.util.Scanner;

public class CapitalizeAProperName {

    public static void main(String agr[]) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String input = scanner.nextLine();
        String[] words = input.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                String capitalized = word.substring(0, 1).toUpperCase()
                        + word.substring(1).toLowerCase();

                result.append(capitalized).append(" ");
            }
        }

        System.out.println("Normalized name: " + result.toString().trim());

    }
}

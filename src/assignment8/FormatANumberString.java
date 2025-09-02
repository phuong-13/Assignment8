package assignment8;

import java.util.Scanner;

public class FormatANumberString {

    public static String addThousandsSeparator(String number) {
        StringBuilder sb = new StringBuilder(number);

        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ',');
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string of digits: ");
        String input = scanner.nextLine();

        String result = addThousandsSeparator(input);
        System.out.println("Formatted number: " + result);

        scanner.close();
    }
}

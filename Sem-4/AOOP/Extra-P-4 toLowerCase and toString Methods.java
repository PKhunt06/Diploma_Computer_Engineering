// Extra-P-4 Implements the java program using toLowerCase() and toString() Methods.

import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();

        String lowerCaseString = inputString.toLowerCase();
        System.out.println("Lowercase String: " + lowerCaseString);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        String numberString = Integer.toString(number);
        System.out.println("Integer to String: " + numberString);

        scanner.close();
    }
}

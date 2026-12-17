// P-4-D Write a java program to demonstrate use of “String” class methods

import java.util.Scanner;

public class prac4d {
    public static void main(String[] args) {
        String str = "Hella World!";

        System.out.println("Length of string : " + str.length());

        System.out.println("Character at index 5 : " + str.charAt(5));

        System.out.println("Check if string contains 'a' : " + str.contains("a"));

        System.out.println("Replacing 'a' with 'o' = " + str.replace('a', 'o'));

        String[] str2 = str.split(" ");

        for (String word : str2) {
            System.out.println(word);
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a float value: ");
        float num = sc.nextFloat();

        String format = String.format("%.2f", num);

        System.out.println("Formatted string is " + format);

        sc.close();
    }
}

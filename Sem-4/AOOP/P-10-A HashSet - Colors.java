// P-10-A Write a program in Java to create a new HashSet, add colors(in string form) and iterate through all elements using for-each loop to display the collection.

import java.util.HashSet;

public class ColorHashSet {
    public static void main(String[] args) {
        HashSet<String> colors = new HashSet<>();

        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Yellow");
        colors.add("Purple");

        System.out.println("Colors in the HashSet:");

        for (String color : colors) {
            System.out.println(color);
        }
    }
}

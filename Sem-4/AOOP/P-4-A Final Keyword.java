// P-4-A Write a program in Java to demonstrate the use of "final" keyword.

import java.util.Scanner;

public class P4A {
    public static void main(String[] args) {
        float r, area;
        final float PI = 3.14f;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Radius :");
        r = sc.nextFloat();

        area = PI * r * r;

        System.out.println("Area : " + area);

        sc.close();
    }
}

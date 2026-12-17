// P-3-B Write a program in Java which has a class Rectangle having two instance variables height and weight. Initialize the class using constructor.

import java.util.Scanner;

class Rectangle {
    int h, w;

    public Rectangle(int a, int b) {
        h = a;
        w = b;
    }

    public int Rectarea() {
        return h * w;
    }
}

public class P3B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter height of rectangle :-");
        int h = sc.nextInt();

        System.out.println("Enter the width of rectangle :-");
        int w = sc.nextInt();

        Rectangle obj = new Rectangle(h, w);

        System.out.println("Area = " + obj.Rectarea());

        sc.close();
    }
}

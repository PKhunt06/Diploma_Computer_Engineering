// P-4-B Write a program in Java which has a class Shape having 2 overloaded methods area(float radius) and 
//       area(float length, float width). Display the area of circle and rectangle using overloaded methods.

import java.util.Scanner;

class Shape {
    public float area(float radius) {
        float pi = 3.14f;
        return pi * radius * radius;
    }

    public float area(float length, float breadth) {
        return length * breadth;
    }
}

public class p4b {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Shape obj = new Shape();

            System.out.println("Enter radius of circle :");
            float r = sc.nextFloat();

            System.out.println("Enter length and breadth of rectangle :");
            float l = sc.nextFloat();
            float b = sc.nextFloat();

            System.out.println("Area of Circle : " + obj.area(r));
            System.out.println("Area of Rectangle : " + obj.area(l, b));
        }
    }
}

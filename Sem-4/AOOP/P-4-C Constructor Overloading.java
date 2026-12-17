// P-4-C Write a program in Java to demonstrate the constructor overloading.

import java.util.Scanner;

class Area {
    public void area(float radius) {
        float pi = 3.14f;
        System.out.println("Area of circle: " + pi * radius * radius);
    }

    public void area(float length, float breadth) {
        System.out.println("Area of rectangle: " + length * breadth);
    }
}

public class p4c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Area obj = new Area();

        System.out.println("Enter radius of circle:");
        float r = sc.nextFloat();

        System.out.println("Enter length and breadth of rectangle:");
        float l = sc.nextFloat();
        float b = sc.nextFloat();

        obj.area(r);
        obj.area(l, b);

        sc.close();
    }
}

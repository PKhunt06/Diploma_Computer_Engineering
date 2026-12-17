// P-5-C Write a program in Java to demonstrate hierarchical inheritance.

import java.util.Scanner;

class Shape {
    double length, breadth;

    void getData(double l, double b) {
        length = l;
        breadth = b;
    }
}

class Rectangle extends Shape {
    void area() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}

class Triangle extends Shape {
    void area() {
        System.out.println("Triangle Area: " + (0.5 * length * breadth));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Rectangle rect = new Rectangle();

        System.out.print("Enter length and breadth of rectangle: ");
        rect.getData(scanner.nextDouble(), scanner.nextDouble());

        rect.area();

        Triangle tri = new Triangle();

        System.out.print("Enter base and height of triangle: ");
        tri.getData(scanner.nextDouble(), scanner.nextDouble());

        tri.area();

        scanner.close();
    }
}

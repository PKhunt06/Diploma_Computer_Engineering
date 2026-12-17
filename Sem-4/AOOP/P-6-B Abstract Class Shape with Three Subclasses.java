// P-6-B Write a program in Java which has an abstract class Shape having three subclasses: Triangle, Rectangle, and Circle.

import java.util.Scanner;

abstract class Shape {
    abstract void area();
}

class Triangle extends Shape {
    int base, height;

    public Triangle(int base, int height) {
        this.base = base;
        this.height = height;
    }

    public void area() {
        System.out.println("Area of triangle : " + (base * height) / 2);
    }
}

class Rectangle extends Shape {
    int length, width;

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public void area() {
        System.out.println("Area of rectangle : " + length * width);
    }
}

class Circle extends Shape {
    float radius;

    Circle(float radius) {
        this.radius = radius;
    }

    public void area() {
        System.out.println("Area of circle : " + 3.14 * radius * radius);
    }
}

public class P6B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter height : ");
        int h = sc.nextInt();

        System.out.println("Enter base : ");
        int b = sc.nextInt();

        System.out.println("Enter length : ");
        int l = sc.nextInt();

        System.out.println("Enter width : ");
        int w = sc.nextInt();

        System.out.println("Enter radius : ");
        float r = sc.nextFloat();

        Triangle obj1 = new Triangle(b, h);
        obj1.area();

        Rectangle obj2 = new Rectangle(l, w);
        obj2.area();

        Circle obj3 = new Circle(r);
        obj3.area();

        sc.close();
    }
}

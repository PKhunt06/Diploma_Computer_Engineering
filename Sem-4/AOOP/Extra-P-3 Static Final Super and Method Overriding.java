// Extra-P-3 Write a program in Java to demonstrate Static, Final, Super Keyword and method overriding.

class Shape {
    static void staticMethod() {
        System.out.println("This is a static method in Shape class.");
    }

    final String shapeType = "Generic Shape";

    final void displayShapeType() {
        System.out.println("Shape Type: " + shapeType);
    }

    void draw() {
        System.out.println("Drawing a shape");
    }

    Shape() {
        System.out.println("Shape constructor called.");
    }

    void callSuperConstructor() {
        super.toString();
    }
}

class Circle extends Shape {
    Circle() {
        super();
        System.out.println("Circle constructor called.");
    }

    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }

    static void staticMethod() {
        System.out.println("This is a static method in Circle class.");
    }
}

public class Demo {
    public static void main(String[] args) {
        Shape.staticMethod();
        Circle.staticMethod();

        Shape myShape = new Shape();
        myShape.draw();

        Shape myCircle = new Circle();
        myCircle.draw();

        System.out.println("Shape Type: " + myShape.shapeType);
        myShape.displayShapeType();

        myCircle.callSuperConstructor();
    }
}

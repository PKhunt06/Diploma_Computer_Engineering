// P-5-B Write a program in Java to demonstrate multilevel inheritance

import java.util.Scanner;

class A {
    int num1;
}

class B extends A {
    int num2;
}

class C extends B {
    void subtract() {
        System.out.println("Subtraction Result: " + (num1 - num2));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        C obj = new C();

        System.out.print("Enter first number: ");
        obj.num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        obj.num2 = scanner.nextInt();

        obj.subtract();

        scanner.close();
    }
}

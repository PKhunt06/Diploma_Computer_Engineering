// P-6-E Write a program in Java to demonstrate use of package.

package myPackage;

public class P6E {
    public void display() {
        System.out.println("Welcome to Java Package!");
    }

    public static void main(String[] args) {
        P6E obj = new P6E();
        obj.display();
    }
}

// P-6-D Write a program in Java to demonstrate use of final Class.

File 1: MyClass.java

package myPackage;

public class MyClass {
    public void display() {
        System.out.println("Hello from MyClass in mypackage!");
    }
}


File 2: P6D.java

import myPackage.MyClass;

public class P6D {
    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.display();
    }
}

// P-6-A Write a program in Java to implement multiple inheritance using interfaces.

class Parent1 {
    int x = 10;
    int y = 15;
}

interface Parent2 {
    void display_x();
    void display_y();
}

class child extends Parent1 implements Parent2 {
    public void display_x() {
        System.out.println("Enter value of X : " + x);
    }

    public void display_y() {
        System.out.println("Enter value of Y : " + y);
    }
}

public class P6A {
    public static void main(String[] args) {
        child obj = new child();

        obj.display_x();
        obj.display_y();
    }
}

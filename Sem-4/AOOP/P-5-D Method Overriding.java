// P-5-D Write a program in Java to demonstrate method overriding.

class parentClass {
    protected void show() {
        System.out.println("This is parent class called...");
    }
}

class childClass extends parentClass {
    public void show() {
        System.out.println("This is child class called......");
    }
}

public class Main {
    public static void main(String[] args) {
        childClass obj = new childClass();
        obj.show();
    }
}

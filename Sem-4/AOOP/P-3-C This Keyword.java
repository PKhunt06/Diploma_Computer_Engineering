// P-3-C Write a program in Java demonstrate the use of “this” keyword.

class Main {
    int x;

    public Main(int x) {
        this.x = x;
    }
}

public class P3C {
    public static void main(String[] args) {
        Main obj = new Main(6);

        System.out.println("Value of x = " + obj.x);
    }
}

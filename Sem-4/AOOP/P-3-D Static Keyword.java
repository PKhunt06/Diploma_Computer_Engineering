// P-3-D Write a program in Java to demonstrate the use of “static” keyword.

public class P3D {
    static int count = 0;

    P3D() {
        count++;
        System.out.println(count);
    }

    public static void main(String args[]) {
        new P3D();
        new P3D();
        new P3D();
    }
}

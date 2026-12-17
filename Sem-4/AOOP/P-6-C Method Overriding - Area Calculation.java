// P-6-C Define method area() in the abstract class Shape and override area() method tocalculate the area.

final class FinalClass {
    private int value1;
    private int value2;

    public FinalClass(int value1, int value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public void displayValues() {
        System.out.println("Value 1: " + value1);
        System.out.println("Value 2: " + value2);
    }
}

public class P6C {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass(10, 20);
        obj.displayValues();
    }
}

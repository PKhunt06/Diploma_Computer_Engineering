// P-1-C Write a program in Java to reverse the digits of a number using while loop

class Main {
    public static void main(String[] args) {
        int num = 54321;
        int reverse = 0;

        System.out.println("Original number: " + num);

        while (num != 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reverse number: " + reverse);
    }
}

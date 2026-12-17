// P-2-B Write a program in Java to generate first N prime numbers.

import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int i, n, p, count, flag;

        System.out.println("Enter the number of prime terms you want!");
        n = sc.nextInt();

        System.out.println("First " + n + " prime numbers are :-");

        p = 2;
        i = 1;

        while (i <= n) {
            flag = 1;

            for (count = 2; count <= p - 1; count++) {
                if (p % count == 0) {
                    flag = 0;
                    break;
                }
            }

            if (flag == 1) {
                System.out.print(p + " ");
                i++;
            }

            p++;
        }

        sc.close();
    }
}

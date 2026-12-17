// P-3-A Write a program in Java which has a class Student having two instance variables enrollment No and name. Create 3 objects of Student class in main method and display student’s name.

import java.util.Scanner;

class Student {
    Scanner sc = new Scanner(System.in);

    int Enroll_No;
    String Name;

    void getData() {
        System.out.println("Enter Enrollment No. :");
        Enroll_No = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name of Student : ");
        Name = sc.nextLine();
    }

    void showData() {
        System.out.println("Enrollment No. : " + Enroll_No);
        System.out.println("Name : " + Name);
    }
}

public class P3A {
    public static void main(String[] args) {
        Student S1 = new Student();
        Student S2 = new Student();
        Student S3 = new Student();

        S1.getData();
        S2.getData();
        S3.getData();

        S1.showData();
        S2.showData();
        S3.showData();
    }
}

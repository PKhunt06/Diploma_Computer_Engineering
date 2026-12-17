// P-10-B Write a Java program to create a new HashMap, add 5 students’data (enrolment no and name). retrieve and display the student’s name from HashMap using enrolment no.

import java.util.HashMap;
import java.util.Scanner;

public class StudentHashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();

        students.put(1, "Manthan");
        students.put(2, "Parikshit");
        students.put(3, "Charlie");
        students.put(4, "David");
        students.put(5, "Bob");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the enrolment number to search for the student's name: ");
        int enrolmentNo = scanner.nextInt();

        if (students.containsKey(enrolmentNo)) {
            String studentName = students.get(enrolmentNo);

            System.out.println("Student with enrolment number " + enrolmentNo + " is: "
                    + studentName);
        } else {
            System.out.println("Student with enrolment number " + enrolmentNo + " not found.");
        }

        scanner.close();
    }
}

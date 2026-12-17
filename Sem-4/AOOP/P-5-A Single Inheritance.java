// P-5-A Write a program in Java to demonstrate single inheritance

import java.util.Scanner;

class Student {
    protected String name;
    protected String enrollmentNo;
    protected String subject;
    protected String subjectCode;
    protected int subjectMarks;

    public Student(String name, String enrollmentNo, String subject, String subjectCode, int subjectMarks) {
        this.name = name;
        this.enrollmentNo = enrollmentNo;
        this.subject = subject;
        this.subjectCode = subjectCode;
        this.subjectMarks = subjectMarks;
    }

    protected String getName() {
        return name;
    }

    protected String getEnrollmentNo() {
        return enrollmentNo;
    }

    protected String getSubject() {
        return subject;
    }

    protected String getSubjectCode() {
        return subjectCode;
    }

    protected int getSubjectMarks() {
        return subjectMarks;
    }
}

class Enrollment extends Student {
    public Enrollment(String name, String enrollmentNo, String subject, String subjectCode, int subjectMarks) {
        super(name, enrollmentNo, subject, subjectCode, subjectMarks);
    }

    public void displayDetails() {
        System.out.println("Student Name: " + getName());
        System.out.println("Enrollment Number: " + getEnrollmentNo());
        System.out.println("Subject Name: " + getSubject());
        System.out.println("Subject Code: " + getSubjectCode());
        System.out.println("Subject Marks: " + getSubjectMarks());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.println("Enter Enrollment Number: ");
        String enrollmentNo = scanner.nextLine();

        System.out.println("Enter Subject Name: ");
        String subject = scanner.nextLine();

        System.out.println("Enter Subject Code: ");
        String subjectCode = scanner.nextLine();

        System.out.println("Enter Subject Marks: ");
        int subjectMarks = scanner.nextInt();

        System.out.println(" --------------------------- ");

        Enrollment studentEnrollment = new Enrollment(
                name, enrollmentNo, subject, subjectCode, subjectMarks
        );

        studentEnrollment.displayDetails();

        scanner.close();
    }
}

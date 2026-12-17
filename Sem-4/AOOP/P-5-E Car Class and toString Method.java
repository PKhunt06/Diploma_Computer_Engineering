// P-5-E Write a program in Java which has a class Car having two instance variables topSpeed and name. Override toString() method in Car class. 
//       Create 3 instances of Car class and print the instances.

import java.util.Scanner;

class Car {
    private String name;
    private int topSpeed;

    public Car(String name, int topSpeed) {
        this.name = name;
        this.topSpeed = topSpeed;
    }

    public String toString() {
        return "Car: " + name + ", Top Speed: " + topSpeed + " km/h";
    }
}

public class P5E {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Car[] cars = new Car[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter car " + (i + 1) + " name: ");
            String name = input.nextLine();

            System.out.print("Enter top speed (km/h) of car " + (i + 1) + ": ");
            int topSpeed = input.nextInt();
            input.nextLine();

            cars[i] = new Car(name, topSpeed);
        }

        for (Car car : cars) {
            System.out.println(car);
        }

        input.close();
    }
}

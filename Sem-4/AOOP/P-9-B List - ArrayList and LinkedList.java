// P-9-B Write a program in Java to demonstrate use of List.
//       1) Create ArrayList and add weekdays (in string form)
//       2) Create LinkedList and add months (in string form) Display.

Code - 1 :-

import java.util.ArrayList;

public class WeekdaysArrayList {
    public static void main(String[] args) {
        ArrayList<String> weekdays = new ArrayList<>();

        weekdays.add("Monday");
        weekdays.add("Tuesday");
        weekdays.add("Wednesday");
        weekdays.add("Thursday");
        weekdays.add("Friday");
        weekdays.add("Saturday");
        weekdays.add("Sunday");

        System.out.println("Weekdays (ArrayList):");

        for (String day : weekdays) {
            System.out.println(day);
        }
    }
}




Code - 2 :-

import java.util.LinkedList;

public class MonthsLinkedList {
    public static void main(String[] args) {
        LinkedList<String> months = new LinkedList<>();

        months.add("January");
        months.add("February");
        months.add("March");
        months.add("April");
        months.add("May");
        months.add("June");
        months.add("July");
        months.add("August");
        months.add("September");
        months.add("October");
        months.add("November");
        months.add("December");

        System.out.println("Months (LinkedList):");

        for (String month : months) {
            System.out.println(month);
        }
    }
}

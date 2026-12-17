// P-9-A Write a program in Java to perform read and write operations on a Text file.

import java.io.*;
import java.util.Scanner;

public class FileReadWrite {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the file path: ");
        String filePath = scanner.nextLine();

        System.out.println("Enter the content to write to the file (type 'end' to stop):");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            String input;

            while (!(input = scanner.nextLine()).equalsIgnoreCase("end")) {
                writer.write(input);
                writer.newLine();
            }

            writer.flush();
            System.out.println("Data has been written to the file.");

        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            System.out.println("Data read from the file:");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("An error occurred while reading from the file.");
            e.printStackTrace();
        }

        scanner.close();
    }
}

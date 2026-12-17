// Extra-P-6 write a program which reads byte from file

import java.io.FileInputStream;
import java.io.IOException;

public class FileByteReader {
    public static void main(String[] args) {
        String fileName = "output.txt";

        try (FileInputStream fis = new FileInputStream(fileName)) {
            int byteData;

            while ((byteData = fis.read()) != -1) {
                System.out.print((char) byteData);
            }
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

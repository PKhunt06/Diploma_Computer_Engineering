// Extra-P-5 write a program which create file and write byte into that file.

import java.io.FileOutputStream;
import java.io.IOException;

public class FileByteWriter {
    public static void main(String[] args) {
        String fileName = "output.txt";

        byte[] data = {72, 101, 108, 108, 111, 44, 32, 87, 111, 114, 108, 100, 33};

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write(data);

            System.out.println("Data written successfully to " + fileName);
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

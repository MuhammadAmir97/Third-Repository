import java.io.*;

public class Example1 {
    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }

    public static void readFile()throws IOException
    {
        throw new IOException("File not found");
    }
}
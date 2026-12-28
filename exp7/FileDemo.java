import java.io.*;
import java.util.Scanner;

// Exp 7: File Handling
public class FileDemo {
    public static void main(String[] args) throws IOException {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 7: File Handling\n");
        File f = new File("sample.txt");
        try (PrintWriter w = new PrintWriter(new FileWriter(f))) {
            w.println("Object oriented programming");
            w.println("Java file handling example");
        }
        System.out.println("File written: " + f.getName() + " (" + f.length() + " bytes)");
        int lines = 0, words = 0;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println("Read: " + line);
                lines++;
                words += line.split("\\s+").length;
            }
        }
        System.out.println("Lines = " + lines + ", Words = " + words);
    }
}

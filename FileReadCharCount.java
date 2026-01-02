import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class FileReadCharCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name (with path if needed): ");
        String fileName = sc.nextLine();

        int ch;
        int count = 0;

        try {
            FileReader fr = new FileReader(fileName);

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch); // print each character
                count++;
            }

            fr.close();
            System.out.println("\n\nTotal number of characters: " + count);

        } catch (IOException e) {
            System.out.println("Error: File not found or cannot be read.");
        }

        sc.close();
    }
}

import java.util.Scanner;

interface StringOperation {
    String operate(String str);
}

public class LambdaStringDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        // Lambda expressions
        StringOperation toUpperCase = s -> s.toUpperCase();
        StringOperation toLowerCase = s -> s.toLowerCase();
        StringOperation reverseString = s -> new StringBuilder(s).reverse().toString();

        // Applying lambda expressions
        System.out.println("Uppercase: " + toUpperCase.operate(input));
        System.out.println("Lowercase: " + toLowerCase.operate(input));
        System.out.println("Reversed: " + reverseString.operate(input));

        sc.close();
    }
}

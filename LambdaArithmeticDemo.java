import java.util.Scanner;

interface ArithmeticOperation {
    double operate(double a, double b);
}

public class LambdaArithmeticDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        // Lambda expressions
        ArithmeticOperation add = (x, y) -> x + y;
        ArithmeticOperation subtract = (x, y) -> x - y;
        ArithmeticOperation multiply = (x, y) -> x * y;
        ArithmeticOperation divide = (x, y) -> {
            if (y == 0)
                return 0;
            return x / y;
        };

        // Applying lambda expressions
        System.out.println("Addition: " + add.operate(a, b));
        System.out.println("Subtraction: " + subtract.operate(a, b));
        System.out.println("Multiplication: " + multiply.operate(a, b));
        System.out.println("Division: " + divide.operate(a, b));

        sc.close();
    }
}

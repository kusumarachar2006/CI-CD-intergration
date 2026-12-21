
public class App {

    static double add(double a, double b) {
        return a + b;
    }

    static double subtract(double a, double b) {
        return a - b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    static void runTests() {

        if (add(20, 10) != 30)
            throw new AssertionError("Addition failed");

        if (subtract(20, 10) != 10)
            throw new AssertionError("Subtraction failed");

        if (multiply(5, 4) != 20)
            throw new AssertionError("Multiplication failed");

        if (divide(20, 5) != 4)
            throw new AssertionError("Division failed");

        System.out.println("All test cases passed!");
    }

    public static void main(String[] args) {

        if (args.length > 0 && args[0].equals("test")) {
            System.out.println("Executing automated tests...");
            runTests();
            return;
        }

        double a = 25;
        double b = 5;

        System.out.println("===== STUDENT CALCULATOR =====");
        System.out.println("First Number: " + a);
        System.out.println("Second Number: " + b);

        System.out.println("Addition: " + add(a, b));
        System.out.println("Subtraction: " + subtract(a, b));
        System.out.println("Multiplication: " + multiply(a, b));
        System.out.println("Division: " + divide(a, b));

        System.out.println("Calculator executed successfully!");
    }
}

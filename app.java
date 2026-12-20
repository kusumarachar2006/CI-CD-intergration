

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void runTests() {

        if (add(20, 20) != 40)
            throw new AssertionError("Addition test failed");

        if (subtract(20, 10) != 10)
            throw new AssertionError("Subtraction test failed");

        if (multiply(5, 4) != 20)
            throw new AssertionError("Multiplication test failed");

        System.out.println("All test cases passed!");
    }

    public static void main(String[] args) {

        System.out.println("Student Calculator Application");

        System.out.println("Addition: " + add(10, 40));
        System.out.println("Subtraction: " + subtract(20, 10));
        System.out.println("Multiplication: " + multiply(5, 4));

        if (args.length > 0 && args[0].equals("test")) {
            System.out.println("Executing automated tests...");
            runTests();
        }
    }
}

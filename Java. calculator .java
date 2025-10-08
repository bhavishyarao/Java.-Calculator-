import java.util.Scanner;

// Calculator Class
class Calculator {

    // Overloaded add methods
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Subtract method
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiply method
    public double multiply(double a, double b) {
        return a * b;
    }

    // Divide method with exception handling
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Division by zero is not allowed.");
        }
        return (double) a / b;
    }
}

// User Interface Class
class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Calculator calculator = new Calculator();

    public void performAddition() {
        System.out.println("Choose Addition Type:");
        System.out.println("1. Two Integers");
        System.out.println("2. Two Doubles");
        System.out.println("3. Three Integers");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter two integers: ");
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                System.out.println("Result: " + calculator.add(a, b));
                break;
            case 2:
                System.out.print("Enter two doubles: ");
                double x = scanner.nextDouble();
                double y = scanner.nextDouble();
                System.out.println("Result: " + calculator.add(x, y));
                break;
            case 3:
                System.out.print("Enter three integers: ");
                int p = scanner.nextInt();
                int q = scanner.nextInt();
                int r = scanner.nextInt();
                System.out.println("Result: " + calculator.add(p, q, r));
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    public void performSubtraction() {
        System.out.print("Enter two integers: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Result: " + calculator.subtract(a, b));
    }

    public void performMultiplication() {
        System.out.print("Enter two doubles: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        System.out.println("Result: " + calculator.multiply(a, b));
    }

    public void performDivision() {
        try {
            System.out.print("Enter two integers: ");
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            System.out.println("Result: " + calculator.divide(a, b));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    public void mainMenu() {
        int choice;
        do {
            System.out.println("\nWelcome to the Calculator Application!");
            System.out.println("1. Add Numbers");
            System.out.println("2. Subtract Numbers");
            System.out.println("3. Multiply Numbers");
            System.out.println("4. Divide Numbers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1: performAddition(); break;
                case 2: performSubtraction(); break;
                case 3: performMultiplication(); break;
                case 4: performDivision(); break;
                case 5: System.out.println("Exiting... Thank you!"); break;
                default: System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 5);
    }
}

// Main Class
public class CalculatorApp {
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.mainMenu();
    }
}
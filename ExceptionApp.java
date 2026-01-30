public class ExceptionApp {

    // Method to validate age
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        System.out.println("Age validated successfully.");
    }

    public static void main(String[] args) {

        System.out.println("---- Exception Handling Demo ----");

        // 1. Runtime Exception handling
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Runtime Exception: Division by zero.");
        }

        // 2. Custom Exception handling
        try {
            validateAge(16);
        } catch (InvalidAgeException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        }

        // 3. Checked Exception handling
        try {
            FileService.readFile("sample.txt");
        } catch (Exception e) {
            System.out.println("Checked Exception: File not found.");
        }

        // 4. Finally block demonstration
        finally {
            System.out.println("Execution completed safely.");
        }
    }
}

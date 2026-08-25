// Q7: Demonstrate the difference between try-catch and try-catch-finally
// by dividing two numbers and handling ArithmeticException.
public class Q7_TryCatchVsTryCatchFinally {

    static void divideWithTryCatch(int a, int b) {
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("try-catch caught: " + e.getMessage());
        }
        // no finally here - nothing guaranteed to run after
    }

    static void divideWithTryCatchFinally(int a, int b) {
        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("try-catch-finally caught: " + e.getMessage());
        } finally {
            // finally ALWAYS runs, whether an exception occurred or not,
            // useful for cleanup (closing files, releasing resources, etc.)
            System.out.println("finally block executed (cleanup step).");
        }
    }

    public static void main(String[] args) {
        System.out.println("-- Using try-catch --");
        divideWithTryCatch(10, 0);

        System.out.println("\n-- Using try-catch-finally --");
        divideWithTryCatchFinally(10, 0);
    }
}

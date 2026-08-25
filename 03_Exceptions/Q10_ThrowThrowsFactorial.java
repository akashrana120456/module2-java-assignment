// Q10: Demonstrate "throw" and "throws" in a factorial-calculating program.
// Throws an exception if the input number is negative.
public class Q10_ThrowThrowsFactorial {

    // "throws" declares that this method may propagate an IllegalArgumentException
    static long factorial(int n) throws IllegalArgumentException {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers: " + n);
            // "throw" is the statement that actually raises the exception
        }
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int[] testValues = { 5, -3 };
        for (int n : testValues) {
            try {
                System.out.println(n + "! = " + factorial(n));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

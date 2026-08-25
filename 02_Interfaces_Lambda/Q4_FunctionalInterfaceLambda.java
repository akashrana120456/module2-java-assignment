// Q4: Define a functional interface Calculator with a method int compute(int a, int b).
// Use lambda expressions to provide implementations for addition, subtraction, and multiplication.
public class Q4_FunctionalInterfaceLambda {

    @FunctionalInterface
    interface Calculator {
        int compute(int a, int b);
    }

    public static void main(String[] args) {
        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;

        System.out.println("Addition: 10 + 5 = " + addition.compute(10, 5));
        System.out.println("Subtraction: 10 - 5 = " + subtraction.compute(10, 5));
        System.out.println("Multiplication: 10 * 5 = " + multiplication.compute(10, 5));
    }
}

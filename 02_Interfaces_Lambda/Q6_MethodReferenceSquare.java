// Q6: Implement a method reference to find the square of a number using a static method.
import java.util.function.Function;

public class Q6_MethodReferenceSquare {

    static int square(int x) {
        return x * x;
    }

    public static void main(String[] args) {
        // method reference to the static "square" method
        Function<Integer, Integer> squareFn = Q6_MethodReferenceSquare::square;

        System.out.println("Square of 7 = " + squareFn.apply(7));
        System.out.println("Square of 12 = " + squareFn.apply(12));
    }
}

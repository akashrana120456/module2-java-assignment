// Q1 (continued): Demonstrate the use of the "utilities" package in another class.
import utilities.MathUtils; // importing a class from a custom package

public class Q1_Demo {
    public static void main(String[] args) {
        int result = MathUtils.add(15, 27);
        System.out.println("15 + 27 = " + result);
    }
}

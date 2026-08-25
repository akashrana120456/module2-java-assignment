// Q3: Import classes from java.util and use ArrayList to store and display integers.
import java.util.ArrayList;

public class Q3_ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("ArrayList contents: " + numbers);
        System.out.println("Size: " + numbers.size());

        for (int num : numbers) {
            System.out.println("Value: " + num);
        }
    }
}

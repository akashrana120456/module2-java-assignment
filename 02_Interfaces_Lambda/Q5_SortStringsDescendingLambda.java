// Q5: Sort a list of strings in descending order using a lambda expression.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Q5_SortStringsDescendingLambda {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Banana", "Apple", "Mango", "Cherry"));

        // lambda expression used as the Comparator
        names.sort((a, b) -> b.compareTo(a));

        System.out.println("Sorted in descending order: " + names);
    }
}

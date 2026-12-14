import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> unique = new LinkedHashSet<>();

        for (int number : numbers) {
            unique.add(number);
        }

        System.out.println("Array without duplicates: " + unique);
    }
}

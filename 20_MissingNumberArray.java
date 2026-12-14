public class MissingNumberArray {
    public static void main(String[] args) {
        // Array contains numbers from 1 to 5, with one number missing.
        int[] numbers = {1, 2, 4, 5};
        int n = 5;

        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int number : numbers) {
            actualSum += number;
        }

        System.out.println("Missing number: " + (expectedSum - actualSum));
    }
}

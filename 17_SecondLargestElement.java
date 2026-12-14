public class SecondLargestElement {
    public static void main(String[] args) {
        int[] numbers = {10, 5, 20, 8, 20, 15};
        Integer largest = null;
        Integer secondLargest = null;

        for (int number : numbers) {
            if (largest == null || number > largest) {
                if (largest == null || number != largest) secondLargest = largest;
                largest = number;
            } else if (number < largest &&
                       (secondLargest == null || number > secondLargest)) {
                secondLargest = number;
            }
        }

        if (secondLargest == null) {
            System.out.println("No distinct second-largest element.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }
    }
}

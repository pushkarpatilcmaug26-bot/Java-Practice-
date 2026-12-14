public class PrimesInRange {
    public static void main(String[] args) {
        int start = 1, end = 50;

        for (int number = start; number <= end; number++) {
            boolean isPrime = number > 1;

            for (int i = 2; i <= number / i; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) System.out.print(number + " ");
        }
    }
}

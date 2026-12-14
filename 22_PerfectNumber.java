public class PerfectNumber {
    public static void main(String[] args) {
        int number = 28;
        int sum = 0;

        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        System.out.println(number + (sum == number && number > 0
                ? " is a perfect number." : " is not a perfect number."));
    }
}

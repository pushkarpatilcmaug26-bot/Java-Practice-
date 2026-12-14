public class SumOfDigits {
    public static void main(String[] args) {
        int number = 12345;
        int temp = Math.abs(number);
        int sum = 0;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        System.out.println("Sum of digits: " + sum);
    }
}

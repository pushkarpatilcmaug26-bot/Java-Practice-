public class CountDigits {
    public static void main(String[] args) {
        int number = 123450;
        int temp = Math.abs(number);
        int count = (temp == 0) ? 1 : 0;

        while (temp > 0) {
            count++;
            temp /= 10;
        }

        System.out.println("Number of digits: " + count);
    }
}

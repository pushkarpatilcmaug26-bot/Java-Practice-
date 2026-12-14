public class GCD {
    public static void main(String[] args) {
        int a = 36, b = 60;
        int x = Math.abs(a), y = Math.abs(b);

        while (y != 0) {
            int remainder = x % y;
            x = y;
            y = remainder;
        }

        System.out.println("GCD of " + a + " and " + b + " = " + x);
    }
}

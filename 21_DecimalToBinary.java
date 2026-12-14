public class DecimalToBinary {
    public static void main(String[] args) {
        int number = 25;
        int temp = number;
        String binary = "";

        if (temp == 0) binary = "0";

        while (temp > 0) {
            binary = (temp % 2) + binary;
            temp /= 2;
        }

        System.out.println("Binary of " + number + " = " + binary);
    }
}

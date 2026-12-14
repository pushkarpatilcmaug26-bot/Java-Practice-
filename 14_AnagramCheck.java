import java.util.Arrays;

public class AnagramCheck {
    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";

        char[] a = first.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] b = second.replaceAll("\\s", "").toLowerCase().toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }
    }
}

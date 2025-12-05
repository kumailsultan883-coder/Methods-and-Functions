import java.util.Scanner;

public class Task8 {

    // Method to count vowels in a string
    public static int countVowels(String s) {
        int count = 0;
        s = s.toLowerCase();   // make it lowercase to simplify checking

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    // Test program
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = input.nextLine();

        System.out.println("Number of Vowels in the string: " + countVowels(str));
    }
}

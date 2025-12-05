import java.util.Scanner;

public class Task2 {

    // Return the reversal of an integer, e.g., reverse(456) returns 654
    public static int reverse(int number) {
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;        // get last digit
            reversed = reversed * 10 + digit;  // add digit to reversed
            number /= 10;                  // remove last digit
        }
        return reversed;
    }

    // Return true if the number is a palindrome
    public static boolean isPalindrome(int number) {
        return number == reverse(number);
    }

    // Test program
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        if (isPalindrome(num)) {
            System.out.println(num + " is a palindrome.");
        } else {
            System.out.println(num + " is not a palindrome.");
        }
    }
}

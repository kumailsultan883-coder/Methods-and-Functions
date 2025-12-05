import java.util.Scanner;

public class Task1 {
    
    // Part (a)
    public static int sumDigits(long n) {
        int sum = 0;
        while (n != 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // Part (b)
    public static void reverse(int number) {
        while (number != 0) {
            System.out.print(number % 10);
            number /= 10;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        System.out.println("Sum of digits: " + sumDigits(num));

        System.out.print("Reversed number: ");
        reverse(num);
        System.out.println();
    }
}

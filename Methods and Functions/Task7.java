import java.util.Scanner;

public class Task7 {

    // Method to print an n-by-n matrix of random 0s and 1s
    public static void printMatrix(int n) {
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                int bit = (int)(Math.random() * 2);  // 0 or 1
                System.out.print(bit + " ");
            }
            System.out.println();  // new line after each row
        }
    }

    // Test program
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();

        printMatrix(n);
    }
}

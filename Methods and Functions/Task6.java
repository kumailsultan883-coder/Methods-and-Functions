import java.util.Scanner;

public class Task6 {

    // Function to capitalize the first letter of a lowercase word
    public static String capitalize(String lower_case_word) {
        if (lower_case_word.length() == 0) {
            return lower_case_word; // empty string
        }
        return lower_case_word.substring(0, 1).toUpperCase() 
               + lower_case_word.substring(1);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a line of lowercase words: ");
        String text = input.nextLine();

        // Split the line into words
        String[] words = text.split(" ");

        // Capitalize each word using our function
        String result = "";
        for (int i = 0; i < words.length; i++) {
            result += capitalize(words[i]);
            if (i < words.length - 1) {
                result += " ";   // add space between words
            }
        }

        // Print the capitalized line
        System.out.println(result);
    }
}

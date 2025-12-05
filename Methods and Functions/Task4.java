public class Task4 {

    // Method to return number of days in a given year
    public static int numberOfDaysInAYear(int year) {
        // Leap year rule:
        // A year is a leap year if:
        // (1) divisible by 4 AND not divisible by 100
        // OR
        // (2) divisible by 400
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return 366;   // leap year
        } else {
            return 365;   // normal year
        }
    }

    // Test program
    public static void main(String[] args) {

        for (int year = 2000; year <= 2020; year++) {
            System.out.println("Year " + year + " has " 
                                + numberOfDaysInAYear(year) + " days.");
        }
    }
}

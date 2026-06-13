import java.util.Scanner;

public class BirthMonth {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // Declare variables for birth month and trash
        int birthMonth = 0;
        String trash = "";

        // Prompt the user to enter their birth month
        System.out.print("Enter your birth month (1-12): ");

        // Check if the input is a valid integer
        if (in.hasNextInt())
        {
            // Read in the birth month
            birthMonth = in.nextInt();
            in.nextLine(); // clear the buffer

            // If the month is in range 1-12, echo the input
            if (birthMonth >= 1 && birthMonth <= 12)
            {
                System.out.println("Your birth month is: " + birthMonth);
            }
            // Otherwise output an error message
            else
            {
                System.out.println("You entered an incorrect month value: " + birthMonth);
            }
        }
        else
        {
            // Input was not a valid integer
            trash = in.nextLine();
            System.out.println("Invalid input. Please run again.");
        }
    }
}
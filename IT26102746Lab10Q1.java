
import java.util.Scanner;

public class IT26102746Lab10Q1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int mark;
        char grade;

        System.out.print("Enter the mark (0 - 100): ");
        mark = input.nextInt();

        // Part (a): Validate the mark using assertion

        assert (mark >= 0 && mark <= 100) : "Invalid Mark";

        System.out.println("Mark is Validated");

        // Part (b): Determine the grade

        if (mark >= 75) {
            grade = 'A';
        } else if (mark >= 60) {
            grade = 'B';
        } else if (mark >= 50) {
            grade = 'C';
        } else if (mark >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Verify the assigned grade using assertion

        assert (
            (mark >= 75 && grade == 'A') ||
            (mark >= 60 && mark < 75 && grade == 'B') ||
            (mark >= 50 && mark < 60 && grade == 'C') ||
            (mark >= 40 && mark < 50 && grade == 'D') ||
            (mark < 40 && grade == 'F')
        ) : "Incorrect Grade Assigned";

        System.out.println("The Grade for the Entered Mark is: "
                + grade);

        input.close();
    }
}

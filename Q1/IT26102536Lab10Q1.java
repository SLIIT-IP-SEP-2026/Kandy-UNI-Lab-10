import java.util.Scanner;

public class IT26102536Lab10Q1 {  

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //Get user inputs
        System.out.print("Enter the mark (0 - 100): ");
        int mark = input.nextInt();

        //Assertion to validate mark range
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";

        //Display if mark is valid
        System.out.println("Mark is Validated");

        //Determine Grade
        char grade;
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

        System.out.println("The Grade for the Entered Mark is: " + grade);

        //Assertion to verify correct grade assignment
        assert (
            (grade == 'A' && mark >= 75) ||
            (grade == 'B' && mark >= 60 && mark <= 74) ||
            (grade == 'C' && mark >= 50 && mark <= 59) ||
            (grade == 'D' && mark >= 40 && mark <= 49) ||
            (grade == 'F' && mark < 40)
        ) : "Incorrect Grade Assigned";
    }
}

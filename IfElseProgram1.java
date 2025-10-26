import java.util.Scanner;

public class IfElseProgram1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();

        /*
         * if (value >= 80 && value <= 100) {
         * System.out.println("Grade A");
         * } else if (value >= 60 && value <= 79) {
         * System.out.println("Grade B");
         * } else if (value >= 50 && value <= 59) {
         * System.out.println("Grade C");
         * } else if (value >= 45 && value <= 49) {
         * System.out.println("Grade D");
         * } else if (value >= 25 && value <= 44) {
         * System.out.println("Grade E");
         * } else if (value <= 25) {
         * System.out.println("Grade F");
         * } else {
         * System.out.println("No Result");
         * }
         */

        if (marks < 25) {
            System.out.println("Grade F");
        } else if (marks <= 44) {
            System.out.println("Grade E");
        } else if (marks <= 49) {
            System.out.println("Grade D");
        } else if (marks <= 59) {
            System.out.println("Grade C");
        } else if (marks <= 79) {
            System.out.println("Grade B");
        } else if (marks <= 100) {
            System.out.println("Grade A");
        } else {
            System.out.println("No Result");
        }

    }
}

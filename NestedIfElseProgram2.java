import java.util.Scanner;

public class NestedIfElseProgram2 {
    public static void main(String[] args) {
        /*
         * Take the age from user and decide accordingly
         * 1. If age < 18
         * print-> not eligible for job
         * 2. If age >= 18 and age <= 54
         * print-> eligible for job
         * 3. If age >= 55 and age <= 57
         * print-> eligible for job, but retirement soon.
         * 4. If age > 57
         * print-> retirement time
         */

        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age < 18) {
            System.out.println("not eligible for job");
        } else if (age <= 57) {
            System.out.println("eligible for job");
            if (age >= 55) {
                System.out.println("retirement soon");
            }
        } else {
            System.out.println("retirement time");
        }
    }
}

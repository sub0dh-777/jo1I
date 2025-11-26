import java.util.Scanner;

public class Grader {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your grade percentage: ");
        int grade = scanner.nextInt();

        if (grade < 0 || grade > 100) {
            System.out.println("Provide your correct grade");
        } else if (grade < 40) {
            System.out.println("F");
        } else if (grade < 50) {
            System.out.println("E");
        } else if (grade < 55) {
            System.out.println("D");
        } else if (grade < 60) {
            System.out.println("D+");
        } else if (grade < 65) {
            System.out.println("C");
        } else if (grade < 70) {
            System.out.println("C+");
        } else if (grade < 75) {
            System.out.println("B");
        } else if (grade < 80) {
            System.out.println("B+");
        } else if (grade < 85) {
            System.out.println("A-");
        } else if (grade < 90) {
            System.out.println("A");
        } else {
            System.out.println("A+");
        }

        scanner.close();
    }
}

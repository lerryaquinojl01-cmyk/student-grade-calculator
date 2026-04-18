import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input grades
        System.out.print("Enter grade in Math: ");
        double math = input.nextDouble();

        System.out.print("Enter grade in English: ");
        double english = input.nextDouble();

        System.out.print("Enter grade in Science: ");
        double science = input.nextDouble();

        // Compute average
        double average = (math + english + science) / 3;

        // Display result
        System.out.println("\nAverage Grade: " + average);

        // Check pass or fail
        if (average >= 75) {
            System.out.println("Status: PASSED 🎉");
        } else {
            System.out.println("Status: FAILED 😢");
        }

        input.close();
    }
}
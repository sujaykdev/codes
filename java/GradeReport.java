import java.util.Scanner;

public class GradeReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Get String input
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        // 2. Get Numeric inputs
        System.out.print("Enter Math score: ");
        double math = input.nextDouble();

        System.out.print("Enter Science score: ");
        double science = input.nextDouble();

        System.out.print("Enter English score: ");
        double english = input.nextDouble();

        // 3. Calculation
        double total = math + science + english;
        double average = total / 3;

        // 4. Type Casting (Manual Narrowing)
        int roundedAverage = (int) average;

        // 5. Final Report
        System.out.println("\n--- Student Report ---");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Precise Average: " + average);
        System.out.println("Final Grade (Whole Number): " + roundedAverage);

        input.close();
    }
}

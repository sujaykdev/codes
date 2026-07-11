import java.util.Scanner; // 1. The Import

public class UserInput {
    public static void main(String[] args) {
        // 2. Create the Scanner object
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine(); // Reads a String

        System.out.print("Enter your age: ");
        int age = sc.nextInt(); // Reads an Int

        System.out.print("Enter product price: ");
        double price = sc.nextDouble(); // Reads a Double

        System.out.println("Hello " + name + "! You are " + age + " and paid $" + price);
        
        sc.close(); // Good practice to close the scanner
    }
}

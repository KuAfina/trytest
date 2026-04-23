import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Print message
        System.out.println("Hello, welcome to Java!");

        // Create scanner object
        Scanner input = new Scanner(System.in);

        // Ask user for name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // Display output
        System.out.println("Hello " + name + "! Nice to meet you.");

        // Close scanner
        input.close();
    }
}
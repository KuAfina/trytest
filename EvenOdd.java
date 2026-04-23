import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {

        // Create scanner
        Scanner input = new Scanner(System.in);

        // Ask user for number
        System.out.print("Enter a number: ");
        int num = input.nextInt();

        // Check even or odd
        if (num % 2 == 0) {
            System.out.println("The number is EVEN");
        } else {
            System.out.println("The number is ODD");
        }

        // Close scanner
        input.close();
    }
}

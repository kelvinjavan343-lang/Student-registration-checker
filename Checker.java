import java.util.Scanner;

public class Checker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter number of registered units: ");
        int units = 0;
        if (scanner.hasNextInt()) {
            units = scanner.nextInt();
        } else {
            System.out.println("Invalid input. Please enter a number.");
            System.exit(1);
        }

        String status;
        if (units > 7) {
            status = "Overload - Approval Required";
        } else {
            status = "Registration Accepted";
        }

        System.out.println(status);
        System.out.println("\n--- Final Summary ---");
        System.out.println("Student Name: " + name);
        System.out.println("Registered Units: " + units);
        System.out.println("Registration Status: " + status);

        scanner.close();
    }
}
package Practice;

import java.util.Scanner;

public class UserRegistration {
    public static void main(String[] args) {
//        Create scanner object
        Scanner input = new Scanner(System.in);

//        Get user information
        System.out.println("===== USER REGISTRATION =====");

        System.out.print("Enter Your Name: ");
        String name = input.nextLine();

        System.out.print("Enter Your Age: ");
        int age = input.nextInt();

        input.nextLine();  // Clear new line

        System.out.print("Enter Your Gender: ");
        String gender = input.nextLine();

        System.out.print("Enter Your Gmail: ");
        String gmail = input.nextLine();

        System.out.print("Enter Your Salary: ");
        double salary = input.nextDouble();

//        Display information
        System.out.println("\n===== UserRegistration =====");

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Gmail: " + gmail);

        System.out.printf("Salary: $%.2f%n" , salary);

        System.out.println("========== + ==========");

        input.close();

    }
}

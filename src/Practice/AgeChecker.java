package Practice;

import java.util.Scanner;

public class AgeChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Age Checker ===");

        System.out.print("Input Name: ");
        String name = input.nextLine();

        System.out.print("Gender: ");
        String gender = input.nextLine();

        System.out.print("Age: ");
        int age = input.nextInt();

//        Check condition
        if (age >= 18){
            System.out.println("You are Adult.");
        } else if (age > 0 && age <18) {
            System.out.println("You are child");
        } else {
            System.out.println("Invalid age!");
        }

//        Display result
        System.out.println("\n======== Result ========");
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Age: " + age);
        System.out.println("==========================");

        input.close();
    }
}

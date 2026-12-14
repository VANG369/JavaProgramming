package Homework;

import java.util.Scanner;

public class H_6 {
    public static void main(String[] args) {
//        Create scanner object
        Scanner input = new Scanner(System.in);

//        Get information
        System.out.println("===== Salary Calculator =====");

        System.out.print("Employee Name: ");
        String name = input.nextLine();

        System.out.print("Basic Salary: ");
        double basic_salary = input.nextDouble();

        System.out.print("Bonus: ");
        double bonus = input.nextDouble();

        double total_salary = basic_salary + bonus;

//        Display system
        System.out.println("\n====== Information Salary ======");
        System.out.println("Employee: " + name);
        System.out.printf("Basic Salary: $%.2f%n" , basic_salary);
        System.out.printf("Bonus: $%.2f%n", bonus);
        System.out.printf("Total Salary: $%.2f%n", total_salary);
        System.out.println("======= + ====== + ======");

        input.close();
    }
}

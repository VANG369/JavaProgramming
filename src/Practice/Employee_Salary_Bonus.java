package Practice;

import java.util.Scanner;

public class Employee_Salary_Bonus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double basicSalary;
        double bonus;
        double bonusRate;
        double totalSalary;


        System.out.print("Employee : ");
        String employee_name = input.nextLine();

        System.out.print("Salary : ");
        basicSalary = input.nextDouble();

//        Check condition
        if (basicSalary >= 1000){
            bonusRate = 0.10;
        } else if (basicSalary >= 500){
            bonusRate = 0.50;
        } else {
            bonusRate = 0.20;
        }

//        Calculate salary
        bonus = basicSalary * bonusRate;
        totalSalary = basicSalary + bonus;

//        Display information
        System.out.println("\n===== Employee Salary Bonus =====");

        System.out.println("Employee: " + employee_name);
        System.out.printf("Salary: $%.2f%n" , basicSalary);
        System.out.printf("Bonus Rate: %.0f%%%n" , bonusRate * 100);
        System.out.printf("Bonus: $%.2f%n" , bonus);
        System.out.printf("Total Salary: $%.2f%n", totalSalary);
        System.out.println("=============== + ===============");

        input.close();

    }
}

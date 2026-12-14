package Basic;

import java.util.Scanner;

public class Day04A {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

//        Get information student
        System.out.println("==== Student Grade Calculator ====");

        System.out.print("Student Name: ");
        String name = input.nextLine();

        System.out.print("ID: ");
        String id = input.nextLine();

        System.out.print("Score: ");
        double score = input.nextDouble();

//        Check score calculator
        String grade;
        String result;

        if (score >= 90 && score <=100) {
            grade = "A";
            result = "Excellent!";
        } else if (score >= 80 && score < 90) {
            grade = "B";
            result = "Very Good!";
        } else if (score >= 70 && score < 80){
            grade = "C";
            result = "Good";
        } else if (score >= 60 && score < 70){
            grade = "D";
            result = "Fair";
        } else if (score >= 50 && score < 60){
            grade = "E";
            result = "Pass";
        } else if (score < 50){
            grade = "F";
            result = "You Failed!";
        } else {
            grade = "Invalid";
            result = "Score must be 0 - 100";
        }

//        Display result
        System.out.println("\n======= Student Report =======");

        System.out.println("Student Name: " + name);
        System.out.println("ID: " + id);
        System.out.printf("Score: %.2f%n" , score);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);

        System.out.println("====== + ====== + ======  + ======");

    }
}

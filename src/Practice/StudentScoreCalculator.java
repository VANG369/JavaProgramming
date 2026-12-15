package Practice;

import java.util.Scanner;

public class StudentScoreCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int totalScore = 0;
        int score;
        double average;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter Student Score " + i + ": ");
            int studentScore = input.nextInt();

            totalScore += studentScore;
        }
        average = (double) totalScore / 5;
        System.out.println("Total Score: " + totalScore);
        System.out.println("Student Score is " + average + "%");
        input.close();
    }
}

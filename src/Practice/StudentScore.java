package Practice;


public class StudentScore {
    public static void main(String[] args) {

        int[] scores = {80, 75, 90, 85, 70};

        int total = 0;
        double average;

        for (int i = scores.length - 1; i >= 0; i--) {
            total += scores[i];
        }

        average = (double) total / scores.length;

        System.out.println("Total Score: " + total);
        System.out.printf("Average: %.2f%n", average);

    }
}


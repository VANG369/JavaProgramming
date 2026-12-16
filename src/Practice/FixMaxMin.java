package Practice;

public class FixMaxMin {
    public static void main(String[] args) {

        // Create Array
        int[] numbers = {15, 80, 25, 100, 45};

        // Set initial values
        int max = numbers[0];
        int min = numbers[0];

        // Use for loop
        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > max) {
                max = numbers[i];
            }

        }

        // Display results
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}

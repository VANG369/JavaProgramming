package Practice;

import java.util.Scanner;

public class Even_or_Odd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input Number: ");
        double number = input.nextDouble();

        if (number % 2 == 0){
            System.out.println(number + " is Even");
        }else{
            System.out.println(number + " is Odd");
        }
    }
}

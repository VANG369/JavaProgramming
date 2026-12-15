package Practice;
//no loop
import java.util.Scanner;

public class ATM_Menu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = 1000.00;
//        int choice;

        System.out.println("=========== ATM MENU ===========");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("=========== -------- ===========");

        System.out.print("Choose Option(1-4): ");
        int option = input.nextInt();

        switch (option){
            case 1:
                System.out.println("Your Balance: " + balance);
                break;
            case 2:
                System.out.println("=== Deposit ===");
                System.out.printf("Balance: $%.2f%n", balance);
                System.out.print("Enter deposit $ : ");
                double deposit = input.nextDouble();

                if (deposit > 0){
                    balance += deposit;
                    System.out.printf("New balance: $%.2f%n", balance);
                } else {
                    System.out.println("Invalid amount!");
                }
                break;
            case 3:
                System.out.println("=== Withdraw ===");
                System.out.printf("Balance: $%.2f%n", balance);
                System.out.print("Enter withdraw $: ");
                double withdraw = input.nextDouble();

                if (withdraw > 0 && withdraw <= balance){
                    balance -= withdraw;
                    System.out.printf("You withdraw: $%.2f%n", withdraw);
                    System.out.printf("New balance: $%.2f%n", balance);
                } else {
                    System.out.println("Invalid amount.");
                }
                break;
            case 4:
                System.out.println("==== Exit the system ====");
                System.out.println("Thanks...");
                break;
            default:
                System.out.println("Wrong option! Please try again...");
                break;
        }
        input.close();
    }
}

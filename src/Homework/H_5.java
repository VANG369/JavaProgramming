package Homework;

public class H_5 {
    public static void main(String[] args) {
        double shirt = 15;
        double shoes = 30;
        double bag = 20;

        double total = shirt + shoes + bag;
        double discount = total * 10/100;
        double final_price = total - discount;

//        display result
        System.out.println("Total: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Price: " + final_price + "$");

    }
}

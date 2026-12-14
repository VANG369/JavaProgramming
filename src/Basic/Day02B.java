package Basic;

public class Day02B {
    public static void main(String[] args) {
        int age = 22;
        boolean hasID = true;

        int number = 10;

        System.out.println(age >= 18 && hasID);
        System.out.println(age >= 18 || hasID);
        System.out.println(!hasID);

        number++;
        System.out.println(number);
        number--;
        System.out.println(number);
    }
}

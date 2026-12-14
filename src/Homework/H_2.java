package Homework;

import java.util.Arrays;

public class H_2 {
    public static void main(String[] args) {
        String name = "VANG";
        int age = 21;
        String university = "Norton University";
        double gpa = 9.50;
        boolean isStudent = true;

        System.out.println("===== Information Student =====");
        for (String s : Arrays.asList("My name is " + name, "Age: " + age, "University " + university, "Score : " + gpa, "isStudent : " + isStudent, "===============================")) {
            System.out.println(s);
        }
    }
}

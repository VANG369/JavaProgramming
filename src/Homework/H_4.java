package Homework;

public class H_4 {
    public static void main(String[] args) {
        String name_student = "Va Koemlang";
        double score_java = 85;
        double score_python = 89;
        double score_database = 80;

        double total = score_python + score_database + score_java;
        double average = total / 3;

        System.out.println("=== Result ===");
        System.out.println("Student Name: " + name_student);
        System.out.println("Score JAVA: " + score_java);
        System.out.println("Score Python: " + score_python);
        System.out.println("Score Database: " + score_database);

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("===============");
    }
}

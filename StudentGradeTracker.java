import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> averages = new ArrayList<>();
        ArrayList<String> grades = new ArrayList<>();

        int highestScore = -1;
        int lowestScore = 101;

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        for (int i = 1; i <= n; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int mark1, mark2, mark3;

            do {
                System.out.print("Enter mark 1 (0-100): ");
                mark1 = sc.nextInt();
            } while (mark1 < 0 || mark1 > 100);

            do {
                System.out.print("Enter mark 2 (0-100): ");
                mark2 = sc.nextInt();
            } while (mark2 < 0 || mark2 > 100);

            do {
                System.out.print("Enter mark 3 (0-100): ");
                mark3 = sc.nextInt();
            } while (mark3 < 0 || mark3 > 100);

            sc.nextLine();

            int total = mark1 + mark2 + mark3;
            double average = total / 3.0;

            highestScore = Math.max(highestScore,
                    Math.max(mark1, Math.max(mark2, mark3)));

            lowestScore = Math.min(lowestScore,
                    Math.min(mark1, Math.min(mark2, mark3)));

            String grade;

            if (average >= 90) {
                grade = "A";
            } else if (average >= 80) {
                grade = "B";
            } else if (average >= 70) {
                grade = "C";
            } else if (average >= 50) {
                grade = "D";
            } else {
                grade = "Fail";
            }

            names.add(name);
            averages.add(average);
            grades.add(grade);
        }

        System.out.println("\n===== ALL STUDENT REPORTS =====");

        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 0; i < names.size(); i++) {

            System.out.println("\nName: " + names.get(i));
            System.out.println("Average: " + averages.get(i));
            System.out.println("Grade: " + grades.get(i));

            if (averages.get(i) > averages.get(highestIndex)) {
                highestIndex = i;
            }

            if (averages.get(i) < averages.get(lowestIndex)) {
                lowestIndex = i;
            }
        }

        System.out.println("\n===== CLASS SUMMARY =====");

        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score: " + lowestScore);

        System.out.println("Highest Average: "
                + names.get(highestIndex) + " - "
                + averages.get(highestIndex));

        System.out.println("Lowest Average: "
                + names.get(lowestIndex) + " - "
                + averages.get(lowestIndex));

        sc.close();
    }
}


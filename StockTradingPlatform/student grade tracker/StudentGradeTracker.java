import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int[] marks = new int[n];

        int total = 0;
        int highest = -1;
        int lowest = 101;
        String topper = "";

        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter Marks: ");
            marks[i] = sc.nextInt();
            sc.nextLine();

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                topper = names[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }

            if (marks[i] >= 35)
                passCount++;
            else
                failCount++;
        }

        double average = (double) total / n;
        double passPercentage = (passCount * 100.0) / n;

        System.out.println("\n========== STUDENT GRADE REPORT ==========");

        for (int i = 0; i < n; i++) {

            String grade;

            if (marks[i] >= 90)
                grade = "A+";
            else if (marks[i] >= 80)
                grade = "A";
            else if (marks[i] >= 70)
                grade = "B";
            else if (marks[i] >= 60)
                grade = "C";
            else if (marks[i] >= 35)
                grade = "D";
            else
                grade = "F";

            System.out.println("--------------------------------");
            System.out.println("Student Name : " + names[i]);
            System.out.println("Marks        : " + marks[i]);
            System.out.println("Grade        : " + grade);

            if (marks[i] >= 35)
                System.out.println("Result       : PASS");
            else
                System.out.println("Result       : FAIL");
        }

        System.out.println("\n========== SUMMARY ==========");
        System.out.printf("Average Marks   : %.2f%n", average);
        System.out.println("Highest Marks   : " + highest);
        System.out.println("Lowest Marks    : " + lowest);
        System.out.println("Topper          : " + topper);
        System.out.println("Students Passed : " + passCount);
        System.out.println("Students Failed : " + failCount);
        System.out.printf("Pass Percentage : %.2f%%%n", passPercentage);

        sc.close();
    }
}
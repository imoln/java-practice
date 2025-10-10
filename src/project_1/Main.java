package project_1;

import java.util.Scanner;

public class Main {

    static char gradeFunc(double avg) {
        if (avg >= 90 ) return 'A';
        else if (avg >= 80 ) return 'B';
        else if (avg >= 65 ) return 'C';
        else if (avg >= 50 ) return 'D';
        else return 'F';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("How many grades? (1-5)");
        int count = sc.nextInt();

        if (count < 1 || count > 5) {
            System.out.println("Invalid input");
            return;
        }

        double sum = 0;

        for (int i = 1; i <= count; i++) {
            System.out.println("Enter grade " + i + ": ");
            double grade = sc.nextDouble();
            sum += grade;
        }

        double avg = sum / count;

        System.out.println("Average grade: " + avg);
        System.out.println("Letter grade: " + gradeFunc(avg));

    }

}

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Grade_Management_System {
    static class Student {
        String subName;
        double marks;

        public Student(String subName, double marks) {
            this.subName = subName;
            this.marks = marks;
        }

        public String getSubName() {
            return subName;
        }

        public double getMarks() {
            return marks;
        }
    }

    // Grade Mapping
    static String grade(double marks) {
        if (marks >= 90 && marks <= 100)
            return "A+";
        if (marks >= 80 && marks <= 89)
            return "A";
        if (marks >= 70 && marks <= 79)
            return "B+";
        if (marks >= 60 && marks <= 69)
            return "B";
        if (marks >= 50 && marks <= 59)
            return "C";
        if (marks >= 40 && marks <= 49)
            return "D";
        return "F";
    }

    // Grade Report Printing
    static void printGradeReport(String name, int roll, List<Student> data, Double total) {
        double avg = total / data.size();

        System.out.println("\n-----------------------------------------------------");
        System.out.println("\t\t\t   Grade Report");
        System.out.println("-----------------------------------------------------");

        System.out.printf("%-15s : %s\n", "Student Name", name);
        System.out.printf("%-15s : %d\n", "Roll Number", roll);
        System.out.println("\nSubjects:");
        for (Student s : data) {
            System.out.printf("  %-15s : %-5.2f -> Grade: %s\n",
                    s.getSubName(), s.getMarks(), grade(s.getMarks()));
        }

        System.out.println("-----------------------------------------------------");
        System.out.printf("%-15s : %.2f / %d\n", "Total Marks", total, data.size() * 100);
        System.out.printf("%-15s : %.2f %%\n", "Percentage", avg);
        System.out.printf("%-15s : %.1f / 10\n", "GPA", avg / 10);
        System.out.printf("%-15s : %s\n", "Final Grade", grade(avg));
        System.out.println("-----------------------------------------------------");

        System.out.printf("%-15s : %s\n", "Status", (avg < 40 ? "FAIL" : "PASS"));
        System.out.println("=====================================================");
    }

    // Main Function
    public static void main(String[] args) {
        List<Student> data = new ArrayList<>();
        Scanner scr = new Scanner(System.in);

        System.out.println("========== Student Grade Management System ==========");

        System.out.print("Enter Student Name: ");
        String name = scr.nextLine();

        System.out.print("Enter Roll No: ");
        int roll = scr.nextInt();

        System.out.print("Enter number of subjects: ");
        int n = scr.nextInt();

        double total = 0;
        for (int i = 1; i <= n; i++) {
            scr.nextLine();
            System.out.print("Subject " + i + " Name: ");
            String subName = scr.nextLine();
            System.out.print("Marks Obtained: ");
            double marks = scr.nextDouble();
            data.add(new Student(subName, marks));
            total += marks;
        }

        printGradeReport(name, roll, data, total);
        scr.close();
    }
}

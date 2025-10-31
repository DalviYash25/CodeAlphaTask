import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student Grade");
            System.out.println("2. Display All Grades");
            System.out.println("3. Show Summary (Average, Highest, Lowest)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter grade: ");
                    double grade = sc.nextDouble();
                    students.add(new Student(name, grade));
                    System.out.println("Grade added successfully!!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student data available.");
                    } else {
                        System.out.println("\n--- Student Grades ---");
                        for (Student s : students) {
                            System.out.println(s.name + " : " + s.grade);
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No grades to summarize!");
                    } else {
                        double total = 0;
                        double highest = students.get(0).grade;
                        double lowest = students.get(0).grade;

                        for (Student s : students) {
                            total += s.grade;
                            if (s.grade > highest)
                                highest = s.grade;
                            if (s.grade < lowest)
                                lowest = s.grade;
                        }

                        double average = total / students.size();
                        System.out.println("\n--- Summary Report ---");
                        System.out.println("Average Grade: " + average);
                        System.out.println("Highest Grade: " + highest);
                        System.out.println("Lowest Grade: " + lowest);
                    }
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

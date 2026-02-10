import java.util.*;

class student {
    String name;
    float grade;

    student(String name, float grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class studentgradetracker {
    static Scanner s = new Scanner(System.in);
    static ArrayList<student> details = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("====Student Grade Tracker====");
            System.out.println("1.Add student details.");
            System.out.println("2.Display student details.");
            System.out.println("3.Calculation of scores.");
            System.out.println("4.Exit");
            System.out.println("Enter your choice:");

            choice = s.nextInt();
            switch (choice) {
                case 1:
                    add_details();
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    calculating_scores();
                    break;
                case 4:
                    System.out.println("Exiting program");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

    }

    static void add_details() {
        System.out.println("Enter student name:");
        String name = s.next();

        System.out.println("Enter student grade:");
        float grade = s.nextFloat();

        details.add(new student(name, grade));

        System.out.println("Student details are added successfully.");
    }

    static void display() {
        if (details.isEmpty()) {
            System.out.println("No students are available.");
            return;
        }

        System.out.println("Student details:");
        for (student i : details) {
            System.out.println("Name:" + i.name + "   grade:" + i.grade);
        }
    }

    static void calculating_scores() {
        if (details.isEmpty()) {
            System.out.println("No scores are available.");
            return;
        }
        int total = 0;
        float lowest = details.get(0).grade;
        float highest = details.get(0).grade;
        for (student i : details) {
            total += i.grade;

            if (i.grade > highest) {
                highest = i.grade;
            }
            if (i.grade < lowest) {
                lowest = i.grade;
            }
        }
        float avg = total / details.size();

        System.out.println("Average:" + avg);
        System.out.println("Highest:" + highest);
        System.out.println("Lowest:" + lowest);

    }
}
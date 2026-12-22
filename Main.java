import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Highest and Lowest Marks");
            System.out.println("5. Summary Report");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int mark = sc.nextInt();

                    if (mark >= 0 && mark <= 100) {
                        names.add(name);
                        marks.add(mark);
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Enter marks between 0 and 100.");
                    }
                    break;

                case 2:
                    System.out.println("\nStudent Details:");

                    for (int i = 0; i < names.size(); i++) {
                        System.out.println(names.get(i) + " - " + marks.get(i));
                    }
                    break;

                case 3:
                    if (marks.size() > 0) {
                        int total = 0;

                        for (int m : marks) {
                            total += m;
                        }

                        double average = (double) total / marks.size();

                        System.out.println("Average Marks: " + average);
                    } else {
                        System.out.println("No student records available.");
                    }
                    break;

                case 4:
    if (marks.size() > 0) {

        int highest = marks.get(0);
        int lowest = marks.get(0);

        String highestName = names.get(0);
        String lowestName = names.get(0);

        for (int i = 0; i < marks.size(); i++) {

            if (marks.get(i) > highest) {
                highest = marks.get(i);
                highestName = names.get(i);
            }

            if (marks.get(i) < lowest) {
                lowest = marks.get(i);
                lowestName = names.get(i);
            }
        }

        System.out.println("Highest Marks: " + highestName + " - " + highest);
        System.out.println("Lowest Marks: " + lowestName + " - " + lowest);

    } else {
        System.out.println("No student records available.");
    }
    break;

                case 5:
    if (marks.size() > 0) {

        int total = 0;
        int highest = marks.get(0);
        int lowest = marks.get(0);

        String highestName = names.get(0);
        String lowestName = names.get(0);

        System.out.println("\n===== SUMMARY REPORT =====");

        for (int i = 0; i < names.size(); i++) {

            System.out.println(names.get(i) + " : " + marks.get(i));

            total += marks.get(i);

            if (marks.get(i) > highest) {
                highest = marks.get(i);
                highestName = names.get(i);
            }

            if (marks.get(i) < lowest) {
                lowest = marks.get(i);
                lowestName = names.get(i);
            }
        }

        System.out.println("Average: " + (double) total / marks.size());
        System.out.println("Highest Marks: " + highestName + " - " + highest);
        System.out.println("Lowest Marks: " + lowestName + " - " + lowest);

    } else {
        System.out.println("No student records available.");
    }
    break;

                case 6:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
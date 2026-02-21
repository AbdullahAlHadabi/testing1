import java.util.ArrayList;
import java.util.Scanner;

class testing1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> students = new ArrayList<>();

        boolean run = true;

        while (run) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add student");
            System.out.println("2. Show students");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students.add(name);
                    System.out.println("Student added.");
                    break;

                case 2:
                    if (students.size() == 0) {
                        System.out.println("No students yet.");
                    } else {
                        for (String s : students) {
                            System.out.println("- " + s);
                        }
                    }


                case 3:
                    run = false;
                    System.out.println("Back / Exit");


                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}














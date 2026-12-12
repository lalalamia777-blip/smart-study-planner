import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StudyPlanner planner = new StudyPlanner();
        planner.loadData();

        int choice = 0;

        while (choice != 9) {

            System.out.println("\n=== SMART STUDY PLANNER ===");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. View Summary");
            System.out.println("4. Add Study Session");
            System.out.println("5. View Study Sessions");
            System.out.println("6. Mark Session Completed");
            System.out.println("7. Set Daily Study Target");
            System.out.println("8. View Daily Target");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter subject name: ");
                    String name = input.nextLine();

                    System.out.print("Enter planned study hours: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        input.nextLine();
                        break;
                    }

                    int hours = input.nextInt();
                    input.nextLine();

                    if (hours <= 0) {
                        System.out.println("Hours must be positive.");
                    } else {
                        planner.addSubject(name, hours);
                        planner.saveData();
                    }
                    break;

                case 2:
                    planner.viewSubjects();
                    break;

                case 3:
                    planner.showSummary();
                    break;

                case 4:
                    System.out.print("Enter subject name: ");
                    String sessionName = input.nextLine();

                    System.out.print("Enter session duration in hours: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        input.nextLine();
                        break;
                    }

                    int duration = input.nextInt();
                    input.nextLine();

                    if (duration <= 0) {
                        System.out.println("Duration must be positive.");
                    } else {
                        planner.addSession(sessionName, duration);
                    }
                    break;

                case 5:
                    planner.viewSessions();
                    break;

                case 6:
                    System.out.print("Enter session number to complete: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        input.nextLine();
                        break;
                    }

                    int number = input.nextInt();
                    input.nextLine();

                    planner.completeSession(number);
                    break;


                case 7:
                    System.out.print("Enter daily target in hours: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        input.nextLine();
                        break;
                    }

                    int target = input.nextInt();
                    input.nextLine();

                    planner.setDailyTarget(target);
                    break;

                case 8:
                    planner.showDailyTarget();
                    break;

                case 9:
                    planner.saveData();
                    System.out.println("Happy studying. Goodbye!");
                    break;


                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        input.close();
    }
}

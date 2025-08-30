package scheduler;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Scheduler scheduler = new Scheduler();
        scheduler.loadTasks();
        
        while (true) {
            System.out.println("1. Add Task\n2. View Tasks\n3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            if (choice == 1) {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();
                System.out.print("Enter date (YYYY-MM-DD): ");
                String date = scanner.nextLine();
                System.out.print("Enter time (HH:MM): ");
                String time = scanner.nextLine();
                scheduler.addTask(title, date, time);
            } else if (choice == 2) {
                scheduler.viewTasks();
            } else {
                break;
            }
        }
        scanner.close();
    }
}

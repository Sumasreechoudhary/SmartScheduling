package scheduler;

import java.io.*;
import java.util.*;

public class Scheduler {
    private List<Task> tasks = new ArrayList<>();
    private static final String FILE_NAME = "tasks.csv";
    
    public void addTask(String title, String date, String time) {
        Task task = new Task(title, date, time);
        tasks.add(task);
        saveTasks();
    }
    
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled.");
        } else {
            for (Task task : tasks) {
                System.out.println(task);
            }
        }
    }
    
    public void saveTasks() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                writer.println(task.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }
    
    public void loadTasks() {
        tasks.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    tasks.add(new Task(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("No saved tasks found.");
        }
    }
}

import java.io.*;
import java.util.*;

public class TaskManagement {

    static Scanner sc = new Scanner(System.in);
    static String file = "data/tasks.txt";

    public static void addTask() {
        try {
            System.out.print("Enter Task ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Task Name: ");
            String name = sc.nextLine();

            FileWriter fw = new FileWriter(file, true);
            fw.write(id + "," + name + ",Pending\n");
            fw.close();

            System.out.println("Task added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding task.");
        }
    }

    public static void displayTasks() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            System.out.println("\n--- All Tasks ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No tasks available.");
        }
    }

    public static void updateStatus() {
        try {
            System.out.print("Enter Task ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            File input = new File(file);
            File temp = new File("data/temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(input));
            FileWriter fw = new FileWriter(temp);
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[0]) == id) {
                    System.out.print("Enter status (Pending/In Progress/Completed): ");
                    String status = sc.nextLine();
                    fw.write(parts[0] + "," + parts[1] + "," + status + "\n");
                    found = true;
                } else {
                    fw.write(line + "\n");
                }
            }

            br.close();
            fw.close();

            input.delete();
            temp.renameTo(input);

            if (found)
                System.out.println("Task status updated!");
            else
                System.out.println("Task ID not found.");

        } catch (Exception e) {
            System.out.println("Error updating task.");
        }
    }
}
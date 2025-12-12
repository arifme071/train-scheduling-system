package service;

import model.Train;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class TrainService {
    private static final String FILE_NAME = "data/trains.txt";

    // ---------------------------
    // 1. ADD TRAIN
    // ---------------------------
    public void addTrain(Scanner sc) {
        System.out.print("Enter Train ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Route: ");
        String route = sc.nextLine();

        System.out.print("Enter Max Speed: ");
        int speed = sc.nextInt();

        System.out.print("Enter Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        Train train = new Train(id, route, speed, capacity);

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(train.toString() + "\n");
            System.out.println("Train Saved!");
        } catch (IOException e) {
            System.out.println("Error saving train.");
        }
    }

    // ---------------------------
    // 2. VIEW ALL TRAINS
    // ---------------------------
    public void viewAllTrains() {
        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_NAME));

            if (lines.isEmpty()) {
                System.out.println("No trains found.");
                return;
            }

            System.out.println("\n=== TRAIN LIST ===");
            System.out.println("TRAIN ID | ROUTE | SPEED | CAPACITY");
            System.out.println("--------------------------------------");

            for (String line : lines) {
                String[] p = line.split(",");
                System.out.printf("%s | %s | %s km/h | %s seats\n",
                        p[0], p[1], p[2], p[3]);
            }
        } catch (IOException e) {
            System.out.println("No train file found.");
        }
    }

    // ---------------------------
    // 3. SEARCH TRAIN BY ID
    // ---------------------------
    public void searchTrain(Scanner sc) {
        System.out.print("Enter Train ID to search: ");
        String searchId = sc.nextLine();

        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_NAME));

            for (String line : lines) {
                if (line.startsWith(searchId + ",")) {
                    System.out.println("\nTrain found:");
                    System.out.println(line);
                    return;
                }
            }

            System.out.println("Train ID not found.");
        } catch (IOException e) {
            System.out.println("Error reading train file.");
        }
    }

    // ---------------------------
    // 4. DELETE TRAIN BY ID
    // ---------------------------
    public void deleteTrain(Scanner sc) {
        System.out.print("Enter Train ID to delete: ");
        String deleteId = sc.nextLine();

        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_NAME));
            List<String> updated = new ArrayList<>();

            boolean found = false;

            for (String line : lines) {
                if (line.startsWith(deleteId + ",")) {
                    found = true;
                } else {
                    updated.add(line);
                }
            }

            if (!found) {
                System.out.println("Train ID not found.");
                return;
            }

            Files.write(Path.of(FILE_NAME), updated);
            System.out.println("Train deleted successfully.");

        } catch (IOException e) {
            System.out.println("Error deleting train.");
        }
    }

    // ---------------------------
    // 5. EDIT TRAIN
    // ---------------------------
    public void editTrain(Scanner sc) {
        System.out.print("Enter Train ID to edit: ");
        String editId = sc.nextLine();

        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_NAME));
            List<String> updated = new ArrayList<>();

            boolean found = false;

            for (String line : lines) {
                if (line.startsWith(editId + ",")) {
                    found = true;

                    String[] parts = line.split(",");

                    System.out.print("New Route (" + parts[1] + "): ");
                    String route = sc.nextLine();
                    if (route.isBlank()) route = parts[1];

                    System.out.print("New Max Speed (" + parts[2] + "): ");
                    String speedInput = sc.nextLine();
                    int speed = speedInput.isBlank() ? Integer.parseInt(parts[2]) : Integer.parseInt(speedInput);

                    System.out.print("New Capacity (" + parts[3] + "): ");
                    String capInput = sc.nextLine();
                    int capacity = capInput.isBlank() ? Integer.parseInt(parts[3]) : Integer.parseInt(capInput);

                    updated.add(editId + "," + route + "," + speed + "," + capacity);
                } else {
                    updated.add(line);
                }
            }

            if (!found) {
                System.out.println("Train ID not found.");
                return;
            }

            Files.write(Path.of(FILE_NAME), updated);
            System.out.println("Train updated successfully.");

        } catch (IOException e) {
            System.out.println("Error editing train.");
        }
    }
}

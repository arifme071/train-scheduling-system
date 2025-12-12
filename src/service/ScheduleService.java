package service;

import model.ScheduleEntry;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class ScheduleService {
    private static final String FILE_NAME = "data/schedules.txt";

    public ScheduleService(TrainService t, StationService s) {}

    public void addSchedule(Scanner sc) {
        System.out.print("Enter Train ID: ");
        String trainId = sc.nextLine();

        System.out.print("Enter Station Name: ");
        String station = sc.nextLine();

        System.out.print("Arrival Time (HH:MM): ");
        String arr = sc.nextLine();

        System.out.print("Departure Time (HH:MM): ");
        String dep = sc.nextLine();

        ScheduleEntry entry = new ScheduleEntry(trainId, station, arr, dep);

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(entry.toString() + "\n");
            System.out.println("Schedule Saved!");
        } catch (IOException e) {
            System.out.println("Error saving schedule.");
        }
    }

    public void viewDailySchedule(Scanner sc) {
        try {
            List<String> lines = Files.readAllLines(Path.of(FILE_NAME));
            System.out.println("\n=== DAILY SCHEDULE ===");
            lines.forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("No schedule found.");
        }
    }
}

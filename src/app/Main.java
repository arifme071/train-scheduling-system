package app;

import service.ScheduleService;
import service.StationService;
import service.TrainService;

import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        TrainService trainService = new TrainService();
        StationService stationService = new StationService();
        ScheduleService scheduleService = new ScheduleService(trainService, stationService);

        while (true) {
            System.out.println("\n=== TRAIN MOVEMENT & SCHEDULING SYSTEM ===");
            System.out.println("1. Add Train");
            System.out.println("2. Add Station");
            System.out.println("3. Add Schedule Entry");
            System.out.println("4. View Daily Schedule");
            System.out.println("5. View All Trains");
            System.out.println("6. Search Train");
            System.out.println("7. Delete Train");
            System.out.println("8. Edit Train");
            System.out.println("9. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> trainService.addTrain(sc);
                case 2 -> stationService.addStation(sc);
                case 3 -> scheduleService.addSchedule(sc);
                case 4 -> scheduleService.viewDailySchedule(sc);
                case 5 -> trainService.viewAllTrains();
                case 6 -> trainService.searchTrain(sc);
                case 7 -> trainService.deleteTrain(sc);
                case 8 -> trainService.editTrain(sc);
                case 9 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}

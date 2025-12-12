package service;

import model.Station;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StationService {
    private static final String FILE_NAME = "data/stations.txt";

    public void addStation(Scanner sc) {
        System.out.print("Enter Station Name: ");
        String name = sc.nextLine();

        Station station = new Station(name);

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(station.toString() + "\n");
            System.out.println("Station Saved!");
        } catch (IOException e) {
            System.out.println("Error saving station.");
        }
    }
}

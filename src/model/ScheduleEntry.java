package model;

public class ScheduleEntry {
    private String trainId;
    private String stationName;
    private String arrival;
    private String departure;

    public ScheduleEntry(String trainId, String stationName, String arrival, String departure) {
        this.trainId = trainId;
        this.stationName = stationName;
        this.arrival = arrival;
        this.departure = departure;
    }

    @Override
    public String toString() {
        return trainId + "," + stationName + "," + arrival + "," + departure;
    }
}

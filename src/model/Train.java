package model;

public class Train {
    private String trainId;
    private String route;
    private int maxSpeed;
    private int capacity;

    public Train(String trainId, String route, int maxSpeed, int capacity) {
        this.trainId = trainId;
        this.route = route;
        this.maxSpeed = maxSpeed;
        this.capacity = capacity;
    }

    public String getTrainId() {
        return trainId;
    }

    @Override
    public String toString() {
        return trainId + "," + route + "," + maxSpeed + "," + capacity;
    }
}

package ru.artem.railTicketSim.model;

public class Route {
    private int id;
    private String from;
    private String to;

    private String trainNumber;

    private int distance;

    private double price;

    private boolean seatsAvailable;

    public Route(int id, String from, String to, String trainNumber, int distance, double price, boolean seatsAvailable) {
        this.id = id;
        this.from = from;
        this.to = to;
        this.trainNumber = trainNumber;
        this.distance = distance;
        this.price = price;
        this.seatsAvailable = seatsAvailable;
    }

    public Route() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(boolean seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }
}

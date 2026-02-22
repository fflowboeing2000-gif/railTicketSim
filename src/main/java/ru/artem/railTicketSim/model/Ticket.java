package ru.artem.railTicketSim.model;

public class Ticket {

    private int id;
    private String name;
    private int routeId;
    private String seat;
    private boolean isUsed = false;

    public Ticket(int id, String name, int routeId, String seat, boolean isUsed) {
        this.id = id;
        this.name = name;
        this.routeId = routeId;
        this.seat = seat;
        this.isUsed = isUsed;
    }

    public Ticket() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRouteId() {
        return routeId;
    }

    public void setRouteId(int routeId) {
        this.routeId = routeId;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public boolean isUsed() {
        return isUsed;
    }

    public void setUsed(boolean used) {
        isUsed = used;
    }
}

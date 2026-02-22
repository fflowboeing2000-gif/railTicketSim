package ru.artem.railTicketSim.model;

import java.util.UUID;

public class Purchase {
    private UUID uuid;
    private String name;
    private String passport;
    private Route route;
    private boolean isUsed;

    public Purchase(String name, String passport, Route route) {
        uuid = UUID.randomUUID();
        this.name = name;
        this.passport = passport;
        this.route = route;
        isUsed = true;
    }

    public Purchase() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassport() {
        return passport;
    }

    public void setPassport(String passport) {
        this.passport = passport;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setStatus() {
        isUsed = false;
    }

    public boolean getStatus() {
        return isUsed;
    }
}

package ru.artem.railTicketSim.storage;

import ru.artem.railTicketSim.model.Route;

import java.util.ArrayList;
import java.util.List;

public class RouteStorage {
    static private final ArrayList<Route> routes = new ArrayList<>(List.of(
            new Route(1, "Берлин", "Мюнхен", "ICE101", 584, 120.0, true),
            new Route(2, "Берлин", "Мюнхен", "ICE701", 584, 135.0, true),
            new Route(3, "Берлин", "Мюнхен", "IC900", 584, 95.0, true),

            new Route(4, "Берлин", "Гамбург", "ICE102", 289, 60.0, true),
            new Route(5, "Берлин", "Гамбург", "IC202", 289, 48.0, true),
            new Route(6, "Берлин", "Гамбург", "RE330", 289, 35.0, true),

            new Route(7, "Берлин", "Франкфурт", "ICE103", 545, 110.0, true),
            new Route(8, "Берлин", "Франкфурт", "ICE803", 545, 125.0, true),
            new Route(9, "Берлин", "Франкфурт", "IC450", 545, 90.0, true),

            new Route(10, "Мюнхен", "Франкфурт", "ICE104", 392, 95.0, true),
            new Route(11, "Мюнхен", "Франкфурт", "ICE804", 392, 105.0, true),
            new Route(12, "Мюнхен", "Франкфурт", "IC500", 392, 80.0, true),

            new Route(13, "Мюнхен", "Кёльн", "ICE105", 570, 115.0, true),
            new Route(14, "Мюнхен", "Кёльн", "ICE905", 570, 130.0, true),
            new Route(15, "Мюнхен", "Кёльн", "IC610", 570, 98.0, true),

            new Route(16, "Франкфурт", "Кёльн", "ICE106", 190, 50.0, true),
            new Route(17, "Франкфурт", "Кёльн", "ICE706", 190, 65.0, true),
            new Route(18, "Франкфурт", "Кёльн", "RE120", 190, 35.0, true),

            new Route(19, "Гамбург", "Кёльн", "ICE107", 424, 95.0, true),
            new Route(20, "Гамбург", "Кёльн", "ICE607", 424, 110.0, true),
            new Route(21, "Гамбург", "Кёльн", "IC710", 424, 75.0, true),

            new Route(22, "Гамбург", "Мюнхен", "ICE108", 776, 135.0, true),
            new Route(23, "Гамбург", "Мюнхен", "ICE908", 776, 150.0, true),
            new Route(24, "Гамбург", "Мюнхен", "IC810", 776, 120.0, true),

            new Route(25, "Кёльн", "Берлин", "ICE110", 574, 120.0, true),
            new Route(26, "Кёльн", "Берлин", "ICE910", 574, 140.0, true),
            new Route(27, "Кёльн", "Берлин", "IC990", 574, 100.0, true),

            new Route(28, "Берлин", "Кёльн", "ICE111", 574, 125.0, true),
            new Route(29, "Берлин", "Кёльн", "IC991", 574, 105.0, true),
            new Route(30, "Берлин", "Кёльн", "RE400", 574, 85.0, true)
    ));


    static public Route getRouteById(int id) {

        for (Route route : routes) {
            if (route.getId() == id) return route;
        }
        return null;

    }

    static public ArrayList<Route> getRoutes() {
        return routes;
    }

    static public List<Route> getRoutesByFromAndTo(String from, String to) {
        ArrayList<Route> routes1 = new ArrayList<>();
        for (Route route : routes) {
            if (route.getFrom().equals(from) && route.getTo().equals(to)) {
                routes1.add(route);
            }
        }
        return routes1;
    }

    public static List<String> getCitiesFrom() {
        ArrayList<String> cities = new ArrayList<>();
        for (Route route : routes) {
            if (!cities.contains(route.getFrom())) {
                cities.add(route.getFrom());
            }
        }
        return cities;
    }

    public static List<String> getCitiesTo() {
        ArrayList<String> cities = new ArrayList<>();
        for (Route route : routes) {
            if (!cities.contains(route.getTo())) {
                cities.add(route.getTo());
            }
        }
        return cities;
    }

}

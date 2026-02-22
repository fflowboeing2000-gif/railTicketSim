package ru.artem.railTicketSim.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import ru.artem.railTicketSim.model.Purchase;
import ru.artem.railTicketSim.storage.RouteStorage;

import java.util.ArrayList;
import java.util.UUID;

@Controller
public class PageController {

    ArrayList<Purchase> purchases = new ArrayList<>();

    @GetMapping("/")
    public String mainPage(Model model) {
        model.addAttribute("citiesFrom", RouteStorage.getCitiesFrom());
        model.addAttribute("citiesTo", RouteStorage.getCitiesTo());
        return "index";
    }

    @GetMapping("/search")
    public String searchRoutes(Model model, @RequestParam String from, @RequestParam String to) {
        model.addAttribute("routes", RouteStorage.getRoutesByFromAndTo(from, to));
        return "search";
    }

    @GetMapping("/ticket/{id}")
    public String bookingTicket(@PathVariable int id, Model model) {
        model.addAttribute("ticket", RouteStorage.getRouteById(id));
        return "ticket";
    }

    @GetMapping("/purchase/{id}")
    public String buyedTicket(Model model, @PathVariable int id, @RequestParam String name, @RequestParam String passport) {
        Purchase p = new Purchase(name, passport, RouteStorage.getRouteById(id));
        purchases.add(p);
        model.addAttribute("purchase", p);
        return "purchased";

    }

    @GetMapping("/validator/{id}")
    public String validateTicket(Model model, @PathVariable UUID id) {
        model.addAttribute("isValid", false);
        for (Purchase purchase : purchases) {
            System.out.println(purchase.getUuid());
            System.out.println(id);
            if (id.equals(purchase.getUuid()) && purchase.getStatus()){
                System.out.println(true);
                model.addAttribute("isValid", true);
                purchase.setStatus();
                break;
            }

        }
        return "validator";
    }
}

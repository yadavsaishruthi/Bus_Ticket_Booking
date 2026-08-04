package com.example.demo;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TicketController {

    @Autowired
    private BusService busService;

    @Autowired
    private TicketService ticketService;

    @Autowired
    private UserService userService;

    // Home Page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Login Page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Register Page
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // Register User
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, Model model) {

        User existingUser = userService.findByEmail(user.getEmail());

        if (existingUser != null) {
            model.addAttribute("error", "Email already registered");
            return "register";
        }

        userService.registerUser(user);

        return "redirect:/login";
    }

    // Login
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session,
                            Model model) {

        email = email.trim();
        password = password.trim();

        if ("admin@gmail.com".equals(email)
                && "admin123".equals(password)) {

            session.setAttribute("admin", true);
            session.setAttribute("loggedInUser", email);

            return "redirect:/admin";
        }

        User user = userService.loginUser(email, password);

        if (user == null) {
            model.addAttribute("error", "Invalid Email or Password");
            return "login";
        }

        session.setAttribute("loggedInUser", user.getEmail());

        if (session.getAttribute("selectedBusId") != null) {

            Integer busId = (Integer) session.getAttribute("selectedBusId");

            session.removeAttribute("selectedBusId");

            return "redirect:/bookBus/" + busId;
        }

        return "redirect:/";
    }

    // Search Bus Page
    @GetMapping("/searchBus")
    public String searchBusPage() {
        return "searchBus";
    }

    @PostMapping("/searchBus")
    public String searchBus(@RequestParam String source,
                            @RequestParam String destination,
                            Model model) {

        model.addAttribute("buses",
                busService.searchBus(source, destination));

        return "searchBus";
    }

    // Book Bus
    @GetMapping("/bookBus/{id}")
    public String bookBus(@PathVariable Integer id,
                          HttpSession session,
                          Model model) {

        if (session.getAttribute("loggedInUser") == null) {

            session.setAttribute("selectedBusId", id);

            return "redirect:/login";
        }

        Bus bus = busService.getBus(id);

        Ticket ticket = new Ticket();

        ticket.setBusNumber(bus.getBusNumber());
        ticket.setBusName(bus.getBusName());
        ticket.setSourceStation(bus.getSource());
        ticket.setDestinationStation(bus.getDestination());
        ticket.setDepartureTime(bus.getDepartureTime());
        ticket.setArrivalTime(bus.getArrivalTime());
        ticket.setFare(bus.getFare());
        ticket.setSeats(bus.getSeats());

        model.addAttribute("ticket", ticket);

        return "index";
    }

    // Save Ticket
    @PostMapping("/save")
    public String save(@ModelAttribute Ticket ticket,
                       HttpSession session) {

        String email =
                (String) session.getAttribute("loggedInUser");

        if (email == null) {
            return "redirect:/login";
        }

        ticket.setEmail(email);

        Bus bus =
                busService.getBusByBusNumber(ticket.getBusNumber());

        if (bus != null && bus.getSeats() > 0) {

            bus.setSeats(bus.getSeats() - 1);

            busService.saveBus(bus);
        }

        ticketService.saveTicket(ticket);

        return "redirect:/tickets";
    }

    // User Tickets
    @GetMapping("/tickets")
    public String viewTickets(HttpSession session,
                              Model model) {

        Boolean admin =
                (Boolean) session.getAttribute("admin");

        if (admin != null && admin) {

            model.addAttribute("tickets",
                    ticketService.getAllTickets());

            return "admin";
        }

        String email =
                (String) session.getAttribute("loggedInUser");

        if (email == null) {
            return "redirect:/login";
        }

        model.addAttribute("tickets",
                ticketService.getTicketsByEmail(email));

        return "tickets";
    }

    // Admin Page
    @GetMapping("/admin")
    public String admin(HttpSession session,
                        Model model) {

        Boolean admin =
                (Boolean) session.getAttribute("admin");

        if (admin == null || !admin) {
            return "redirect:/login";
        }

        model.addAttribute("tickets",
                ticketService.getAllTickets());

        return "admin";
    }

    // Add Bus Page
    @GetMapping("/addBus")
    public String addBusPage(HttpSession session,
                             Model model) {

        Boolean admin =
                (Boolean) session.getAttribute("admin");

        if (admin == null || !admin) {
            return "redirect:/login";
        }

        model.addAttribute("bus", new Bus());

        return "add-bus";
    }

    // Save Bus
    @PostMapping("/saveBus")
    public String saveBus(@ModelAttribute Bus bus) {

        busService.saveBus(bus);

        return "redirect:/busList";
    }

    // Bus List
    @GetMapping("/busList")
    public String busList(HttpSession session,
                          Model model) {

        Boolean admin =
                (Boolean) session.getAttribute("admin");

        if (admin == null || !admin) {
            return "redirect:/login";
        }

        model.addAttribute("buses",
                busService.getAllBuses());

        return "busList";
    }

    // Delete Bus
    @GetMapping("/deleteBus/{id}")
    public String deleteBus(@PathVariable Integer id) {

        busService.deleteBus(id);

        return "redirect:/busList";
    }

    // Delete Ticket
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {

        Ticket ticket = ticketService.getTicket(id);

        if (ticket != null) {

            Bus bus =
                    busService.getBusByBusNumber(
                            ticket.getBusNumber());

            if (bus != null) {

                bus.setSeats(bus.getSeats() + 1);

                busService.saveBus(bus);
            }

            ticketService.deleteTicket(id);
        }

        return "redirect:/tickets";
    }

    // Admin Delete Ticket
    @GetMapping("/adminDelete/{id}")
    public String adminDelete(@PathVariable Integer id) {

        Ticket ticket = ticketService.getTicket(id);

        if (ticket != null) {

            Bus bus =
                    busService.getBusByBusNumber(
                            ticket.getBusNumber());

            if (bus != null) {

                bus.setSeats(bus.getSeats() + 1);

                busService.saveBus(bus);
            }

            ticketService.deleteTicket(id);
        }

        return "redirect:/admin";
    }

    // Contact
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.removeAttribute("loggedInUser");
        session.removeAttribute("admin");

        session.invalidate();

        return "redirect:/";
    }
}
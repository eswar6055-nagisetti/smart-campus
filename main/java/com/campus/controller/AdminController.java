package com.campus.controller;

import com.campus.entity.Event;
import com.campus.service.EventService;
import com.campus.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EventService eventService;

    @Autowired
    private RegistrationService registrationService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, @RequestParam(required = false) String department, @RequestParam(required = false) String type) {
        model.addAttribute("events", eventService.searchEvents(department, type));
        return "admin/dashboard";
    }

    @GetMapping("/event/new")
    public String newEventForm(Model model) {
        model.addAttribute("event", new Event());
        return "admin/event-form";
    }

    @PostMapping("/event")
    public String saveEvent(@Valid @ModelAttribute("event") Event event, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/event-form";
        }
        eventService.createOrUpdateEvent(event);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/event/edit/{id}")
    public String editEvent(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getEventById(id));
        return "admin/event-form";
    }

    @GetMapping("/event/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/event/stats/{id}")
    public String eventStats(@PathVariable Long id, Model model) {
        Event event = eventService.getEventById(id);
        model.addAttribute("event", event);
        model.addAttribute("registrations", registrationService.getEventRegistrations(id));
        model.addAttribute("count", registrationService.getRegistrationCount(id));
        return "admin/event-stats";
    }

    @GetMapping("/event/export/{id}")
    public void exportToCsv(@PathVariable Long id, jakarta.servlet.http.HttpServletResponse response) throws java.io.IOException {
        Event event = eventService.getEventById(id);
        java.util.List<com.campus.entity.Registration> registrations = registrationService.getEventRegistrations(id);

        response.setContentType("text/csv");
        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=event_" + id + "_registrations.csv";
        response.setHeader(headerKey, headerValue);

        try (java.io.PrintWriter writer = response.getWriter()) {
            writer.println("Registration ID,Student Name,Username,Email,Phone,Address,Registration Date");
            
            for (com.campus.entity.Registration reg : registrations) {
                com.campus.entity.User user = reg.getUser();
                writer.println(String.format("%d,\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"",
                    reg.getId(),
                    escapeCsv(user.getFullName()),
                    escapeCsv(user.getUsername()),
                    escapeCsv(user.getEmail()),
                    escapeCsv(user.getPhone()),
                    escapeCsv(user.getAddress()),
                    reg.getRegistrationDate().toString()
                ));
            }
        }
    }

    private String escapeCsv(String data) {
        if (data == null) return "";
        return data.replace("\"", "\"\"");
    }
}

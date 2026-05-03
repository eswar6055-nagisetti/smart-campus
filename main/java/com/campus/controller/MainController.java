package com.campus.controller;

import com.campus.entity.Event;
import com.campus.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MainController {

    @Autowired
    private EventService eventService;

    @GetMapping("/")
    public String index(Model model) {
        List<Event> upcomingEvents = eventService.getAllEvents();
        model.addAttribute("events", upcomingEvents);
        return "index";
    }
}

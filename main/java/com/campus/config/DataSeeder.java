package com.campus.config;

import com.campus.entity.Event;
import com.campus.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private final EventRepository eventRepository;

    public DataSeeder(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only add if we have fewer than 10 events
        if (eventRepository.count() < 10) {
            Event e1 = new Event();
            e1.setTitle("AI & Machine Learning Bootcamp");
            e1.setDescription("A 3-day intensive bootcamp covering neural networks, deep learning, and hands-on AI projects using Python and TensorFlow. Perfect for beginners and advanced students!");
            e1.setEventDate(LocalDateTime.now().plusDays(10).withHour(10).withMinute(0));
            e1.setDepartment("Computer Science");
            e1.setType("Bootcamp");
            e1.setCapacity(150);

            Event e2 = new Event();
            e2.setTitle("Annual Cultural Fest: SYNCHRONIZE 2026");
            e2.setDescription("The biggest cultural festival of the year! Join us for music, dance battles, art exhibitions, and amazing celebrity guest performances.");
            e2.setEventDate(LocalDateTime.now().plusDays(30).withHour(18).withMinute(0));
            e2.setDepartment("Student Affairs");
            e2.setType("Cultural");
            e2.setCapacity(2000);

            Event e3 = new Event();
            e3.setTitle("Cybersecurity Hackathon 24H");
            e3.setDescription("A grueling 24-hour hackathon to find and exploit vulnerabilities in simulated enterprise networks. Huge cash prizes for the winning team!");
            e3.setEventDate(LocalDateTime.now().plusDays(15).withHour(8).withMinute(0));
            e3.setDepartment("Information Technology");
            e3.setType("Hackathon");
            e3.setCapacity(300);

            Event e4 = new Event();
            e4.setTitle("Future Leaders Business Summit");
            e4.setDescription("Network with top CEOs and industry leaders. Learn about corporate strategy, entrepreneurship, and global financial markets.");
            e4.setEventDate(LocalDateTime.now().plusDays(20).withHour(14).withMinute(30));
            e4.setDepartment("Business School");
            e4.setType("Seminar");
            e4.setCapacity(500);

            Event e5 = new Event();
            e5.setTitle("Robotics & Drone Expo");
            e5.setDescription("A futuristic showcase of student-built autonomous robots, drone racing tournaments, and IoT smart home solutions. Open to all tech enthusiasts.");
            e5.setEventDate(LocalDateTime.now().plusDays(5).withHour(11).withMinute(0));
            e5.setDepartment("Electrical Engineering");
            e5.setType("Expo");
            e5.setCapacity(400);

            eventRepository.saveAll(Arrays.asList(e1, e2, e3, e4, e5));
            System.out.println("-------------------------------------------------");
            System.out.println("SUCCESSFULLY SEEDED 5 NEW EVENTS TO THE DATABASE!");
            System.out.println("-------------------------------------------------");
        }
    }
}

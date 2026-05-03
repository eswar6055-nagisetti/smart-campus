package com.campus;

import com.campus.entity.Event;
import com.campus.entity.User;
import com.campus.repository.EventRepository;
import com.campus.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize Default Users
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            admin.setFullName("System Administrator");
            admin.setEmail("admin@smartcampus.local");
            admin.setPhone("555-0000");
            admin.setAddress("Administration Building, Room 101");
            userRepository.save(admin);
            
            User student = new User();
            student.setUsername("student");
            student.setPassword(passwordEncoder.encode("student123"));
            student.setRole("ROLE_STUDENT");
            student.setFullName("John Doe");
            student.setEmail("student@university.edu");
            student.setPhone("555-1234");
            student.setAddress("Dormitory A, Room 405");
            userRepository.save(student);
            
            System.out.println("Initialized default users: admin/admin123 and student/student123");
        }

        // Initialize Default Events
        if (eventRepository.count() == 0) {
            Event event1 = new Event();
            event1.setTitle("TANTRAZ 2026 – Annual National-Level Tech Fest");
            event1.setDescription("Features 18+ technical events including Street Coding, Code Sprint, AI Arena, Puzzle Pop, and hardware design challenges.");
            event1.setEventDate(LocalDateTime.of(2026, 2, 18, 9, 0));
            event1.setDepartment("Vel Tech University Student Council");
            event1.setType("TECH_FEST");
            event1.setCapacity(500);

            Event event2 = new Event();
            event2.setTitle("DATANEX'26 – National Level Technical Symposium");
            event2.setDescription("Focused on data analytics, machine learning models, paper presentations on AI/Data Science, and predictive modeling challenges.");
            event2.setEventDate(LocalDateTime.of(2026, 2, 11, 10, 0));
            event2.setDepartment("School of Computing (Department of CSE - Data Science)");
            event2.setType("SYMPOSIUM, DATA_SCIENCE");
            event2.setCapacity(300);

            Event event3 = new Event();
            event3.setTitle("ILIZIAM 2026 – IT Department Symposium");
            event3.setDescription("Core technical challenges including Blind Coding, Code Debugging, Technical Paper Presentations, and Tech-Treasure Hunts.");
            event3.setEventDate(LocalDateTime.of(2026, 1, 30, 9, 30));
            event3.setDepartment("Department of Information Technology");
            event3.setType("SYMPOSIUM, IT");
            event3.setCapacity(250);

            Event event4 = new Event();
            event4.setTitle("NDA-VT 2026 (NDT & E in Dialogue and Application)");
            event4.setDescription("Specialized technical workshop and dialogue focusing on industrial testing, material science, and engineering applications.");
            event4.setEventDate(LocalDateTime.of(2026, 4, 10, 10, 0));
            event4.setDepartment("Vel Tech – Dr. Baldev Raj Non-Destructive Testing Lab");
            event4.setType("WORKSHOP, CORE_ENGINEERING");
            event4.setCapacity(150);

            Event event5 = new Event();
            event5.setTitle("SRASS 2026 (Dr. Sagunthala Rangarajan Annual-Research Scholar Symposium)");
            event5.setDescription("High-level technical paper presentations, poster sessions, and prototype demonstrations by university research scholars.");
            event5.setEventDate(LocalDateTime.of(2026, 5, 1, 9, 0)); // Assigned to May 1st for Spring 2026
            event5.setDepartment("Office of Research and Development");
            event5.setType("SYMPOSIUM");
            event5.setCapacity(200);

            eventRepository.save(event1);
            eventRepository.save(event2);
            eventRepository.save(event3);
            eventRepository.save(event4);
            eventRepository.save(event5);
            
            System.out.println("Initialized 5 sample events into the database.");
        }
    }
}

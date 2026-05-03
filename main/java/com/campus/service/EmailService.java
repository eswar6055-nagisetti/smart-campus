package com.campus.service;

import com.campus.entity.Event;
import com.campus.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;
    
    @Value("${spring.mail.username:admin@smartcampus.com}")
    private String fromEmail;

    public void sendAdminNotification(Event event, User student) {
        String subject = "New Registration: " + event.getTitle();
        String body = String.format(
            "Hello Admin,\n\n" +
            "A new student has registered for an upcoming event!\n\n" +
            "Event Details:\n" +
            "- Title: %s\n" +
            "- Department: %s\n" +
            "- Date: %s\n\n" +
            "Student Details:\n" +
            "- Full Name: %s\n" +
            "- Username: %s\n" +
            "- Contact Email: %s\n" +
            "- Phone Number: %s\n" +
            "- Address: %s\n\n" +
            "Regards,\nSmart Campus System",
            event.getTitle(), event.getDepartment(), event.getEventDate(), 
            student.getFullName(), student.getUsername(), student.getEmail(), 
            student.getPhone(), student.getAddress()
        );

        // OPTION B: Simulate Email in Console
        System.out.println("\n========================================================");
        System.out.println("📧 EMAIL SIMULATION (Sent to Admin)");
        System.out.println("========================================================");
        System.out.println("SUBJECT: " + subject);
        System.out.println("--------------------------------------------------------");
        System.out.println(body);
        System.out.println("========================================================\n");

        // OPTION A: Attempt Real Email via SMTP
        try {
            if (mailSender != null && !fromEmail.equals("your.email@gmail.com")) {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom(fromEmail);
                message.setTo("nagisettieswar@gmail.com"); // Sending notification to the Admin's real email
                message.setSubject(subject);
                message.setText(body);
                mailSender.send(message);
                System.out.println("✅ Real email successfully sent via SMTP!");
            } else {
                System.out.println("⚠️ Real email was NOT sent because SMTP credentials (username/password) are not configured in application.properties yet.");
            }
        } catch (Exception e) {
            System.err.println("❌ Failed to send real email: " + e.getMessage());
        }
    }
}

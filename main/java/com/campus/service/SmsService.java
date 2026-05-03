package com.campus.service;

import com.campus.entity.Event;
import com.campus.entity.User;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    @Value("${twilio.account-sid:your_account_sid_here}")
    private String accountSid;

    @Value("${twilio.auth-token:your_auth_token_here}")
    private String authToken;

    @Value("${twilio.phone-number:+1234567890}")
    private String twilioPhoneNumber;

    @Value("${admin.mobile-number:+0987654321}")
    private String adminMobileNumber;

    @PostConstruct
    public void init() {
        if (!accountSid.equals("your_account_sid_here")) {
            Twilio.init(accountSid, authToken);
            System.out.println("✅ Twilio SDK initialized successfully.");
        }
    }

    public void sendAdminSmsNotification(Event event, User student) {
        String smsBody = String.format(
            "Smart Campus Alert: %s has registered for %s! Check email for details.",
            student.getFullName(), event.getTitle()
        );

        // Simulate SMS to terminal
        System.out.println("\n========================================================");
        System.out.println("📱 SMS SIMULATION (Sent to Mobile: " + adminMobileNumber + ")");
        System.out.println("========================================================");
        System.out.println(smsBody);
        System.out.println("========================================================\n");

        if (accountSid.equals("your_account_sid_here")) {
            System.out.println("⚠️ Real SMS was NOT sent because Twilio credentials are not configured in application.properties.");
            return;
        }

        try {
            Message message = Message.creator(
                    new PhoneNumber(adminMobileNumber), // To
                    new PhoneNumber(twilioPhoneNumber), // From
                    smsBody
            ).create();
            
            System.out.println("✅ Real SMS successfully sent! Message SID: " + message.getSid());
        } catch (Exception e) {
            System.err.println("❌ Failed to send real SMS: " + e.getMessage());
        }
    }
}

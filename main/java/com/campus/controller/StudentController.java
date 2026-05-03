package com.campus.controller;

import com.campus.entity.Event;
import com.campus.entity.Registration;
import com.campus.entity.User;
import com.campus.security.CustomUserDetails;
import com.campus.service.EventService;
import com.campus.service.RegistrationService;
import com.campus.service.EmailService;
import com.campus.service.SmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private EventService eventService;

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private SmsService smsService;

    @GetMapping("/dashboard")
    public String dashboard(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userDetails.getUser();
        List<Registration> registrations = registrationService.getUserRegistrations(user.getId());
        model.addAttribute("registrations", registrations);
        return "student/dashboard";
    }

    @PostMapping("/register/{eventId}")
    public String registerForEvent(@PathVariable Long eventId, @AuthenticationPrincipal CustomUserDetails userDetails, RedirectAttributes redirectAttributes) {
        try {
            Event event = eventService.getEventById(eventId);
            registrationService.registerForEvent(userDetails.getUser(), event);
            emailService.sendAdminNotification(event, userDetails.getUser());
            // smsService.sendAdminSmsNotification(event, userDetails.getUser()); // Temporarily disabled, using Email instead
            redirectAttributes.addFlashAttribute("successMessage", "Successfully registered for event!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/";
    }

    @GetMapping("/cancel/{regId}")
    public String cancelRegistration(@PathVariable Long regId) {
        registrationService.cancelRegistration(regId);
        return "redirect:/student/dashboard";
    }

    @GetMapping(value = "/ticket/{id}/qr", produces = MediaType.IMAGE_PNG_VALUE)
    @ResponseBody
    public ResponseEntity<byte[]> getTicketQr(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        try {
            Registration reg = registrationService.getRegistrationById(id);
            if (reg == null || !reg.getUser().getId().equals(userDetails.getUser().getId())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            
            String eventTitle = reg.getEvent() != null ? reg.getEvent().getTitle() : "N/A";
            String attendeeName = (reg.getUser().getFullName() != null && !reg.getUser().getFullName().trim().isEmpty()) 
                                    ? reg.getUser().getFullName() 
                                    : reg.getUser().getUsername();
                                    
            String qrContent = "Ticket ID: REG-" + reg.getId() + "\n" +
                               "Event: " + eventTitle + "\n" +
                               "Attendee: " + attendeeName;
                               
            byte[] image = com.campus.util.QRCodeGenerator.generateQRCodeImage(qrContent);
            if (image == null) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
            
            return ResponseEntity.ok()
                    .header(org.springframework.http.HttpHeaders.CACHE_CONTROL, "max-age=3600")
                    .body(image);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

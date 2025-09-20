package com.example.farmmate.Controller.GEvent;

import com.example.farmmate.Entities.GEvent.Notification;
import com.example.farmmate.Services.GEvent.NotificationService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("notifications")
@AllArgsConstructor
@CrossOrigin("*")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/user")
    public List<Notification> getUserNotifications(HttpSession session) {
        Long idUser = (Long) session.getAttribute("userId");
        System.out.println("SESSION ID : " + session.getId());
        System.out.println("Utilisateur connecté, notifiaction : " + session.getAttribute("userId"));        System.out.println("SESSION IDNotfictaion : " + idUser);
        if (idUser == null) {
            idUser = 3L;
        }
        return notificationService.getUserNotifications(idUser);
    }

    @PutMapping("/{id}/read")
    public void markNotificationAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
    }


    @GetMapping("/reminder")
    public ResponseEntity<String> testReminderNow() {
        notificationService.checkAndSendEventReminders();
        return ResponseEntity.ok("✅ Vérification manuelle terminée : rappels envoyés si nécessaire.");
    }

}

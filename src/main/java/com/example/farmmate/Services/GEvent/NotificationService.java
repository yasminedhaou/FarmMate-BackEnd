package com.example.farmmate.Services.GEvent;

import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Notification;
import com.example.farmmate.Entities.GEvent.Participation;
import com.example.farmmate.Repositories.GEvent.NotificationRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final IParticipationService participationService;

    public void createParticipationSuccessNotification(Participation participation) {
        Notification notification = new Notification();
        notification.setUserId(participation.getIdUser());
        notification.setMessage("Votre participation à l'événement " + participation.getEvenement().getNom() + " a été enregistrée avec succès!");
        notification.setDateCreation(new Date());
        notification.setRead(false);
        notification.setType("PARTICIPATION_SUCCESS");
        notification.setEvenement(participation.getEvenement());

        notificationRepository.save(notification);
    }

    @Scheduled(fixedRate = 15 * 60 * 1000) // Toutes les 15 minutes
    public void checkAndSendEventReminders() {
        // Date d'aujourd'hui + 1 (demain)
        LocalDate tomorrow = LocalDate.now().plusDays(1);

        // Récupérer toutes les participations
        List<Participation> participations = participationService.findAll();

        for (Participation participation : participations) {
            Evenement event = participation.getEvenement();
            if (event == null || event.getDateDebEvent() == null) {
                continue; // Sécurité pour éviter les erreurs null
            }

            // Convertir Date -> LocalDate
            LocalDate eventDate = event.getDateDebEvent()
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            // Vérifier si l'événement commence demain
            if (eventDate.equals(tomorrow)) {
                boolean alreadyReminded = notificationRepository.existsByUserIdAndEvenement_IdEventAndType(
                        participation.getIdUser(),
                        event.getIdEvent(),
                        "EVENT_REMINDER"
                );

                if (!alreadyReminded) {
                    Notification notification = new Notification();
                    notification.setUserId(participation.getIdUser());
                    notification.setMessage("🔔 Rappel : L'événement '" + event.getNom() + "' commence demain !");
                    notification.setDateCreation(new Date());
                    notification.setRead(false);
                    notification.setType("EVENT_REMINDER");
                    notification.setEvenement(event);
                    notificationRepository.save(notification);
                }
            }
        }
    }


    private boolean isSameDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTime(date1);
        cal2.setTime(date2);
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH) &&
                cal1.get(Calendar.DAY_OF_MONTH) == cal2.get(Calendar.DAY_OF_MONTH);
    }

    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByDateCreationDesc(userId);
    }

    public void markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification non trouvée"));
        notification.setRead(true);
        notificationRepository.save(notification);
    }
}

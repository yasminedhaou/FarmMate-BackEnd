package com.example.farmmate.Services.GEvent;

import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.MessagerieEvent;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.EventRepository;
import com.example.farmmate.Repositories.GEvent.IMessageEvent;
import com.example.farmmate.Repositories.GEvent.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
@Service
@AllArgsConstructor
public class MessagerieService implements IMessagerieEvent {

    @Autowired
    private EventRepository EventRepo;
    @Autowired
    private UserRepo UserRepo;
    @Autowired
    private IMessageEvent  messageRepo;

    @Override
    public MessagerieEvent sendMessage(Long eventId, Long senderId, String content) {
        User sender = UserRepo.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        Evenement event = EventRepo.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));

        MessagerieEvent msg = new MessagerieEvent();
        msg.setEvent(event);
        msg.setSender(sender);
        msg.setTimestamp(LocalDateTime.now());
        msg.setContent(content);  // This line should set the content

        return messageRepo.save(msg);
    }


    @Override
    public List<MessagerieEvent> getMessagesByEvent(Long eventId) {
        return messageRepo.findAllByEvent_IdEvent(eventId);
    }

    @Override
    public List<MessagerieEvent> getMessagesFromOthers(Long eventId, Long senderId) {
        return  messageRepo.findByEvent_IdEventAndSender_IdUserNot(eventId, senderId);
    }




}

package com.example.farmmate.Controller.GEvent;



import com.example.farmmate.Entities.GEvent.MessageRequest;
import com.example.farmmate.Entities.GEvent.MessagerieEvent;
import com.example.farmmate.Services.GEvent.IMessagerieEvent;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api/messages")
public class MessageController {
    @Autowired
    private  IMessagerieEvent messageService;



    @PostMapping("/send/{eventId}")
    public MessagerieEvent sendMessage(
            @PathVariable Long eventId,
            @RequestBody MessageRequest messageRequest,
            HttpSession session
    ) {
        Long senderId = (Long) session.getAttribute("userId");
        System.out.println("SESSION ID : " + session.getId());
        System.out.println("Utilisateur connecté, id Mesgg : " + session.getAttribute("userId"));

        if (senderId == null) {
            senderId = 2L; // Valeur par défaut
        }
        return messageService.sendMessage(eventId, senderId, messageRequest.getContent());
    }



    @GetMapping("/event/{eventId}")
    public List<MessagerieEvent> getMessagesByEvent(@PathVariable Long eventId) {
        return messageService.getMessagesByEvent(eventId);
    }

    @GetMapping("/eventGrp/{eventId}")
    public List<MessagerieEvent> getMessagesFromOthers(@PathVariable Long eventId,HttpSession session) {
        Long senderId = (Long) session.getAttribute("id");
        if (senderId == null) {
            senderId = 2L;
        }
        return messageService.getMessagesFromOthers(eventId,senderId);
    }
//    @GetMapping("/myMsg/{eventId}/{senderID}")
//    public List<MessagerieEvent> getmesMesg(@PathVariable Long eventId,HttpSession session) {
//        Long senderId = (Long) session.getAttribute("id");
//        if (senderId == null) {
//            senderId = 2L;
//        }
//        return messageService.findBySenderId(eventId,senderId);
//    }

}


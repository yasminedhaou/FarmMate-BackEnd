package com.example.farmmate.Services.GEvent;

import com.example.farmmate.Entities.GEvent.MessagerieEvent;

import java.util.List;

public interface IMessagerieEvent {
    MessagerieEvent sendMessage(Long eventId, Long senderId, String content);
    List<MessagerieEvent> getMessagesByEvent(Long eventId);
    List<MessagerieEvent> getMessagesFromOthers(Long eventId, Long senderId);
  //  List<MessagerieEvent> findBySenderId(Long eventId, Long senderId);

}

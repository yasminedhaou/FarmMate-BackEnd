package com.example.farmmate.Repositories.GEvent;

import com.example.farmmate.Entities.GEvent.MessagerieEvent;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMessageEvent extends JpaRepository<MessagerieEvent, Long> {
    List<MessagerieEvent> findAllByEvent_IdEvent(Long eventIdEvent);
   // List<MessagerieEvent> findBySenderId(Long eventId, Long senderId);
    List<MessagerieEvent> findByEvent_IdEventAndSender_IdUserNot(Long eventIdEvent, long senderIdUser);
    //  List<MessagerieEvent> findByEventIdOrderByTimestampAsc(Long eventId);
}

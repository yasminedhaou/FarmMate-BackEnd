package com.example.farmmate.Entities.GEvent;

import com.example.farmmate.Entities.Guser.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.security.Timestamp;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class MessagerieEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_url", nullable = true)
    private String roomUrl;

    private String content;


    private LocalDateTime timestamp;
    @PrePersist
    public void prePersist() {
        if (this.timestamp == null) {
            this.timestamp = LocalDateTime.now();
        }
    }

    @ManyToOne
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Evenement event;

    private LocalDateTime dateEnvoi = LocalDateTime.now();

    // Constructors
    public MessagerieEvent() {}

    public MessagerieEvent(String content, LocalDateTime timestamp, User sender, Evenement event) {
        this.content = content;
        this.timestamp = timestamp;
        this.sender = sender;
        this.event = event;
    }
}

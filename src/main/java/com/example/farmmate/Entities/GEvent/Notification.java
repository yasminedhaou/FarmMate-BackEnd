package com.example.farmmate.Entities.GEvent;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String message;
    private Date dateCreation;
    private boolean isRead;
    private String type;
    
    @ManyToOne
    @JoinColumn(name = "evenement_id")
    private Evenement evenement;
}

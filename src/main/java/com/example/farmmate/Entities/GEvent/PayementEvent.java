package com.example.farmmate.Entities.GEvent;

import com.example.farmmate.Entities.Guser.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter

@ToString
@NoArgsConstructor
@AllArgsConstructor

@FieldDefaults(level = AccessLevel.PRIVATE)
public class PayementEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stripePaymentId;

    private Double amount;

    private LocalDateTime paymentDate;

    private String status;

    @ManyToOne
    private User user;

    @ManyToOne
    private Evenement evenement;
}
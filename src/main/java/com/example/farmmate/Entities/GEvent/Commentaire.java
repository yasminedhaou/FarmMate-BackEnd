package com.example.farmmate.Entities.GEvent;


import com.example.farmmate.Entities.Guser.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Commentaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idCommentaire;
    String description;

    private String sentiment;

     Long userId ;
    private Date dateCommentaire;

    @ManyToOne
    @JoinColumn(name = "evenement_id")
    private Evenement evenement;

  private  String UserName;

    // Données d'analyse
    private Double sentimentScore; // Score entre -1 et 1


    @PrePersist
    private void prePersist() {
        if (evenement != null) {
            // Si l'événement existe, on peut récupérer son ID
            this.eventId = evenement.getIdEvent();
        }
    }

    // Ajout de eventId comme attribut, mais cet ID est généré à partir de l'événement
    private Long eventId;
    @JsonIgnore  // ✅ Évite d'envoyer des objets imbriqués inutiles
    @OneToMany(mappedBy = "commentaire", cascade = CascadeType.ALL)
    private Set<Reponse> reponses = new HashSet<>();

    public Commentaire(String description,long userId) {
    this.userId = userId;
        this.description = description;
    }
}

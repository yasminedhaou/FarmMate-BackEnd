package com.example.farmmate.Entities.GEvent;


import com.example.farmmate.Entities.Guser.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.LocalDate;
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
public class Evenement  implements Serializable  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idEvent;
    String nom;
    Date dateDebEvent;
    Date dateFinEvent;
    String localisation;
    float prix;
    String description;
    int capacite;
    @Enumerated(EnumType.STRING)
    private TypeEvent categorie;

    @JsonIgnore
    @OneToMany(mappedBy = "event", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private Set<MessagerieEvent> messages = new HashSet<>();

    String image;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "createur_id")
    private User createur;

    @JsonIgnore  // ✅ Évite d'envoyer des objets imbriqués inutiles
    @OneToMany(cascade = CascadeType.PERSIST)
    private Set<User> participants = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "evenement", cascade = CascadeType.ALL)
    private Set<Participation> participations = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "evenement", cascade = CascadeType.REMOVE)
    private Set<Commentaire> commentaires;


    // Ajout de eventId comme attribut, mais cet ID est généré à partir de l'événement
    private Long creatorId ;

    public Evenement(String nom, Date dateDebEvent, Date dateFinEvent, String localisation,
                     float prix, String description, int capacite, TypeEvent categorie, String image) {
        this.nom = nom;
        this.dateDebEvent = dateDebEvent;
        this.dateFinEvent = dateFinEvent;
        this.localisation = localisation;
        this.prix = prix;
        this.description = description;
        this.capacite = capacite;
        this.categorie = categorie;
        this.image = image; // l'image peut être l'URL ou le chemin du fichier
    }
}



package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Participation;
import com.example.farmmate.Entities.GEvent.TypeEvent;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.*;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@AllArgsConstructor

public class EventService implements IEventService {
    @Autowired
    private EventRepository EventRepo;
    @Autowired
    private UserRepo UserRepo;
    @Autowired
    private CommentaireRepository commentaireRepo;
    @Autowired
    private ParticipationRepo participationRepo;
    @Autowired
    private EventRepository eventRepository;


    // l,ajoutt
    @Override
    public Evenement ajouterEvenement(Evenement event, long idUser) {
        User user = UserRepo.findById(idUser).orElse(null);
        event.setCreateur(user);
        return EventRepo.save(event);
    }

// UPDATE  devent :
    @Override
    public Evenement updateEvenement(Long idEvent, Evenement event) {
        Evenement event1 = EventRepo.findById(idEvent).orElse(null);

        if (event1 == null) {
            throw new RuntimeException("Événement non trouvé avec id: " + idEvent);
        }
        if (event.getNom() != null && !event.getNom().equals(event1.getNom())) {
            event1.setNom(event.getNom());
        }
        if (event.getDescription() != null && !event.getDescription().equals(event1.getDescription())) {
            event1.setDescription(event.getDescription());
        }
        if (event.getCategorie() != null && !event.getCategorie().equals(event1.getCategorie())) {
            event1.setCategorie(event.getCategorie());
        }
        if (event.getLocalisation() != null && !event.getLocalisation().equals(event1.getLocalisation())) {
            event1.setLocalisation(event.getLocalisation());
        }
        if (event.getDateDebEvent() != null && !event.getDateDebEvent().equals(event1.getDateDebEvent())) {
            event1.setDateDebEvent(event.getDateDebEvent());
        }

        if (event.getDateFinEvent() != null && !event.getDateFinEvent().equals(event1.getDateFinEvent())) {
            event1.setDateFinEvent(event.getDateFinEvent());
        }
        if ( event.getPrix() != event1.getPrix()) {
            event1.setPrix(event.getPrix());
        }
        if ( event.getCapacite()!= event1.getCapacite() && event.getCapacite() != 0) {
            event1.setCapacite(event.getCapacite());
        }
        return EventRepo.save(event1);
    }


    // recherche :
    @Override
    public Evenement FindEvenement(Long idEvent) {
        return EventRepo.findById(idEvent).orElse(null) ;
    }



    // recherche par Nom :
    @Override
    public List<Evenement> FindEvenementByNom(String nom) {
        List<Evenement> evenements = EventRepo.findByNom(nom);
        return evenements.isEmpty() ? null : evenements;
    }

//    @Override
//    public List<Evenement> FindEvenementByLocation(String location) {
//        List<Evenement> evenements = EventRepo.findby(location);
//        return evenements.isEmpty() ? null : evenements;
//    }

    @Override
    public List<Evenement> FindEvenementByCategory(TypeEvent categorie) {
        List<Evenement> evenements = EventRepo.findByCategorie(categorie);
        return evenements.isEmpty() ? null : evenements;
    }


    @Override
    public void deleteEvenement(Long idEvent) {
        Evenement evenement = EventRepo.findById(idEvent).orElseThrow(() -> new RuntimeException("Événement non trouvé"));
        for (Commentaire commentaire : evenement.getCommentaires()) {
            commentaireRepo.delete(commentaire);
        }


        EventRepo.deleteById(idEvent);
    }

    @Override
    public void deleteAllEvenement(List<Long> idEvent) {
        if (idEvent != null && !idEvent.isEmpty()) {
            EventRepo.deleteAllById(idEvent);
        }

    }

    @Override
    public List<Evenement> findAll() {
        return   EventRepo.findAll();
    }


    @Override
    public Evenement ParticipantsToEvent(long idEvent, long idParticipant) {
        Evenement event = EventRepo.findById(idEvent).orElse(null);
        if (event == null) {
            throw new EntityNotFoundException("Événement non trouvé avec l'ID : " + idEvent);
        }
        User user = UserRepo.findById(idParticipant).orElse(null);
        if (user == null) {
            throw new EntityNotFoundException("Participant non trouvé avec l'ID : " + idParticipant);
        }
        if (event.getParticipants() == null) {
            event.setParticipants(new HashSet<>());
        }
        event.getParticipants().add(user);
        return EventRepo.save(event);
    }
@Override
    public List<Commentaire> evenetCommentaire(long idEvent) {
        Evenement event = EventRepo.findById(idEvent).orElse(null);
        if (event == null) {
            throw new EntityNotFoundException("Événement non trouvé avec l'ID : " + idEvent);
        }
        return new ArrayList<>(event.getCommentaires());

    }



    @Override
    public List<Evenement> findByCreateur(long iduser) {
        return EventRepo.findByCreateur_IdUser(iduser);
    }




    public TypeEvent findMostParticipatedCategory(Long userId) {
        List<Participation> participations = participationRepo.findParticipationByidUser(userId);
        Map<TypeEvent, Long> categoryCount = new HashMap<>();
        for (Participation p : participations) {
            TypeEvent category = p.getEvenement().getCategorie();
            categoryCount.put(category, categoryCount.getOrDefault(category, 0L) + 1);
        }
        return categoryCount.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }


    //stat:
    @Override
    public List<CategorieStatDTO> getStatsParCategorieParCreateur(Long idCreateur) {
        List<Object[]> results = EventRepo.countParticipantsByCategorieAndCreateur(idCreateur);
        System.out.println("Résultats bruts : " + results.size());

        List<CategorieStatDTO> stats = new ArrayList<>();
        for (Object[] row : results) {
            // row[1] correspond à e.categorie dans ta requête
            Object rawCategorie = row[1];
            TypeEvent categorie;

            if (rawCategorie instanceof Number) {
                // Si stocké en base comme ordinal (int)
                int ordinal = ((Number) rawCategorie).intValue();
                categorie = TypeEvent.values()[ordinal];
            } else if (rawCategorie instanceof String) {
                // Si stocké comme chaîne (EnumType.STRING)
                categorie = TypeEvent.valueOf((String) rawCategorie);
            } else if (rawCategorie instanceof TypeEvent) {
                // Si déjà un enum
                categorie = (TypeEvent) rawCategorie;
            } else {
                throw new IllegalArgumentException("Type de catégorie inattendu : " + rawCategorie.getClass());
            }

            Long nb = ((Number) row[2]).longValue(); // row[2] = COUNT(p.idParticipation)

            stats.add(new CategorieStatDTO(categorie.name(), nb));
        }

        return stats;
    }




}

package com.example.farmmate.Services.GEvent;



import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Participation;
import com.example.farmmate.Entities.GEvent.TypeEvent;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.CategorieStatDTO;

import java.util.List;

public interface IEventService {

    Evenement updateEvenement( Long idEven,Evenement event);
    Evenement FindEvenement(Long idEvent);
   List<Evenement>  FindEvenementByNom(String nom);
   List<Evenement>  FindEvenementByCategory(TypeEvent category);

    void deleteEvenement(Long idEvent);
    void deleteAllEvenement(List<Long> idEvent);

    List<Evenement> findAll();
    Evenement ParticipantsToEvent (long idEvent,  long idParticipant);
    Evenement ajouterEvenement(Evenement event, long idUser);
    List<Commentaire> evenetCommentaire(long idEvent) ;
    List<Evenement> findByCreateur(long idUser);
    List<CategorieStatDTO> getStatsParCategorieParCreateur(Long idCreateur);

    // Evenement ParticipantsToEvent (long idEvent, long idUser );
}

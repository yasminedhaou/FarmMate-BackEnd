package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Participation;

import java.util.List;
import java.util.Map;

public interface IParticipationService {
    public boolean checkUserParticipation(Long eventId, Long userId);
    Participation addParticipation(long iduser,long idEvent);
    Participation updateParticipation(Participation participation);
    Participation FindParticipation(Long idParticipation);
    void deleteEvenement(Long idParticipation);
    List<Participation> findAll();
    List <Participation>getParticipationByIduser(long idUser);
    List <Participation>findAllByEvenement(Evenement evenement);
    public Map<String, Long> getParticipationStatistics() ;

}



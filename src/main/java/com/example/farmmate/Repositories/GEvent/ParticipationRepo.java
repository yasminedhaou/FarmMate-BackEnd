package com.example.farmmate.Repositories.GEvent;

import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Participation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ParticipationRepo extends JpaRepository<Participation,Long> {
    Participation findTopByOrderByIdParticipationDesc();
    boolean existsByEvenementAndIdUser(Evenement evenement, Long userId);
    List<Participation> findAllByEvenement(Evenement evenement);
    List<Participation> findParticipationByidUser(long idUser);

    @Query("SELECT p.evenement.idEvent, COUNT(p) FROM Participation p GROUP BY p.evenement.idEvent")
    List<Object[]> getParticipationStatsPerEvent();
    int countByEvenement (Evenement evenement);


}

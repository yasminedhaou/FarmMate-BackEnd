package com.example.farmmate.Repositories.GEvent;

import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.TypeEvent;
import com.example.farmmate.Entities.Guser.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EventRepository  extends JpaRepository<Evenement,Long> {

    List<Evenement> findByNom(String nom);
    List<Evenement>  findByCategorie(TypeEvent categorie);
    List<Evenement> findByCreateur_IdUser(Long idUser);
    @Query("""
    SELECT e.createur.idUser, e.categorie, COUNT(p.idParticipation)
    FROM Participation p 
    JOIN p.evenement e 
    WHERE e.createur.idUser= :idCreateur
    GROUP BY e.createur.idUser, e.categorie
""")
    List<Object[]> countParticipantsByCategorieAndCreateur(@Param("idCreateur") Long idCreateur);






}

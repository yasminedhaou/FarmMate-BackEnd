package com.example.farmmate.Repositories.GEvent;

import com.example.farmmate.Entities.GEvent.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentaireRepository extends JpaRepository<Commentaire,Long> {
    List<Commentaire> findByEventId(Long eventId);


}

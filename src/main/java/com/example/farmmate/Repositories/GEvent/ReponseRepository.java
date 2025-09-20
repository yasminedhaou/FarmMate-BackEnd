package com.example.farmmate.Repositories.GEvent;

import com.example.farmmate.Entities.GEvent.Reponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReponseRepository  extends JpaRepository<Reponse,Long> {
    List<Reponse> findReponseByCommentaire_IdCommentaire(long idCommentaire);
}

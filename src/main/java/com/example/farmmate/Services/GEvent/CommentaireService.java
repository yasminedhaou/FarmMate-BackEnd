package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.CommentaireRepository;
import com.example.farmmate.Repositories.GEvent.EventRepository;
import com.example.farmmate.Repositories.GEvent.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashSet;
import java.util.List;

@Service
@AllArgsConstructor
public class CommentaireService implements ICommentaireSevice{

    private   UserRepo userRepo;
    private CommentaireRepository commRepo;
    private EventRepository eventRepo;
    @Override
    public Commentaire addCommentaire(Commentaire commentaire,long idEvent ) {
        Evenement event = eventRepo.findById(idEvent).orElse(null);
        if (event==null) {
            throw new IllegalArgumentException("Evenet ne existe pas !!");

        }


        if (event.getCommentaires() == null) {
            event.setCommentaires(new HashSet<>());
        }
        commentaire.setDateCommentaire(new Date());
        event.getCommentaires().add(commentaire);
        commentaire.setEvenement(event);
        return commRepo.save(commentaire);
    }

    @Override
    public Commentaire updateCommentaire(long idComm,Commentaire commentaire) {
        Commentaire comm=commRepo.findById(idComm).orElse(null);
        if (comm==null) {
            throw new IllegalArgumentException("Comm ne existe pas !!");
        }
        commentaire.setEvenement(comm.getEvenement());
        commentaire.setUserId(comm.getUserId());
        if(commentaire.getDescription()!=null && !commentaire.getDescription().equals(comm.getDescription())) {
            comm.setDescription(commentaire.getDescription());
        }
        return   commRepo.save(comm);
    }

    @Override
    public Commentaire FindCommentaire(Long idCommentaire) {
        return commRepo.findById(idCommentaire).orElse(null) ;
    }

    @Override
    public void deleteCommentaire(Long idCommentaire) {
        commRepo.deleteById(idCommentaire);
    }

    @Override
    public void deletAllCommentaire(List<Long> idcomm) {
        if (idcomm != null && !idcomm.isEmpty()) {
            commRepo.deleteAllById(idcomm);
        }
    }


    @Override
    public List<Commentaire> findAll() {
        return commRepo.findAll();
    }

    public List<Commentaire> getCommentairesByEvent(Long eventId) {
        return commRepo.findByEventId(eventId);
    }
}

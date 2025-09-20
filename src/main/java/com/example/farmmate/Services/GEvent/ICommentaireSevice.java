package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Commentaire;

import java.util.List;

public interface ICommentaireSevice {
    Commentaire addCommentaire(Commentaire  commentaire,long idEvent);
    Commentaire updateCommentaire(long idComm,Commentaire commentaire);
    Commentaire FindCommentaire(Long idCommentaire);
    void deleteCommentaire(Long idCommentaire);
    void  deletAllCommentaire(List<Long> idcomm);
    List<Commentaire> findAll();
    public List<Commentaire> getCommentairesByEvent(Long eventId);
}

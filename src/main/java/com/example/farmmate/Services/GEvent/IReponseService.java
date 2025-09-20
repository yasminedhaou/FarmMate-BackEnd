package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Reponse;

import java.util.List;

public interface IReponseService {
    Reponse AjouterReponse(Reponse reponse , long idComm , long idUser);
    Reponse updateReponse(long idReponse , Reponse reponse);
    Reponse FindReponse(Long idReponse);
    void deleteReponse(Long idReponse);
    List<Reponse>GetReponseById(long idCommentaire);
    List<Reponse> findAll();



}

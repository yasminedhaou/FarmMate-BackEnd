package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Entities.GEvent.Reponse;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.CommentaireRepository;
import com.example.farmmate.Repositories.GEvent.ReponseRepository;
import com.example.farmmate.Repositories.GEvent.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@AllArgsConstructor
public class ReponseService implements IReponseService{
   @Autowired
    private ReponseRepository reponseRepo;
   @Autowired
   private CommentaireRepository commentaireRepo;
    @Autowired
    private UserRepo userRepo;

    @Override
    public Reponse AjouterReponse(Reponse reponse, long idComm , long idUser) {
        User user = userRepo.findById(idUser).orElse(null);
        Commentaire comment = commentaireRepo.findById(idComm).orElse(null);
        if (comment == null) {
            throw new EntityNotFoundException("Événement non trouvé avec l'ID : " +idComm       );
        }
        if (comment.getReponses() == null) {
            comment.setReponses(new HashSet<>());
        }
        comment.getReponses().add(reponse);
        reponse.setCommentaire(comment);
        reponse.setUserId(idUser);
        return reponseRepo.save(reponse);
    }

    @Override
    public Reponse updateReponse(long idReponse, Reponse reponse) {
        Reponse rep = reponseRepo.findById(idReponse).orElseThrow(null);
        if(rep == null) {
            throw new EntityNotFoundException();
        }
        if(reponse.getContenu() != null && !reponse.getContenu().equals(rep)) {
            rep.setContenu(reponse.getContenu());
        }
      rep.setContenu(reponse.getContenu());
        return reponseRepo.save(rep);
    }

    @Override
    public Reponse FindReponse(Long idReponse) {
        return reponseRepo.findById(idReponse).orElse(null);
    }

    @Override
    public void deleteReponse(Long idReponse) {
    reponseRepo.deleteById(idReponse);
    }

    @Override
    public List <Reponse> GetReponseById(long idCommentaire) {
        return  reponseRepo.findReponseByCommentaire_IdCommentaire(idCommentaire);
    }

    @Override
    public List<Reponse> findAll() {
        return reponseRepo.findAll();
    }


}

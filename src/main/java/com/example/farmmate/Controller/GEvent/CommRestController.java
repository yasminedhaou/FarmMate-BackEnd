package com.example.farmmate.Controller.GEvent;


import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Reponse;
import com.example.farmmate.Entities.GEvent.TypeEvent;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.CommentaireRepository;
import com.example.farmmate.Repositories.GEvent.UserRepo;
import com.example.farmmate.Services.GEvent.ICommentaireSevice;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:4200") // Autoriser les requêtes frontend
@RestController
@RequestMapping("Commentaire")
@AllArgsConstructor
public class CommRestController {
    @Autowired
    private ICommentaireSevice commentaireSevice;

    UserRepo userRepository;
    @Autowired
    private CommentaireRepository commentaireRepository;

    @PostMapping("addCommentaire/{idEvent}")
    public Commentaire addCommentaire(
            @RequestBody Commentaire commentaire, // On attend un objet JSON
            @PathVariable long idEvent,
            HttpSession session) {
        Long idUser = (Long) session.getAttribute("userId");
        System.out.println("idUserCommmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmm: " + idUser);
        if (idUser == null) {
            idUser = 2L; // ID temporaire pour test
            session.setAttribute("idUser", idUser);
        }

        // Associer l'eventId et userId au commentaire avant de l'enregistrer
        commentaire.setEventId(idEvent);
        commentaire.setUserId(idUser);

        return commentaireSevice.addCommentaire(commentaire, idEvent);
    }


    @PutMapping("updateCommentaire/{idComm}")
    public Commentaire updateCommentaire(@RequestBody Commentaire commentaire, @PathVariable long idComm) {
        return commentaireSevice.updateCommentaire(idComm, commentaire);
    }


    @GetMapping("getCommentaire/{idCommentaire}")
    public Commentaire findCommentaire(@PathVariable Long idCommentaire) {
        return commentaireSevice.FindCommentaire(idCommentaire);
    }

    @GetMapping("getall")
    public List<Commentaire> findAll() {
        return commentaireRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Commentaire::getDateCommentaire).reversed())
                .collect(Collectors.toList());
    }

    @DeleteMapping("/delete/{idComm}")
    public void deleteCommentaire(@PathVariable Long idComm) {
        commentaireSevice.deleteCommentaire(idComm);
    }

    @DeleteMapping("/deleteAll")
    public void deleteCommentaire(@RequestBody List<Long> idComm) {
        commentaireSevice.deletAllCommentaire(idComm);
    }

    @GetMapping("/getComm/{eventId}")
    public List<Commentaire> getCommentairesByEvent(@PathVariable Long eventId) {
        List<Commentaire> commentaires = commentaireSevice.getCommentairesByEvent(eventId);
        System.out.println("Commentaires récupérés pour l'événement " + eventId + ": " + commentaires);
        for (Commentaire commentaire : commentaires) {
            Long userId = commentaire.getUserId();
            User user = userRepository.findById(userId).orElse(null);

            if (user != null) {
                commentaire.setUserName("user nnnmeeeeeeeee" + user.getUsername());
                System.out.printf("user nemMA88888888888888888888888888888" + user.getUsername());
                commentaire.setUserName(user.getUsername());
            }
        }
        return commentaires;
    }


}
package com.example.farmmate.Controller.GEvent;


import com.example.farmmate.Entities.GEvent.Reponse;
import com.example.farmmate.Services.GEvent.IReponseService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Reponse")
@AllArgsConstructor
@CrossOrigin("*")
public class ReponseRestController {
    @Autowired
    private IReponseService reponseService;


    @PostMapping("AjouterReponse/{idComm}")
    public Reponse AjouterReponse(@PathVariable long idComm, @RequestBody Reponse reponse , HttpSession session){
        Long idUser = (Long) session.getAttribute("userId");
        System.out.println("ID utilisateur en session : " + session.getAttribute("idUser"));

        if (idUser == null) {
            idUser = 1L; // ID temporaire pour test
            session.setAttribute("idUser", idUser);
        }
             return reponseService.AjouterReponse(reponse, idComm, idUser);

    }

    @PutMapping("updateReponse/{idRep}")
    public Reponse updateReponse(@RequestBody Reponse reponse , @PathVariable long  idRep){
        return reponseService.updateReponse(idRep,reponse);
    }

    @GetMapping("getReponse/{idReponse}")
    public Reponse  findReponse(@PathVariable Long idReponse){
        return reponseService.FindReponse(idReponse);
    }

    @GetMapping("getall")
    public List<Reponse> findAll(){
        return reponseService.findAll();
    }


    @GetMapping("/getReponsesCom/{idCommentaire}")
    public List<Reponse> getReponseById(@PathVariable Long idCommentaire) {
        return  reponseService.GetReponseById(idCommentaire);

    }



}

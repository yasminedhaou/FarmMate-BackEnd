package com.example.farmmate.Controller.GEvent;


import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Participation;
import com.example.farmmate.Repositories.GEvent.EventRepository;
import com.example.farmmate.Repositories.GEvent.ParticipationRepo;
import com.example.farmmate.Services.GEvent.IParticipationService;
import com.example.farmmate.Services.GEvent.NotificationService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

@RestController
@RequestMapping("participation")
@AllArgsConstructor
@CrossOrigin("*")
public class ParticipationRestController {

    @Autowired
    private IParticipationService ParticipationService;
    private EventRepository eventRepository;
    private ParticipationRepo RepoParticipation;

    @GetMapping("checkParticipation/{idEvent}")
    public boolean checkParticipation(@PathVariable long idEvent) {
        Optional<Evenement> optionalEvent = eventRepository.findById(idEvent);

        if (optionalEvent.isPresent()) {
            Evenement event = optionalEvent.get();
            int currentParticipants = RepoParticipation.countByEvenement(event);

            // Vérifie si l'événement est complet OU si la date est passée
            LocalDate today = LocalDate.now();
            LocalDate eventDate = Instant.ofEpochMilli(event.getDateDebEvent().getTime())
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            if (currentParticipants >= event.getCapacite() || eventDate.isBefore(today)) {
                return false; // Pas possible de participer
            } else {
                return true; // Participation possible
            }
        } else {
            throw new EntityNotFoundException("Evenement non trouvé pour l'ID : " + idEvent);
        }
    }




    @PostMapping("addParticipation/{idEvent}")
    public ResponseEntity<?> addParticipation(@PathVariable long idEvent, HttpSession session) {
        Long idUser = (Long) session.getAttribute("userId");
        System.out.println("SESSION ID : " + session.getId());
        System.out.println("Utilisateur connecté, IDparticppaanttttttttttttttttt : " + session.getAttribute("userId"));
        if (idUser == null) {
            idUser = 2L; // ID temporaire pour test
            session.setAttribute("idUser", idUser);
        }

        boolean alreadyParticipated = ParticipationService.checkUserParticipation(idEvent, idUser);

        Evenement event = eventRepository.findById(idEvent).get();
        int currentParticipationCount = event.getParticipations().size();
        boolean hasCapacity = currentParticipationCount < event.getCapacite();

        if (alreadyParticipated) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Vous avez déjà participé à cet événement.");
        }

        if (!hasCapacity) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("La capacité maximale de l'événement a été atteinte.");
        }

        Participation participation = ParticipationService.addParticipation(idEvent, idUser);
        return ResponseEntity.ok(participation);
    }
    @PutMapping("updateparticipation")
    public Participation updateParticipation(@RequestBody Participation  participation){
        return ParticipationService.updateParticipation(participation);
    }

    @GetMapping("getParticipationbyUser/{idUser}")
    public List <Participation> findParticipationbyUser(@PathVariable Long idUser){
        return ParticipationService.getParticipationByIduser(idUser);
    }


    @GetMapping("getParticipation/{idParticipation}")
    public Participation  findParticipation(@PathVariable Long idParticipation){
        return ParticipationService.FindParticipation(idParticipation);
    }

    @GetMapping("getall")
    public List<Participation> findAll(){
        return ParticipationService.findAll();
    }

    @GetMapping("getAllParticipation/{idEvent}")
    public List <Participation> findParticipationByEvent(@PathVariable long idEvent){
        Evenement evenement = eventRepository.findById(idEvent).orElse(null);
        return ParticipationService.findAllByEvenement(evenement);
    }


    @GetMapping("/state/participations")
    public Map<String, Long> getParticipationStatsPerEvent() {
        return ParticipationService.getParticipationStatistics();
    }


}

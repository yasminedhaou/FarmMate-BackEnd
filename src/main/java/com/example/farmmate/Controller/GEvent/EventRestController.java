package com.example.farmmate.Controller.GEvent;


import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.TypeEvent;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.CategorieStatDTO;
import com.example.farmmate.Repositories.GEvent.ParticipationRepo;
import com.example.farmmate.Repositories.GEvent.UserRepo;
import com.example.farmmate.Services.GEvent.EventService;
import com.example.farmmate.Services.GEvent.IEventService;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
@RestController
@RequestMapping("Event")
@AllArgsConstructor
public class EventRestController {

    @Autowired
    private IEventService EventService;
    @Autowired
    private EventService eventService;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ParticipationRepo participationRepo;

    @PostMapping("/ajoouterEvent")
    public Evenement ajoouterEvent(@RequestParam("nom") String nom,
                                   @RequestParam("dateDebEvent") @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateDebEvent,
                                   @RequestParam("dateFinEvent") @DateTimeFormat(pattern = "yyyy-MM-dd") Date dateFinEvent,
                                   @RequestParam("localisation") String localisation,
                                   @RequestParam("prix") float prix,
                                   @RequestParam("description") String description,
                                   @RequestParam("capacite") int capacite,
                                   @RequestParam("categorie") TypeEvent categorie,
                                   @RequestParam("image") MultipartFile image,
                                   HttpSession session) {

        Long idUser = (Long) session.getAttribute("userId");
        System.out.println("SESSION ID : " + session.getId());
        System.out.println("Utilisateur connecté, IDeveennent : " + session.getAttribute("userId"));

        if (idUser == null) {
            idUser = 2L; // ID temporaire pour test
            session.setAttribute("idUser", idUser);
        }

        // Si une image est reçue, tu peux la sauvegarder sur le serveur
        String imagePath = null;
        if (!image.isEmpty()) {
            try {
                // Logique pour enregistrer l'image, par exemple sur le disque
                String fileName = image.getOriginalFilename();
                imagePath = fileName;
                image.transferTo(new File(imagePath)); // Sauvegarde de l'image
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        Evenement evenement = new Evenement(nom, dateDebEvent, dateFinEvent, localisation, prix, description, capacite, categorie, imagePath);
        // Appel à ton service pour enregistrer l'événement
        return eventService.ajouterEvenement(evenement, idUser);
    }
//    @PostMapping("/ajoouterEvent")
//    public Evenement  ajoouterEvent(@RequestBody Evenement event, HttpSession session){
//        Long idUser = (Long) session.getAttribute("idUser");
//        System.out.println("ID utilisateur en session : " + session.getAttribute("idUser"));
//        System.out.println("Objet reçu dans le backend : " + event);
//
//
//        if (idUser == null) {
//            idUser = 1L; // ID temporaire pour test
//            session.setAttribute("idUser", idUser);
//        }
//        return EventService.ajouterEvenement(event, idUser);
//    }
//    @CrossOrigin(origins = "http://localhost:4200") // Allow only requests from this origin
//    @PostMapping("/ajoouterEvent/{id}")
//    public Evenement  ajoouterEvent(
//            @RequestBody Evenement event,
//          @PathVariable long id){
//
//        return EventService.ajouterEvenement(event, id);
//    }

    @PutMapping("updateEvent/{idEvent}")
    public Evenement updateEvent(@RequestBody Evenement event, @PathVariable Long idEvent) {
        return EventService.updateEvenement(idEvent, event);
    }

    @GetMapping("getEvent/{idEvent}")
    public Evenement findEvent(@PathVariable Long idEvent) {
        return EventService.FindEvenement(idEvent);
    }

    @GetMapping("getall")
    public List<Evenement> getAllOrdered(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        System.out.println("getalllllllllll" + userId);

        if (userId == null) {
            userId = 1L;
            session.setAttribute("idUser", userId);
        }

        TypeEvent favoriteCategory = eventService.findMostParticipatedCategory(userId);

        List<Evenement> participatedEvents = participationRepo.findParticipationByidUser(userId)
                .stream()
                .map(participation -> participation.getEvenement())
                .collect(Collectors.toList());

        List<Evenement> allEvents = eventService.findAll();

        // Séparer les événements passés et à venir
        LocalDate today = LocalDate.now();

        List<Evenement> upcomingEvents = allEvents.stream()
                .filter(event -> {
                    // Convertir la date en LocalDate pour comparer
                    LocalDate eventDate = event.getDateDebEvent().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();
                    return eventDate.isAfter(today);  // Événements à venir
                })
                .filter(event -> !participatedEvents.contains(event))
                .sorted(Comparator.comparing(Evenement::getDateDebEvent)) // Trier par date (proche en premier)
                .collect(Collectors.toList());

        List<Evenement> pastEvents = allEvents.stream()
                .filter(event -> {
                    // Convertir la date en LocalDate pour comparer
                    LocalDate eventDate = event.getDateDebEvent().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate();
                    return eventDate.isBefore(today); // Événements passés
                })
                .filter(event -> !participatedEvents.contains(event))
                .sorted((e1, e2) -> {
                    boolean isFav1 = e1.getCategorie().equals(favoriteCategory);
                    boolean isFav2 = e2.getCategorie().equals(favoriteCategory);

                    if (isFav1 && !isFav2) {
                        return -1; // Prioriser la catégorie favorite
                    } else if (!isFav1 && isFav2) {
                        return 1;  // Prioriser la catégorie favorite
                    } else {
                        return e1.getDateDebEvent().compareTo(e2.getDateDebEvent()); // Trier par date dans les passés
                    }
                })
                .collect(Collectors.toList());

        // Combiner les événements à venir et passés
        List<Evenement> sortedEvents = new ArrayList<>();
        sortedEvents.addAll(upcomingEvents);  // Ajouter les événements à venir en premier
        sortedEvents.addAll(pastEvents);      // Ajouter les événements passés après

        return sortedEvents;
    }







    @GetMapping("getallCommentaire/{idEvent}")
    public List<Commentaire> CommentaireAll(@PathVariable Long idEvent) {
        List<Commentaire> commentaires = eventService.evenetCommentaire(idEvent);

        for (Commentaire commentaire : commentaires) {
            Long userId = commentaire.getUserId();
            User user = userRepo.findById(userId).orElse(null);

            if (user != null) {
                commentaire.setUserName("user nnnmeeeeeeeee" + user.getUsername());
                System.out.printf("user nemMA88888888888888888888888888888" + user.getUsername());
                commentaire.setUserName(user.getUsername());
            }

        }
        commentaires.sort((c1, c2) -> c2.getDateCommentaire().compareTo(c1.getDateCommentaire()));

        return commentaires;
    }

    @GetMapping("/getEventByNom/{nom}")
    public List<Evenement> findAllByNom( @PathVariable String  nom){

        return EventService.FindEvenementByNom(nom);
    }

//    @GetMapping("/getEventByLocation/{location}")
//    public List<Evenement> FindAllByLocation( @PathVariable String  location){
//        return EventService.FindEvenementByLocation(location);
//    }
    @GetMapping("/getEventByCategories/{Category}")
    public List<Evenement> findAllByCategory( @PathVariable TypeEvent  Category){
        return EventService.FindEvenementByCategory(Category);
    }

    @DeleteMapping("/delet/{idEvent}")
    public ResponseEntity<Map<String, String>> deleteEvenement(@PathVariable Long idEvent) {
     EventService.deleteEvenement(idEvent);
          return ResponseEntity.ok(Collections.singletonMap("message", "Event removed"));

    }


    @DeleteMapping("/deleteAll")
    public ResponseEntity<Map<String, String>> deleteEvenements(@RequestBody List<Long> idEvents) {
        EventService.deleteAllEvenement(idEvents);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Événements supprimés avec succès !");
        return ResponseEntity.ok(response);
    }




    // Méthode pour ajouter un participant à un événement
    // Id user pour le mom statique apres l;integration avec user : iduser  Seesiion.getidUser.>
    // @("userId") Long userId)
    @PostMapping("/participants/{idEvent}/{idParticipant}")
    public Evenement  ParticipantsToEvent(
            @PathVariable long idEvent,
            @PathVariable long idParticipant) {
      return EventService.ParticipantsToEvent(idEvent, idParticipant);
    }
    @GetMapping("/getEventByCreateur/{createurId}")
    public List<Evenement> findAllByCreateur( @PathVariable long createurId) {
        return EventService.findByCreateur(createurId);
    }
    @GetMapping("/stats/{idCreateur}")
    public ResponseEntity<List<CategorieStatDTO>> getStatsParCategorie(@PathVariable Long idCreateur) {
        return ResponseEntity.ok(EventService.getStatsParCategorieParCreateur(idCreateur));
    }


}

package com.example.farmmate.Services.GEvent;


import com.example.farmmate.Entities.GEvent.Evenement;
import com.example.farmmate.Entities.GEvent.Participation;
import com.example.farmmate.Entities.Guser.User;
import com.example.farmmate.Repositories.GEvent.EventRepository;
import com.example.farmmate.Repositories.GEvent.ParticipationRepo;
import com.example.farmmate.Repositories.GEvent.UserRepo;
import jdk.jfr.Event;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor

public class ParticipationService implements IParticipationService{
    private final ParticipationRepo participationRepo;
    private ParticipationRepo paticipationRepo;
    private  EventRepository eventRepo;
    private UserRepo   userRepor;


    public String generateTicketNumber() {
        Participation lastParticipation = paticipationRepo
                .findTopByOrderByIdParticipationDesc();
        int nextNumber = 1;
        if (lastParticipation != null) {
            String lastNum = lastParticipation.getNumTicket();
            String numberPart = lastNum.replaceAll("\\D+", "");
            nextNumber = Integer.parseInt(numberPart) + 1;
        }
        return "FarmMate" + String.format("%03d", nextNumber);
    }

    @Override
    public boolean checkUserParticipation(Long eventId, Long userId) {
        Evenement evenement = eventRepo.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));
        boolean exists = participationRepo.existsByEvenementAndIdUser(evenement, userId);
        return exists;
    }


    @Override
    public Participation addParticipation(long idEvent, long iduser) {
        Evenement event = eventRepo.findById(idEvent).orElse(null);
        User user = userRepor.findById(iduser).orElse(null);
        if (event != null && user != null) {
            Participation participation = new Participation();
            participation.setIdUser(iduser);
            participation.setDateInscription(new Date());
            participation.setEvenement(event);
            participation.setNumTicket(generateTicketNumber());
            return paticipationRepo.save(participation);

        }
        return null;
    }

    @Override
    public Participation updateParticipation(Participation participation) {
        return paticipationRepo.save(participation);
    }

    @Override
    public Participation FindParticipation(Long idParticipation) {
        return  paticipationRepo.findById(idParticipation).orElse(null);
    }

    @Override
    public void deleteEvenement(Long idParticipation) {
        paticipationRepo.deleteById(idParticipation);
    }

    @Override
    public List<Participation> findAll() {
        return  paticipationRepo.findAll();
    }


    @Override
    public List<Participation> getParticipationByIduser(long idUser) {
        return  participationRepo.findParticipationByidUser(idUser);
    }

    @Override
    public List<Participation> findAllByEvenement(Evenement evenement) {
        return  paticipationRepo.findAllByEvenement(evenement);    }

    //state :
    public Map<String, Long> getParticipationStatistics() {
        List<Object[]> results = paticipationRepo.getParticipationStatsPerEvent();
        Map<String, Long> stats = new HashMap<>();

        for (Object[] row : results) {
            String eventName = (String) row[0];
            Long count = (Long) row[1];
            stats.put(eventName, count);
        }

        return stats;
    }


}

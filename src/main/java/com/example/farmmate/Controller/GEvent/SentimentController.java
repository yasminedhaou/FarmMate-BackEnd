package com.example.farmmate.Controller.GEvent;

import com.example.farmmate.Entities.GEvent.Commentaire;
import com.example.farmmate.Repositories.GEvent.CommentaireRepository;
import com.example.farmmate.Services.GEvent.HuggingFaceService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/sentiment")
public class SentimentController {
    @Autowired
    private CommentaireRepository commentaireRepository;

    @Autowired
    private HuggingFaceService huggingFaceService;

    @PostMapping("/analyse")
    public Commentaire analyze(@RequestBody Commentaire request) {
        String response = huggingFaceService.analyzeSentiment(request.getDescription());
        System.out.println("Réponse HuggingFace : " + response);

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode json = mapper.readTree(response);

            if (json.isArray() && json.size() > 0 && json.get(0).isArray()) {
                JsonNode innerArray = json.get(0);
                JsonNode topResult = innerArray.get(0); // top label

                String sentiment = topResult.get("label").asText();
                double score = topResult.get("score").asDouble();

                request.setSentiment(sentiment);
                request.setSentimentScore(score);
            }



        } catch (Exception e) {
            e.printStackTrace();
        }

        return request;
    }

}

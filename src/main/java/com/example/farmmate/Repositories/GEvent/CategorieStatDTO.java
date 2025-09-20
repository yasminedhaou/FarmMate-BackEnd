package com.example.farmmate.Repositories.GEvent;

public class CategorieStatDTO {
    private String categorie;
    private Long nbParticipants;

    // Constructeur
    public CategorieStatDTO(String categorie, Long nbParticipants) {
        this.categorie = categorie;
        this.nbParticipants = nbParticipants;
    }

    // Getters et setters
    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public Long getNbParticipants() {
        return nbParticipants;
    }

    public void setNbParticipants(Long nbParticipants) {
        this.nbParticipants = nbParticipants;
    }
}

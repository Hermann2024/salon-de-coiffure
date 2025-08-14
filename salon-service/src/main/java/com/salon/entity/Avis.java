package com.salon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "avis")
public class Avis {
    
    public static final Integer NOTE_MIN = 1;
    public static final Integer NOTE_MAX = 5;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @Min(1)
    @Max(5)
    private Integer note;
    
    @NotBlank
    private String commentaire;
    
    @NotNull
    private LocalDateTime dateCreation;
    
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    
    @ManyToOne
    @JoinColumn(name = "coiffeur_id")
    private Coiffeur coiffeur;
    
    @ManyToOne
    @JoinColumn(name = "salon_id")
    private Salon salon;
    
    public Avis() {}
    
    public Avis(Integer note, String commentaire) {
        this.note = note;
        this.commentaire = commentaire;
        this.dateCreation = LocalDateTime.now();
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getNote() {
        return note;
    }
    
    public void setNote(Integer note) {
        this.note = note;
    }
    
    public String getCommentaire() {
        return commentaire;
    }
    
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
    
    public LocalDateTime getDateCreation() {
        return dateCreation;
    }
    
    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public Client getClient() {
        return client;
    }
    
    public void setClient(Client client) {
        this.client = client;
    }
    
    public Coiffeur getCoiffeur() {
        return coiffeur;
    }
    
    public void setCoiffeur(Coiffeur coiffeur) {
        this.coiffeur = coiffeur;
    }
    
    public Salon getSalon() {
        return salon;
    }
    
    public void setSalon(Salon salon) {
        this.salon = salon;
    }
}

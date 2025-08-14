package com.salon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "rendez_vous")
public class RendezVous {
    
    public static final String STATUS_CONFIRME = "CONFIRME";
    public static final String STATUS_ANNULE = "ANNULE";
    public static final String STATUS_TERMINE = "TERMINE";
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    private LocalDateTime dateHeure;
    
    @NotNull
    private String service;
    
    @NotNull
    private String statut;
    
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    
    @ManyToOne
    @JoinColumn(name = "coiffeur_id")
    private Coiffeur coiffeur;
    
    @ManyToOne
    @JoinColumn(name = "salon_id")
    private Salon salon;
    
    private String commentaire;
    
    public RendezVous() {}
    
    public RendezVous(LocalDateTime dateHeure, String service, String statut) {
        this.dateHeure = dateHeure;
        this.service = service;
        this.statut = statut;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public LocalDateTime getDateHeure() {
        return dateHeure;
    }
    
    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }
    
    public String getService() {
        return service;
    }
    
    public void setService(String service) {
        this.service = service;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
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
    
    public String getCommentaire() {
        return commentaire;
    }
    
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}

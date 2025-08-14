package com.salon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Entity
@Table(name = "coiffeurs")
public class Coiffeur {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String nom;
    
    @NotBlank
    private String prenom;
    
    @NotBlank
    private String specialite;
    
    @NotNull
    private Integer experience;
    
    @NotBlank
    private String telephone;
    
    @NotBlank
    private String email;
    
    @ManyToOne
    @JoinColumn(name = "salon_id")
    private Salon salon;
    
    @OneToMany(mappedBy = "coiffeur", cascade = CascadeType.ALL)
    private List<RendezVous> rendezVous;
    
    @OneToMany(mappedBy = "coiffeur", cascade = CascadeType.ALL)
    private List<Avis> avis;
    
    public Coiffeur() {}
    
    public Coiffeur(String nom, String prenom, String specialite, Integer experience, String telephone, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.experience = experience;
        this.telephone = telephone;
        this.email = email;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public String getSpecialite() {
        return specialite;
    }
    
    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
    
    public Integer getExperience() {
        return experience;
    }
    
    public void setExperience(Integer experience) {
        this.experience = experience;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public Salon getSalon() {
        return salon;
    }
    
    public void setSalon(Salon salon) {
        this.salon = salon;
    }
    
    public List<RendezVous> getRendezVous() {
        return rendezVous;
    }
    
    public void setRendezVous(List<RendezVous> rendezVous) {
        this.rendezVous = rendezVous;
    }
    
    public List<Avis> getAvis() {
        return avis;
    }
    
    public void setAvis(List<Avis> avis) {
        this.avis = avis;
    }
}

package com.salon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

@Entity
@Table(name = "salons")
public class Salon {
    
    public static final String SALON_ID_1 = "SALON_1";
    public static final String SALON_ID_2 = "SALON_2";
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Column(unique = true)
    private String nom;
    
    @NotBlank
    private String adresse;
    
    @NotBlank
    private String telephone;
    
    @NotBlank
    private String email;
    
    @NotNull
    private String ville;
    
    @NotNull
    private String codePostal;
    
    @OneToMany(mappedBy = "salon", cascade = CascadeType.ALL)
    private List<Coiffeur> coiffeurs;
    
    @OneToMany(mappedBy = "salon", cascade = CascadeType.ALL)
    private List<Avis> avis;
    
    public Salon() {}
    
    public Salon(String nom, String adresse, String telephone, String email, String ville, String codePostal) {
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        this.ville = ville;
        this.codePostal = codePostal;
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
    
    public String getAdresse() {
        return adresse;
    }
    
    public void setAdresse(String adresse) {
        this.adresse = adresse;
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
    
    public String getVille() {
        return ville;
    }
    
    public void setVille(String ville) {
        this.ville = ville;
    }
    
    public String getCodePostal() {
        return codePostal;
    }
    
    public void setCodePostal(String codePostal) {
        this.codePostal = codePostal;
    }
    
    public List<Coiffeur> getCoiffeurs() {
        return coiffeurs;
    }
    
    public void setCoiffeurs(List<Coiffeur> coiffeurs) {
        this.coiffeurs = coiffeurs;
    }
    
    public List<Avis> getAvis() {
        return avis;
    }
    
    public void setAvis(List<Avis> avis) {
        this.avis = avis;
    }
}

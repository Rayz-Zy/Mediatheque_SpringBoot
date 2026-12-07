package iutmeaux.mmi.mediatheque.entites;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Realisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String nationalite;
    private String email;
    private int nombreFilmsRealises;

    @JsonIgnore
    @ManyToMany(mappedBy = "realisateurs")
    private List<Film> films;

    public Realisateur() {
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNationalite() {
        return nationalite;
    }

    public String getEmail() {
        return email;
    }

    public int getNombreFilmsRealises() {
        return nombreFilmsRealises;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNombreFilmsRealises(int nombreFilmsRealises) {
        this.nombreFilmsRealises = nombreFilmsRealises;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }
}
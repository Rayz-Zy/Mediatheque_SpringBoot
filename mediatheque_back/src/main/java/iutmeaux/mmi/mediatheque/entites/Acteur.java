package iutmeaux.mmi.mediatheque.entites;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Acteur {
    @Id
    private String code;

    private String nom;
    private String prenom;
    private int age;
    private String genre;
    private String nationalite;
    private String adresseMail;
    private String maisonEdition;

    @JsonIgnore
    @ManyToMany(mappedBy = "acteurs")
    private List<Film> films;

    public Acteur() {
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return age;
    }

    public String getGenre() {
        return genre;
    }

    public String getNationalite() {
        return nationalite;
    }

    public String getAdresseMail() {
        return adresseMail;
    }

    public String getMaisonEdition() {
        return maisonEdition;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public void setAdresseMail(String adresseMail) {
        this.adresseMail = adresseMail;
    }

    public void setMaisonEdition(String maisonEdition) {
        this.maisonEdition = maisonEdition;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }
}
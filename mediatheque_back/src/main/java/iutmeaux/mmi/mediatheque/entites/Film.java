package iutmeaux.mmi.mediatheque.entites;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.List;

@Entity
public class Film {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private int anneeSortie;
    private int longueur;
    private String nationalite;
    private int nombreOscars;

    @ManyToMany
    private List<Acteur> acteurs;

    @ManyToMany
    private List<Genre> genres;

    @ManyToMany
    private List<Realisateur> realisateurs;

    @JsonIgnore
    @ManyToMany(mappedBy = "films")
    private List<Mediatheque> mediatheques;

    public Film() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public int getAnneeSortie() {
        return anneeSortie;
    }

    public void setAnneeSortie(int anneeSortie) {
        this.anneeSortie = anneeSortie;
    }

    public int getLongueur() {
        return longueur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public int getNombreOscars() {
        return nombreOscars;
    }

    public void setNombreOscars(int nombreOscars) {
        this.nombreOscars = nombreOscars;
    }

    public List<Acteur> getActeurs() {
        return acteurs;
    }

    public void setActeurs(List<Acteur> acteurs) {
        this.acteurs = acteurs;
    }

    public List<Genre> getGenres() {
        return genres;
    }

    public void setGenres(List<Genre> genres) {
        this.genres = genres;
    }

    public List<Realisateur> getRealisateurs() {
        return realisateurs;
    }

    public void setRealisateurs(List<Realisateur> realisateurs) {
        this.realisateurs = realisateurs;
    }

    public List<Mediatheque> getMediatheques() {
        return mediatheques;
    }

    public void setMediatheques(List<Mediatheque> mediatheques) {
        this.mediatheques = mediatheques;
    }
}

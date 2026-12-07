package iutmeaux.mmi.mediatheque.entites;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Genre {
    @Id
    private String code;

    private String libelle;

    @JsonIgnore
    @ManyToMany(mappedBy = "genres")
    private List<Film> films;

    public Genre() {
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }
}
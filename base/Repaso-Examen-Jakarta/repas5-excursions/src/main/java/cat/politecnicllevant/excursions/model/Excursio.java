package cat.politecnicllevant.excursions.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Una excursió del club. És un JavaBean i, amb les anotacions, també una entitat de JPA.
 * Amb JDBC, les anotacions no fan res: només les llegeix JPA.
 */
@Entity
@Table(name = "excursio")
public class Excursio implements Serializable {

    private static final DateTimeFormatter FORMAT_DIA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // AUTO_INCREMENT: la posa MySQL
    private Integer id;

    // Tots els camps es diuen igual que la seva columna: no cal cap @Column
    private String nom;
    private String zona;
    private LocalDate dia;
    private Integer places;
    private int inscrits;

    public Excursio() {
    }

    /** Les regles de l'excursió tota sola. Torna la llista d'errors: si és buida, és correcta. */
    public List<String> valida() {
        List<String> errors = new ArrayList<>();
        if (nom == null || nom.isBlank() || nom.length() > 100) {
            errors.add("Falta el nom, o és massa llarg.");
        }
        if (zona == null || zona.isBlank() || zona.length() > 50) {
            errors.add("Falta la zona, o és massa llarga.");
        }
        if (dia == null || !dia.isAfter(LocalDate.now())) {
            errors.add("El dia ha de ser posterior a avui.");
        }
        if (places == null || places < 1 || places > 50) {
            errors.add("Les places han de ser entre 1 i 50.");
        }
        return errors;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public LocalDate getDia() {
        return dia;
    }

    public void setDia(LocalDate dia) {
        this.dia = dia;
    }

    public Integer getPlaces() {
        return places;
    }

    public void setPlaces(Integer places) {
        this.places = places;
    }

    public int getInscrits() {
        return inscrits;
    }

    public void setInscrits(int inscrits) {
        this.inscrits = inscrits;
    }

    // Propietats calculades, per a EL: ${e.diaText}, ${e.lliures}, ${e.completa}

    /** El dia a la nostra manera: 16/01/2027. */
    public String getDiaText() {
        return dia == null ? "" : dia.format(FORMAT_DIA);
    }

    public int getLliures() {
        return places == null ? 0 : places - inscrits;
    }

    public boolean isCompleta() {
        return getLliures() <= 0;
    }
}

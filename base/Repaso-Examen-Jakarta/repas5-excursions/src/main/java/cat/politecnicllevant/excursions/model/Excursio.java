package cat.politecnicllevant.excursions.model;


import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Una excursió del club. És un JavaBean.
 * Si triau JPA, l'heu d'anotar. Les regles (R5) també poden anar aquí, en un mètode valida().
 */
public class Excursio implements Serializable {

    private static final DateTimeFormatter FORMAT_DIA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Integer id;             // null mentre és nova: el posa MySQL (AUTO_INCREMENT)
    private String nom;
    private String zona;
    private LocalDate dia;
    private Integer places;
    private int inscrits;

    public Excursio() {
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

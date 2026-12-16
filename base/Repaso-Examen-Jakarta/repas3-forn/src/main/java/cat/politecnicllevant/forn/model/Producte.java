package cat.politecnicllevant.forn.model;

import java.io.Serializable;
import java.math.BigDecimal;

/** Un producte del forn. És un JavaBean. El preu és BigDecimal: els double no són exactes amb els cèntims. */
public class Producte implements Serializable {

    private String id;
    private String nom;
    private BigDecimal preu;

    public Producte() {
    }

    public Producte(String id, String nom, BigDecimal preu) {
        this.id = id;
        this.nom = nom;
        this.preu = preu;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public BigDecimal getPreu() {
        return preu;
    }

    public void setPreu(BigDecimal preu) {
        this.preu = preu;
    }
}

package cat.politecnicllevant.platges.model;

import java.io.Serializable;

/**
 * Una platja. És un JavaBean: constructor sense arguments, camps privats, getters i setters.
 * Les JSP hi accedeixen amb EL: ${platja.nom} crida getNom(), i ${platja.banderaBlava} crida isBanderaBlava().
 */
public class Platja implements Serializable {

    private int id;
    private String nom;
    private String municipi;
    private boolean banderaBlava;
    private int ocupacio;           // en %, de 0 a 100

    public Platja() {
    }

    public Platja(int id, String nom, String municipi, boolean banderaBlava, int ocupacio) {
        this.id = id;
        this.nom = nom;
        this.municipi = municipi;
        this.banderaBlava = banderaBlava;
        this.ocupacio = ocupacio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getMunicipi() {
        return municipi;
    }

    public void setMunicipi(String municipi) {
        this.municipi = municipi;
    }

    public boolean isBanderaBlava() {
        return banderaBlava;
    }

    public void setBanderaBlava(boolean banderaBlava) {
        this.banderaBlava = banderaBlava;
    }

    public int getOcupacio() {
        return ocupacio;
    }

    public void setOcupacio(int ocupacio) {
        this.ocupacio = ocupacio;
    }

    /** Propietat calculada: no té camp, però per a EL és una propietat com les altres: ${platja.plena} */
    public boolean isPlena() {
        return ocupacio >= 90;
    }
}

package cat.politecnicllevant.padel.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Una reserva d'una pista per a una hora d'avui. És un JavaBean.
 * pista i hora són Integer, i no int: poden ser null si el formulari arriba mal omplert.
 */
public class Reserva implements Serializable {

    private int id;             // el posa ReservaModel quan la guarda
    private String nom;
    private Integer pista;      // 1 o 2
    private Integer hora;       // de 9 a 21: la reserva dura una hora

    public Reserva() {
    }

    public Reserva(String nom, Integer pista, Integer hora) {
        this.nom = nom;
        this.pista = pista;
        this.hora = hora;
    }

    /**
     * Les regles que la reserva ha de complir tota sola. Torna la llista d'errors: si és buida, és correcta.
     *   - el nom no pot faltar, ni ser buit, ni tenir més de 40 lletres
     *   - la pista ha de ser la 1 o la 2
     *   - l'hora ha de ser entre les 9 i les 21 (totes dues incloses)
     * Recordau que pista i hora poden ser null.
     */
    public List<String> valida() {
        List<String> errors = new ArrayList<>();
        // PART 1. Les tres regles
        return errors;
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

    public Integer getPista() {
        return pista;
    }

    public void setPista(Integer pista) {
        this.pista = pista;
    }

    public Integer getHora() {
        return hora;
    }

    public void setHora(Integer hora) {
        this.hora = hora;
    }
}

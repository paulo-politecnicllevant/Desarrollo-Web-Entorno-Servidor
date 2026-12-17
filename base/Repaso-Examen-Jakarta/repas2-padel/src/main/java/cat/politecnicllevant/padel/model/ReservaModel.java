package cat.politecnicllevant.padel.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * El model: les reserves i les regles. Un sol objecte per a tota l'aplicació: ReservaModel.instancia().
 *
 * Les reserves són a la memòria: si l'aplicació es recarrega (cada vegada que compilau), tornen a ser les de l'inici.
 * Els mètodes són synchronized: Tomcat atén moltes peticions alhora amb el MATEIX objecte, i dues reserves
 * simultànies no han de poder agafar la mateixa pista i hora.
 */
public final class ReservaModel {

    private static final ReservaModel INSTANCIA = new ReservaModel();

    public static ReservaModel instancia() {
        return INSTANCIA;
    }

    private final List<Reserva> reserves = new ArrayList<>();
    private int darrerId = 0;

    private ReservaModel() {
        guarda(new Reserva("Aina", 1, 18));
        guarda(new Reserva("Biel", 2, 19));
        guarda(new Reserva("Maria", 1, 10));
    }

    /** Les reserves, ordenades per pista i per hora. Una còpia: qui la rep no pot canviar la llista del model. */
    public synchronized List<Reserva> reserves() {
        List<Reserva> copia = new ArrayList<>(reserves);
        copia.sort(Comparator.comparing(Reserva::getPista).thenComparing(Reserva::getHora));
        return copia;
    }

    /**
     * Guarda una reserva nova si és correcta. Torna la llista d'errors: buida si s'ha guardat.
     * Primer les regles de la reserva tota sola (valida), i després la que depèn de les reserves guardades.
     */
    public synchronized List<String> afegeix(Reserva reserva) {
        List<String> errors = reserva.valida();

        // Només ho miram si la pista i l'hora són correctes: si no, podrien ser null
        if (errors.isEmpty() && ocupada(reserva.getPista(), reserva.getHora())) {
            errors.add("La pista " + reserva.getPista() + " ja està reservada a les " + reserva.getHora() + " h.");
        }

        if (errors.isEmpty()) {
            guarda(reserva);
        }
        return errors;
    }

    /** Anul·la una reserva. Torna false si no n'hi havia cap amb aquest id. */
    public synchronized boolean anula(int id) {
        return reserves.removeIf(r -> r.getId() == id);
    }

    private boolean ocupada(int pista, int hora) {
        for (Reserva r : reserves) {
            if (r.getPista() == pista && r.getHora() == hora) {
                return true;
            }
        }
        return false;
    }

    private void guarda(Reserva reserva) {
        darrerId++;
        reserva.setId(darrerId);
        reserves.add(reserva);
    }
}

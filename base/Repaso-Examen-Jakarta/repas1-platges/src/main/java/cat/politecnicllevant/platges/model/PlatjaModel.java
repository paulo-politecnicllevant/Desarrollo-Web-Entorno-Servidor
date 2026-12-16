package cat.politecnicllevant.platges.model;

import java.util.List;

/**
 * El model: les dades i les regles. Els Servlets li demanen el que necessiten, i no saben d'on surt.
 * Un sol objecte per a tota l'aplicació (singleton): PlatjaModel.instancia().
 *
 * Les dades són dins el codi, i no canvien mai: no hi ha res a guardar.
 */
public final class PlatjaModel {

    private static final PlatjaModel INSTANCIA = new PlatjaModel();

    public static PlatjaModel instancia() {
        return INSTANCIA;
    }

    private final List<Platja> platges = List.of(
            new Platja(1, "Cala Agulla", "Capdepera", true, 60),
            new Platja(2, "Cala Mesquida", "Capdepera", true, 35),
            new Platja(3, "Sa Coma", "Sant Llorenç", true, 95),
            new Platja(4, "Cala Millor", "Son Servera", true, 80),
            new Platja(5, "S'Illot & Cala Morlanda", "Manacor", false, 50),
            new Platja(6, "Es Trenc", "Campos", false, 92));

    private PlatjaModel() {
    }

    /** Totes les platges. */
    public List<Platja> platges() {
        return platges;
    }

    /** Les platges d'un municipi. Sense municipi (null o buit), totes. */
    public List<Platja> platges(String municipi) {
        if (municipi == null || municipi.isBlank()) {
            return platges;
        }
        return platges.stream().filter(p -> p.getMunicipi().equals(municipi)).toList();
    }

    /** Els municipis, sense repetir i en ordre alfabètic. */
    public List<String> municipis() {
        return platges.stream().map(Platja::getMunicipi).distinct().sorted().toList();
    }

    /** La platja amb aquest id, o null si no n'hi ha cap. */
    public Platja platja(int id) {
        for (Platja platja : platges) {
            if (platja.getId() == id) {
                return platja;
            }
        }
        return null;
    }

    /** Quantes platges són plenes ara mateix. */
    public int plenes() {
        int plenes = 0;
        for (Platja platja : platges) {
            if (platja.isPlena()) {
                plenes++;
            }
        }
        return plenes;
    }
}

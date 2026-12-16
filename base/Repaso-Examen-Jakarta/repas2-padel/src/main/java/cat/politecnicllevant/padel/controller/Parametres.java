package cat.politecnicllevant.padel.controller;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Llegeix els paràmetres d'una petició i els converteix al tipus que toca.
 * És del controlador, no del model: treballa amb HttpServletRequest, és a dir, amb HTTP.
 *
 * Si un valor no hi és o no es pot convertir, torna null. Així un "abc" a l'hora no acaba en un error 500:
 * ja ho dirà Reserva.valida().
 */
final class Parametres {

    private Parametres() {
    }

    /** El text sense espais al principi ni al final, o null si no hi és. */
    static String text(HttpServletRequest req, String nom) {
        String valor = req.getParameter(nom);
        return valor == null ? null : valor.strip();
    }

    /** El nombre enter, o null si no hi és o no és un nombre. */
    static Integer enter(HttpServletRequest req, String nom) {
        try {
            return Integer.valueOf(text(req, nom));
        } catch (NumberFormatException e) {         // valueOf(null) també llança aquesta excepció
            return null;
        }
    }
}

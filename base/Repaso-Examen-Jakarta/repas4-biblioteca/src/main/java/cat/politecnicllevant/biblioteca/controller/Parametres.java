package cat.politecnicllevant.biblioteca.controller;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Llegeix els paràmetres d'una petició i els converteix al tipus que toca.
 * Si un valor no hi és o no es pot convertir, torna null: així un "abc" no acaba en un error 500.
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
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

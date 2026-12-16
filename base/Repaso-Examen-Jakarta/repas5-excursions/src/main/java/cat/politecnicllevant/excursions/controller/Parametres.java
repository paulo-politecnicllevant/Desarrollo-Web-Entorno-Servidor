package cat.politecnicllevant.excursions.controller;

import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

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

    /** Un <input type="date"> sempre envia la data així: 2027-01-16. Torna null si no hi és o no és una data. */
    static LocalDate data(HttpServletRequest req, String nom) {
        try {
            return LocalDate.parse(text(req, nom));
        } catch (DateTimeParseException | NullPointerException e) {
            return null;
        }
    }
}

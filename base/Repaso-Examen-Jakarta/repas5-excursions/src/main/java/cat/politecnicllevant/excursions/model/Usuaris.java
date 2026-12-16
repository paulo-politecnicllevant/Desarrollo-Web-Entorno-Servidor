package cat.politecnicllevant.excursions.model;

import java.util.Map;

/**
 * Els socis del club.
 * Contrasenyes en clar dins el codi: només per aprendre, mai en una aplicació de veres.
 */
public final class Usuaris {

    private static final Map<String, String> CONTRASENYES = Map.of(
            "joana", "joana123",
            "pau", "pau123");

    private Usuaris() {
    }

    /** Torna true si el nom existeix i la contrasenya és la seva. */
    public static boolean autentica(String nom, String contrasenya) {
        return nom != null && contrasenya != null && contrasenya.equals(CONTRASENYES.get(nom));
    }
}

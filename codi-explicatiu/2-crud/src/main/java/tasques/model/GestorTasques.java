package tasques.model;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * El model. No sap res d'HTTP: diu si una tasca existeix, i el controlador ho tradueix a un codi d'estat.
 * Les tasques són a memòria, en un Map per id: si reiniciau l'aplicació, tornen les tres de l'inici.
 * A la passa 3 seran a MySQL, i el controlador no canviarà.
 *
 * Hi ha un sol GestorTasques per a totes les peticions, i en poden arribar dues alhora:
 * per això els mètodes són synchronized.
 */
@Service
public class GestorTasques {

    private final Map<Integer, Tasca> tasques = new LinkedHashMap<>();
    private int seguent = 4;            // El pròxim id, com un AUTO_INCREMENT

    public GestorTasques() {
        afegeix(1, "Instal·lar IntelliJ", true, LocalDate.of(2026, 12, 4));
        afegeix(2, "Llegir què és REST", false, LocalDate.of(2027, 1, 15));
        afegeix(3, "Provar l'API amb el navegador", false, null);
    }

    /** Les tres tasques de l'inici. */
    private void afegeix(int id, String titol, boolean feta, LocalDate dataLimit) {
        Tasca tasca = new Tasca();
        tasca.setId(id);
        tasca.setTitol(titol);
        tasca.setFeta(feta);
        tasca.setDataLimit(dataLimit);
        tasques.put(id, tasca);
    }

    /** Totes, o només les fetes o les no fetes. Una còpia: la llista no canvia mentre Jackson l'escriu. */
    public synchronized List<Tasca> llista(Boolean feta) {
        return tasques.values().stream()
                .filter(t -> feta == null || t.isFeta() == feta)
                .toList();
    }

    /** Buit si no n'hi ha cap amb aquest id. */
    public synchronized Optional<Tasca> cerca(int id) {
        return Optional.ofNullable(tasques.get(id));
    }

    /** La guarda amb un id nou, i la torna. */
    public synchronized Tasca crea(Tasca tasca) {
        // L'id el tria el servidor. PROVA 3: comentau aquesta línia, i enviau un POST amb "id": 1
        tasca.setId(seguent++);
        tasques.put(tasca.getId(), tasca);
        return tasca;
    }

    /** Buit si no existeix. Canvia tots els camps, menys l'id. */
    public synchronized Optional<Tasca> modifica(int id, Tasca dades) {
        Tasca tasca = tasques.get(id);
        if (tasca == null) {
            return Optional.empty();
        }
        tasca.setTitol(dades.getTitol());
        tasca.setFeta(dades.isFeta());
        tasca.setDataLimit(dades.getDataLimit());
        return Optional.of(tasca);
    }

    /** Fals si no existia. */
    public synchronized boolean esborra(int id) {
        return tasques.remove(id) != null;
    }
}

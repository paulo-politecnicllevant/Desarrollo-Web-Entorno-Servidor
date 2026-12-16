package cat.politecnicllevant.biblioteca.model;

import cat.politecnicllevant.biblioteca.dao.LlibreDao;
import cat.politecnicllevant.biblioteca.dao.memory.LlibreDaoMemoryImpl;

import java.util.List;

/**
 * El model: les regles de la biblioteca. És l'única classe que fa servir el DAO: els Servlets no saben
 * si les dades són a la memòria, a MySQL amb JDBC o a MySQL amb JPA.
 */
public final class BibliotecaModel {

    private static final BibliotecaModel INSTANCIA = new BibliotecaModel();

    public static BibliotecaModel instancia() {
        return INSTANCIA;
    }

    // ── L'única línia que canvia ─ al principi, new LlibreDaoMemoryImpl()
    //    Part A: new LlibreDaoJdbcImpl().   Part B: new LlibreDaoJpaImpl().
    private final LlibreDao llibreDao = new LlibreDaoMemoryImpl();

    private BibliotecaModel() {
    }

    /** Tots els llibres, o només els que contenen el text al títol o a l'autor. Ordenats per títol. */
    public List<Llibre> llibres(String text) {
        if (text == null || text.isBlank()) {
            return llibreDao.getAll();
        }
        return llibreDao.cerca(text.strip());
    }

    /** El llibre amb aquest id, o null si no n'hi ha cap. */
    public Llibre llibre(int id) {
        return llibreDao.getById(id);
    }

    /** Guarda un llibre nou si és correcte. Torna la llista d'errors: buida si s'ha guardat. */
    public List<String> afegeix(Llibre llibre) {
        List<String> errors = llibre.valida();
        if (errors.isEmpty()) {
            llibre.setPrestat(false);       // un llibre nou sempre és a la biblioteca
            llibreDao.insert(llibre);
        }
        return errors;
    }

    /** Torna false si no hi havia cap llibre amb aquest id. */
    public boolean esborra(int id) {
        return llibreDao.delete(id);
    }

    /** Si és a la biblioteca, el presta. Si és prestat, el retorna. Torna false si el llibre no existeix. */
    public boolean canviaPrestec(int id) {
        return llibreDao.canviaPrestec(id);
    }

    /** D'on surten les dades: el nom de la classe del DAO. Surt al peu de la llista. */
    public String origen() {
        return llibreDao.getClass().getSimpleName();
    }
}

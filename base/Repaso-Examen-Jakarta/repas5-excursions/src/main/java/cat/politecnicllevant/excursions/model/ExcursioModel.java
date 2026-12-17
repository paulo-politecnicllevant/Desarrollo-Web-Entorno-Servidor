package cat.politecnicllevant.excursions.model;

import cat.politecnicllevant.excursions.dao.ExcursioDao;
import cat.politecnicllevant.excursions.dao.jpa.ExcursioDaoJpaImpl;

import java.util.List;

/**
 * El model: les regles del club. És l'única classe que fa servir el DAO.
 * Un sol objecte per a tota l'aplicació: ExcursioModel.instancia().
 */
public final class ExcursioModel {

    private static final ExcursioModel INSTANCIA = new ExcursioModel();

    public static ExcursioModel instancia() {
        return INSTANCIA;
    }

    // Les dues solucions fan el mateix. Per provar la de JDBC: new ExcursioDaoJdbcImpl()
    private final ExcursioDao excursioDao = new ExcursioDaoJpaImpl();

    private ExcursioModel() {
    }

    /** Totes les excursions, per dia. */
    public List<Excursio> excursions() {
        return excursioDao.getAll();
    }

    /** Guarda una excursió nova si és correcta. Torna la llista d'errors: buida si s'ha guardat. */
    public List<String> afegeix(Excursio excursio) {
        List<String> errors = excursio.valida();
        if (errors.isEmpty()) {
            excursio.setInscrits(0);        // una excursió nova encara no té ningú apuntat
            excursioDao.insert(excursio);
        }
        return errors;
    }

    /** Apunta una persona més. Torna false si l'excursió no existeix o ja és completa. */
    public boolean apunta(int id) {
        return excursioDao.apunta(id);
    }
}

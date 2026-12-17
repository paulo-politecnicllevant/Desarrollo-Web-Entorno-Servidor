package cat.politecnicllevant.excursions.dao.jpa;

import cat.politecnicllevant.excursions.dao.ExcursioDao;
import cat.politecnicllevant.excursions.model.Excursio;

import java.util.List;

/** Les excursions a MySQL, amb JPA. Cap SQL: el genera Hibernate. */
public class ExcursioDaoJpaImpl implements ExcursioDao {

    @Override
    public List<Excursio> getAll() {
        return Persistencia.fabrica().callInTransaction(em ->
                em.createQuery("SELECT e FROM Excursio e ORDER BY e.dia", Excursio.class).getResultList());
    }

    @Override
    public void insert(Excursio excursio) {
        Persistencia.fabrica().runInTransaction(em -> em.persist(excursio));
    }

    @Override
    public boolean apunta(int id) {
        // JPQL també pot fer un UPDATE. La condició hi va dins, com amb JDBC: així dues persones alhora
        // no poden agafar la darrera plaça. Amb find + comprovar + set, les dues podrien veure-la lliure
        return Persistencia.fabrica().callInTransaction(em ->
                em.createQuery("UPDATE Excursio e SET e.inscrits = e.inscrits + 1 WHERE e.id = :id AND e.inscrits < e.places")
                        .setParameter("id", id)
                        .executeUpdate() == 1);
    }
}

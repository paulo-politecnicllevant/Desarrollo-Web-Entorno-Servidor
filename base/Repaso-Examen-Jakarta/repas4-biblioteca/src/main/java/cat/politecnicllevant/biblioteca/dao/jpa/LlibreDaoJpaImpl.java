package cat.politecnicllevant.biblioteca.dao.jpa;

import cat.politecnicllevant.biblioteca.dao.LlibreDao;
import cat.politecnicllevant.biblioteca.model.Llibre;

import java.util.List;

/**
 * PART B. La mateixa interfície que LlibreDaoJdbcImpl, sense cap SQL: el genera Hibernate.
 * Amb docker compose logs -f tomcat veureu cada sentència.
 *
 * callInTransaction obre un EntityManager i una transacció, executa el lambda i ho tanca tot:
 * commit si acaba bé, rollback si llança una excepció.
 */
public class LlibreDaoJpaImpl implements LlibreDao {

    @Override
    public List<Llibre> getAll() {
        // JPQL parla de la classe Llibre i dels seus camps, no de la taula
        return Persistencia.fabrica().callInTransaction(em ->
                em.createQuery("SELECT l FROM Llibre l ORDER BY l.titol", Llibre.class).getResultList());
    }

    @Override
    public Llibre getById(int id) {
        // Per clau primària no cal JPQL. Torna null si no hi és
        return Persistencia.fabrica().callInTransaction(em -> em.find(Llibre.class, id));
    }

    @Override
    public List<Llibre> cerca(String text) {
        // Un paràmetre amb nom (:patro): com el ? de JDBC, el valor mai s'enganxa al text de la consulta
        return Persistencia.fabrica().callInTransaction(em ->
                em.createQuery("SELECT l FROM Llibre l WHERE l.titol LIKE :patro OR l.autor LIKE :patro ORDER BY l.titol",
                                Llibre.class)
                        .setParameter("patro", "%" + text + "%")
                        .getResultList());
    }

    @Override
    public void insert(Llibre llibre) {
        // L'INSERT es fa al commit. En acabar, l'objecte ja du l'id que ha posat MySQL
        Persistencia.fabrica().runInTransaction(em -> em.persist(llibre));
    }

    @Override
    public boolean delete(int id) {
        return Persistencia.fabrica().callInTransaction(em -> {
            Llibre llibre = em.find(Llibre.class, id);
            if (llibre == null) {
                return false;
            }
            em.remove(llibre);      // remove necessita l'objecte gestionat: per això primer el find
            return true;
        });
    }

    @Override
    public boolean canviaPrestec(int id) {
        return Persistencia.fabrica().callInTransaction(em -> {
            Llibre llibre = em.find(Llibre.class, id);
            if (llibre == null) {
                return false;
            }
            // Cap UPDATE: l'objecte està gestionat, i Hibernate en veu el canvi i el guarda al commit
            llibre.setPrestat(!llibre.isPrestat());
            return true;
        });
    }
}

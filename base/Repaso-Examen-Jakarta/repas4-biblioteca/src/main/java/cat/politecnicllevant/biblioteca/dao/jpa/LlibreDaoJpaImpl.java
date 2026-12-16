package cat.politecnicllevant.biblioteca.dao.jpa;

import cat.politecnicllevant.biblioteca.dao.LlibreDao;
import cat.politecnicllevant.biblioteca.model.Llibre;

import java.util.List;

/**
 * PART B. La mateixa interfície que LlibreDaoJdbcImpl, sense cap SQL: el genera Hibernate.
 * Amb docker compose logs -f tomcat veureu cada sentència.
 *
 * Cada mètode fa servir Persistencia.fabrica().callInTransaction(em -> ...) o runInTransaction(em -> ...):
 * obren un EntityManager i una transacció, executen el lambda, i fan el commit (o el rollback si hi ha una excepció).
 * canviaPrestec, sense escriure cap UPDATE.
 */
public class LlibreDaoJpaImpl implements LlibreDao {

    @Override
    public List<Llibre> getAll() {
        throw new UnsupportedOperationException("Falta fer getAll (part B)");
    }

    @Override
    public Llibre getById(int id) {
        throw new UnsupportedOperationException("Falta fer getById (part B)");
    }

    @Override
    public List<Llibre> cerca(String text) {
        throw new UnsupportedOperationException("Falta fer cerca (part B)");
    }

    @Override
    public void insert(Llibre llibre) {
        throw new UnsupportedOperationException("Falta fer insert (part B)");
    }

    @Override
    public boolean delete(int id) {
        throw new UnsupportedOperationException("Falta fer delete (part B)");
    }

    @Override
    public boolean canviaPrestec(int id) {
        throw new UnsupportedOperationException("Falta fer canviaPrestec (part B)");
    }
}

package cat.politecnicllevant.excursions.dao;

import cat.politecnicllevant.excursions.model.Excursio;

import java.util.List;

/** Què es pot fer amb les excursions guardades. Hi ha dues implementacions: JDBC i JPA. */
public interface ExcursioDao {

    /** Totes les excursions, ordenades per dia. */
    List<Excursio> getAll();

    /** Guarda una excursió nova. L'id el posa MySQL. */
    void insert(Excursio excursio);

    /** Si queden places, un inscrit més. Torna false si no existeix o si ja és completa. */
    boolean apunta(int id);
}

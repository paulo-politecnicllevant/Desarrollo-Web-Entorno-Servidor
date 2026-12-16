package cat.politecnicllevant.biblioteca.dao;

import cat.politecnicllevant.biblioteca.model.Llibre;

import java.util.List;

/**
 * Què es pot fer amb els llibres guardats, sense dir on ni com es guarden.
 * N'hi ha tres implementacions: memòria, JDBC i JPA. El model només coneix aquesta interfície.
 */
public interface LlibreDao {

    /** Tots els llibres, ordenats per títol. */
    List<Llibre> getAll();

    /** El llibre amb aquest id, o null si no n'hi ha cap. */
    Llibre getById(int id);

    /** Els llibres que contenen el text al títol o a l'autor, ordenats per títol. */
    List<Llibre> cerca(String text);

    /** Guarda un llibre nou. L'id el posa la base de dades. */
    void insert(Llibre llibre);

    /** Esborra un llibre. Torna false si no n'hi havia cap amb aquest id. */
    boolean delete(int id);

    /** Canvia l'estat del préstec: prestat passa a no prestat, i al revés. Torna false si no hi és. */
    boolean canviaPrestec(int id);
}

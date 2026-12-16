package cat.politecnicllevant.biblioteca.model;


import java.io.Serializable;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

/**
 * Un llibre de la biblioteca. És un JavaBean.
 * PART B: anotau-lo perquè sigui una entitat de JPA. Mirau sql/biblioteca.sql: la taula, l'id i les columnes.
 */
public class Llibre implements Serializable {

    private Integer id;             // Integer: un llibre nou encara no en té (null)
    private String titol;
    private String autor;
    private Integer any;

    private boolean prestat;

    public Llibre() {
    }

    public Llibre(String titol, String autor, Integer any, boolean prestat) {
        this.titol = titol;
        this.autor = autor;
        this.any = any;
        this.prestat = prestat;
    }

    /** Les regles del llibre. Torna la llista d'errors: si és buida, és correcte. */
    public List<String> valida() {
        List<String> errors = new ArrayList<>();
        if (titol == null || titol.isBlank() || titol.length() > 150) {
            errors.add("Falta el títol, o és massa llarg.");
        }
        if (autor == null || autor.isBlank() || autor.length() > 100) {
            errors.add("Falta l'autor, o és massa llarg.");
        }
        if (any == null || any < 1 || any > Year.now().getValue()) {
            errors.add("L'any ha de ser un nombre entre 1 i l'any actual.");
        }
        return errors;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitol() {
        return titol;
    }

    public void setTitol(String titol) {
        this.titol = titol;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getAny() {
        return any;
    }

    public void setAny(Integer any) {
        this.any = any;
    }

    public boolean isPrestat() {
        return prestat;
    }

    public void setPrestat(boolean prestat) {
        this.prestat = prestat;
    }
}

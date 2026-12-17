package cat.politecnicllevant.biblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

/**
 * Un llibre de la biblioteca. És un JavaBean i, amb les anotacions de la part B, també una entitat de JPA.
 * Les anotacions no molesten gens al DAO de memòria ni al de JDBC: només les llegeix JPA.
 */
@Entity                         // aquesta classe correspon a una taula
@Table(name = "llibre")         // quina. Sense això cercaria «Llibre», i a Linux MySQL distingeix les majúscules
public class Llibre implements Serializable {

    @Id                                                     // la clau primària
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // la genera MySQL (AUTO_INCREMENT)
    private Integer id;                                     // Integer: un llibre nou encara no en té (null)

    // titol, autor i prestat es diuen igual que la columna: no cal res
    private String titol;
    private String autor;

    @Column(name = "any_edicio")    // aquest no: el camp és any i la columna, any_edicio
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

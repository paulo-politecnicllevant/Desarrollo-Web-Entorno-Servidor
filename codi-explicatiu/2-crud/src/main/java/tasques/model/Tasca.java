package tasques.model;

import java.time.LocalDate;

/**
 * Ara Jackson també ha de fer el camí contrari: del JSON de la petició a una Tasca.
 * Per això és un JavaBean, com a Jakarta: un constructor buit i un setter per cada propietat.
 * Jackson crea una Tasca buida i crida un setter per cada propietat que du el JSON.
 * La que no hi és, queda com estava: null, o false.
 */
public class Tasca {

    private Integer id;                 // Integer i no int: una tasca nova encara no en té, és null
    private String titol;
    private boolean feta;
    private LocalDate dataLimit;        // Al JSON, "dataLimit": "2027-01-15"

    public Tasca() {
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

    public boolean isFeta() {
        return feta;
    }

    public void setFeta(boolean feta) {
        this.feta = feta;
    }

    public LocalDate getDataLimit() {
        return dataLimit;
    }

    public void setDataLimit(LocalDate dataLimit) {
        this.dataLimit = dataLimit;
    }
}

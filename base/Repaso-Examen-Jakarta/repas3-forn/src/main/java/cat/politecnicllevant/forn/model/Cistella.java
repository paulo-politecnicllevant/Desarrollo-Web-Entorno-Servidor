package cat.politecnicllevant.forn.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * La cistella d'un client: quants n'ha agafat de cada producte.
 * Cada client té la seva, guardada a la SEVA sessió (atribut "cistella"). Per això és Serializable:
 * el que es guarda a la sessió ho ha de ser, perquè Tomcat la pugui guardar en un fitxer.
 *
 * Per a EL: ${cistella.linies}, ${cistella.unitats}, ${cistella.total} i ${cistella.buida}.
 */
public class Cistella implements Serializable {

    private final Map<String, Linia> linies = new LinkedHashMap<>();

    /** Afegeix una unitat del producte. */
    public void afegeix(Producte producte) {
        linies.computeIfAbsent(producte.getId(), id -> new Linia(producte)).suma();
    }

    public List<Linia> getLinies() {
        return new ArrayList<>(linies.values());
    }

    /** Quantes unitats hi ha en total: 2 ensaïmades i 1 robiol són 3. */
    public int getUnitats() {
        int unitats = 0;
        for (Linia linia : linies.values()) {
            unitats += linia.getQuantitat();
        }
        return unitats;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Linia linia : linies.values()) {
            total = total.add(linia.getSubtotal());
        }
        return total;
    }

    public boolean isBuida() {
        return linies.isEmpty();
    }

    /** Una línia de la cistella: un producte i quantes unitats. */
    public static class Linia implements Serializable {

        private final Producte producte;
        private int quantitat;

        Linia(Producte producte) {
            this.producte = producte;
        }

        void suma() {
            quantitat++;
        }

        public Producte getProducte() {
            return producte;
        }

        public int getQuantitat() {
            return quantitat;
        }

        public BigDecimal getSubtotal() {
            return producte.getPreu().multiply(BigDecimal.valueOf(quantitat));
        }
    }
}

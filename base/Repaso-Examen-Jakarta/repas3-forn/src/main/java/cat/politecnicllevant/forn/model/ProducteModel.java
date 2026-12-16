package cat.politecnicllevant.forn.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Els productes del forn. Un sol objecte per a tota l'aplicació: ProducteModel.instancia(). */
public final class ProducteModel {

    private static final ProducteModel INSTANCIA = new ProducteModel();

    public static ProducteModel instancia() {
        return INSTANCIA;
    }

    private final Map<String, Producte> productes = new LinkedHashMap<>();

    private ProducteModel() {
        afegeix(new Producte("ensaimada", "Ensaïmada", new BigDecimal("2.50")));
        afegeix(new Producte("cocarroi", "Cocarroi", new BigDecimal("1.80")));
        afegeix(new Producte("robiol", "Robiol", new BigDecimal("1.20")));
        afegeix(new Producte("panada", "Panada de xot", new BigDecimal("2.20")));
        afegeix(new Producte("coca", "Coca de trempó", new BigDecimal("3.00")));
    }

    private void afegeix(Producte producte) {
        productes.put(producte.getId(), producte);
    }

    public List<Producte> productes() {
        return new ArrayList<>(productes.values());
    }

    /** El producte amb aquest id, o null si no n'hi ha cap (o si l'id és null). */
    public Producte producte(String id) {
        return id == null ? null : productes.get(id);
    }
}

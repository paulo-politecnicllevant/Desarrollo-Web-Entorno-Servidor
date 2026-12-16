package cat.politecnicllevant.biblioteca.dao.memory;

import cat.politecnicllevant.biblioteca.dao.LlibreDao;
import cat.politecnicllevant.biblioteca.model.Llibre;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Els llibres a la memòria: cada vegada que l'aplicació es recarrega, tornen a ser aquests tres.
 * Serveix per començar sense base de dades. synchronized: el mateix objecte atén totes les peticions.
 */
public class LlibreDaoMemoryImpl implements LlibreDao {

    private static final Comparator<Llibre> PER_TITOL = Comparator.comparing(Llibre::getTitol);

    private final Map<Integer, Llibre> llibres = new LinkedHashMap<>();
    private int darrerId = 0;

    public LlibreDaoMemoryImpl() {
        insert(new Llibre("Llibre de les bèsties", "Ramon Llull", 1288, false));
        insert(new Llibre("Bearn o la sala de les nines", "Llorenç Villalonga", 1956, true));
        insert(new Llibre("Mirall trencat", "Mercè Rodoreda", 1974, false));
    }

    @Override
    public synchronized List<Llibre> getAll() {
        List<Llibre> tots = new ArrayList<>(llibres.values());
        tots.sort(PER_TITOL);
        return tots;
    }

    @Override
    public synchronized Llibre getById(int id) {
        return llibres.get(id);
    }

    @Override
    public synchronized List<Llibre> cerca(String text) {
        String minuscules = text.toLowerCase();
        List<Llibre> trobats = new ArrayList<>();
        for (Llibre llibre : llibres.values()) {
            if (llibre.getTitol().toLowerCase().contains(minuscules) || llibre.getAutor().toLowerCase().contains(minuscules)) {
                trobats.add(llibre);
            }
        }
        trobats.sort(PER_TITOL);
        return trobats;
    }

    @Override
    public synchronized void insert(Llibre llibre) {
        darrerId++;
        llibre.setId(darrerId);
        llibres.put(darrerId, llibre);
    }

    @Override
    public synchronized boolean delete(int id) {
        return llibres.remove(id) != null;
    }

    @Override
    public synchronized boolean canviaPrestec(int id) {
        Llibre llibre = llibres.get(id);
        if (llibre == null) {
            return false;
        }
        llibre.setPrestat(!llibre.isPrestat());
        return true;
    }
}

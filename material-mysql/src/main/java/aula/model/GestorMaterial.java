package aula.model;

import aula.repositori.EquipRepositori;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Els equips del departament, encara a memòria, en un Map per codi: si reiniciau l'aplicació, tornen els cinc de l'inici.
 * És la classe que heu de canviar. Al final, en lloc del Map, rebrà un EquipRepository pel constructor,
 * i cada mètode el farà servir. Els mètodes públics no canvien: ni el nom, ni els paràmetres, ni el que tornen.
 * Els cinc equips de l'inici ja són a data.sql.
 */
@Service
public class GestorMaterial {

    private final Map<String, Equip> equips = new LinkedHashMap<>();
    private final EquipRepositori repositori;

    public GestorMaterial(EquipRepositori repositori) {
        this.repositori = repositori;
    }

    /** Els cinc equips de l'inici. */
    private void afegeix(String codi, String tipus, String descripcio, boolean disponible) {
        Equip equip = new Equip();
        equip.setCodi(codi);
        equip.setTipus(tipus);
        equip.setDescripcio(descripcio);
        equip.setDisponible(disponible);
        equips.put(codi, equip);
    }

    /** Tots, o només els d'un tipus si tipus no és null. */
    public List<Equip> llista(String tipus) {
        return tipus == null ? repositori.findAll() : repositori.findByTipus(tipus);
    }

    /** Buit si no n'hi ha cap amb aquest codi. */
    public Optional<Equip> cerca(String codi) {
        return repositori.findByCodi(codi);
    }

    /** Només els que es poden prestar ara. */
    public List<Equip> disponibles() {
        return repositori.findByEsDisponible();
    }

    /** El guarda i el torna. Buit si ja n'hi ha un amb el mateix codi: llavors no guarda res. */
    public Optional<Equip> crea(Equip equip) {
        if (repositori.existsByCodi(equip.getCodi())) {
            return null;
        }
        equip.setId(null);
        return Optional.of(repositori.save(equip));
    }

    /** Buit si no existeix. Canvia tots els camps, menys el codi: el codi és el de la URL. */
    @Transactional //Etiqueta necesaria para poder llegar a la base de datos
    public Optional<Equip> modifica(String codi, Equip dades) {
        Optional<Equip> trobat = repositori.findByCodi(codi);
        trobat.ifPresent(equip -> {
            equip.setTipus(dades.getTipus());
            equip.setDescripcio(dades.getDescripcio());
            equip.setDisponible(dades.isDisponible());
        });
        return trobat;
    }

    /** Fals si no existia. */
    @Transactional
    public boolean esborra(String codi) {
        return repositori.deleteByCodi(codi) > 0;
    }

    /** Si acabau abans. Marca l'equip com a prestat, si estava disponible. */
    @Transactional
    public synchronized ResultatPrestec presta(String codi) {
        return canviaDisponible(codi, false);
    }

    /** Si acabau abans. Marca l'equip com a disponible, si estava prestat. */
    @Transactional
    public synchronized ResultatPrestec torna(String codi) {
        return canviaDisponible(codi, true);
    }

    private ResultatPrestec canviaDisponible(String codi, boolean disponible) {
        Equip equip = equips.get(codi);
        if (equip == null) {
            return ResultatPrestec.NO_EXISTEIX;
        }
        if (equip.isDisponible() == disponible) {
            return ResultatPrestec.JA_ESTAVA;
        }
        equip.setDisponible(disponible);
        return ResultatPrestec.FET;
    }
}

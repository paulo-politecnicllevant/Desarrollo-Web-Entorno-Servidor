package aula.model;

import aula.dto.EquipDto;
import aula.dto.EquipPeticio;
import aula.mapper.EquipMapper;
import aula.repositori.EquipRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * El gestor de material-mysql. Rep i torna entitats, i el controlador les passa tal qual al client.
 * modifica ara també copia el preu i la data d'alta: el PUT canvia tots els camps, menys el codi i l'id.
 */
@Service
public class GestorMaterial {

    private final EquipRepository equips;
    private final EquipMapper equipMapper;

    public GestorMaterial(EquipRepository equips, EquipMapper equipMapper) {
        this.equips = equips;
        this.equipMapper = equipMapper;
    }

    // ── Llegir

    /** Tots, o només els d'un tipus, o els que tenen un text a la descripció. */
    public List<EquipDto> llista(String tipus, String text) {
        List<Equip> resultat;
        List<EquipDto> resultatDto = new ArrayList<>();

        if (text == null && tipus == null) {
            resultat = equips.findAll();

        } else if (text == null) {
            resultat = equips.findByTipus(tipus);

        } else if (tipus == null) {
            resultat = equips.findByDescripcioContainingIgnoreCase(text);

        } else {
            resultat = equips.findByTipusAndDescripcioContainingIgnoreCase(tipus, text);
        }

        for (Equip equip : resultat) {
            resultatDto.add(equipMapper.aDto(equip));
        }
        return resultatDto;
    }

    /** Buit si no n'hi ha cap amb aquest codi. */
    public Optional<EquipDto> cerca(String codi) {
        return equips.findByCodi(codi).map(equipMapper::aDto);
    }

    /** Només els que es poden prestar ara. */
    public List<EquipDto> disponibles() {
        return equips.findByDisponibleTrue().stream().map(equipMapper::aDto).toList();
    }

    // ── Crear, modificar i esborrar

    /** El guarda i el torna, amb l'id que li ha posat MySQL. Buit si ja n'hi ha un amb el mateix codi. */
    @Transactional
    public Optional<EquipDto> crea(EquipPeticio peticio) {
        Equip equip = equipMapper.aEntitat(peticio);
        if (equips.existsByCodi(equip.getCodi())) {
            return Optional.empty();
        }
        equip.setDisponible(true);
        equip.setDataAlta(LocalDate.now());
        //equip.setId(null);              // L'id el posa MySQL. Amb un id, save faria un UPDATE d'un altre equip

        Equip nouEquip = equips.save(equip);
        return Optional.of(equipMapper.aDto(nouEquip));
    }
    
    /** Buit si no existeix. Canvia tots els camps, menys el codi i l'id. */
    @Transactional
    public Optional<Equip> modifica(String codi, Equip dades) {
        Optional<Equip> trobat = equips.findByCodi(codi);
        if (trobat.isEmpty()) {
            return Optional.empty();
        }
        Equip equip = trobat.get();
        equip.setTipus(dades.getTipus());
        equip.setDescripcio(dades.getDescripcio());
        equip.setDisponible(dades.isDisponible());
        equip.setPreu(dades.getPreu());
        equip.setDataAlta(dades.getDataAlta());
        return Optional.of(equip);      // Cap save: en acabar la transacció, Hibernate fa l'UPDATE
    }

    /** Fals si no existia. */
    @Transactional
    public boolean esborra(String codi) {
        return equips.deleteByCodi(codi) > 0;
    }

    // ── Prestar i tornar

    /** Marca l'equip com a prestat, si estava disponible. */
    @Transactional
    public ResultatPrestec presta(String codi) {
        return canviaDisponible(codi, false);
    }

    /** Marca l'equip com a disponible, si estava prestat. */
    @Transactional
    public ResultatPrestec torna(String codi) {
        return canviaDisponible(codi, true);
    }

    private ResultatPrestec canviaDisponible(String codi, boolean disponible) {
        Optional<Equip> trobat = equips.findByCodi(codi);
        if (trobat.isEmpty()) {
            return ResultatPrestec.NO_EXISTEIX;
        }
        Equip equip = trobat.get();
        if (equip.isDisponible() == disponible) {
            return ResultatPrestec.JA_ESTAVA;
        }
        equip.setDisponible(disponible);
        return ResultatPrestec.FET;
    }
}

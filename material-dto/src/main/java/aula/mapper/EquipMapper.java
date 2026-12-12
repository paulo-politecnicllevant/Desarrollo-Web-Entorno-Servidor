package aula.mapper;

import aula.dto.EquipDto;
import aula.dto.EquipPeticio;
import aula.model.Equip;
import org.springframework.stereotype.Component;

@Component
public class EquipMapper {
    public EquipDto aDto(Equip equip){
        return new EquipDto(
                equip.getCodi(),
                equip.getTipus(),
                equip.getDescripcio(),
                equip.isDisponible(),
                equip.getDataAlta()
        );
    }

    public Equip aEntitat(EquipPeticio equipPeticio){
        Equip equip = new Equip();
        equip.setCodi(equipPeticio.codi());
        actualitza(equipPeticio, equip);
        return equip;
    }

    public void actualitza(EquipPeticio peticio, Equip equip) {
        equip.setTipus(peticio.tipus());
        equip.setDescripcio(peticio.descripcio());
        equip.setPreu(peticio.preu());
    }
}

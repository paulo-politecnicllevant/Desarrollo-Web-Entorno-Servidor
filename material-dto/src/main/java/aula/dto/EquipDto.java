package aula.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EquipDto(
        String codi,
        String tipus,
        String descripcio,
        boolean disponible,
        LocalDate dataAlta
    ){
}

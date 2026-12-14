package aula.dto;

import java.math.BigDecimal;

/**
 * El que pot enviar el client, a POST i a PUT. Ara n'accepta qualsevol valor: un codi en minúscules,
 * un tipus que no existeix, un preu negatiu. Si en falta un d'obligatori, MySQL respon amb un 500.
 * Part 1: les anotacions, aquí.
 */
public record EquipPeticio(
        String codi,
        String tipus,
        String descripcio,
        BigDecimal preu) {
}

package aula.repositori;

import aula.model.Equip;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EquipRepositori extends JpaRepository<Equip, Integer> {
    //Métodos iniciales
    Optional<Equip> findByCodi(String codi);

    List<Equip> findByTipus(String tipus);

    List<Equip> findByEsDisponible();

    //Métodos de la parte 3
    boolean existsByCodi(String codi);

    long deleteByCodi(String codi);
}
 
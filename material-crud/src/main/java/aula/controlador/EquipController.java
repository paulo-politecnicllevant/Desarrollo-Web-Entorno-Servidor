package aula.controlador;

import aula.model.Equip;
import aula.model.GestorMaterial;
import aula.model.ResultatPrestec;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

/**
 * La solució de la passa 1. Vosaltres hi afegiu POST, PUT i DELETE: vegeu l'enunciat.
 * El gestor ja té crea, modifica i esborra.
 */
@RestController
@RequestMapping("/api/equips")
public class EquipController {

    private final GestorMaterial gestor;

    public EquipController(GestorMaterial gestor) {
        this.gestor = gestor;
    }

    // ── De la passa 1 ──

    @GetMapping
    public List<Equip> llista(@RequestParam(required = false) String tipus) {
        return gestor.llista(tipus);
    }

    @GetMapping("/{codi}")
    public ResponseEntity<Equip> un(@PathVariable String codi) {
        return ResponseEntity.of(gestor.cerca(codi));
    }

    @GetMapping("/disponibles")
    public List<Equip> disponibles() {
        return gestor.disponibles();
    }

    // ── Part 1: crear ──
    // POST /api/equips: 201 amb l'equip i la capçalera Location, o 409 si el codi ja hi és
    @PostMapping()
    public ResponseEntity<Equip> crearEquip(@RequestBody Equip equip){
        Optional<Object> nouEquip = gestor.crea(equip);

        if(nouEquip.isEmpty()){
            return ResponseEntity.status(409).build();
        }

        URI on = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(equip.getCodi()).toUri();

        return ResponseEntity.created(on).body((Equip) nouEquip.get());
    }

    // ── Part 2: modificar ──
    // PUT /api/equips/{codi}: 200 amb l'equip modificat, o 404
    @PutMapping("/{codi}")
    public ResponseEntity<Equip> modificaEquip(@PathVariable String codi, @RequestBody Equip equip){
        return ResponseEntity.of(gestor.modifica(codi, equip));
    }

    // ── Part 3: esborrar ──
    // DELETE /api/equips/{codi}: 204 sense cos, o 404
    @DeleteMapping("/{codi}")
    public ResponseEntity<Equip> borrarEquip(@PathVariable String codi){
        if(gestor.esborra(codi)){
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(404).build();
    }

    // ── Si acabau abans: POST i DELETE /api/equips/{codi}/prestec ──
    @PostMapping("/{codi}/prestec")
    public ResponseEntity<Void> crearPrestec(@PathVariable String codi) {
        ResultatPrestec prestec = gestor.presta(codi);

        if (prestec == ResultatPrestec.NO_EXISTEIX) {
            return ResponseEntity.status(404).build();
        }else if (prestec == ResultatPrestec.JA_ESTAVA) {
            return ResponseEntity.status(409).build();
        }
        return ResponseEntity.status(204).build();
    }

    @DeleteMapping("/{codi}/prestec")
    public ResponseEntity<Void> tornaPrestec(@PathVariable String codi) {
        ResultatPrestec prestec = gestor.torna(codi);

        if (prestec == ResultatPrestec.NO_EXISTEIX) {
            return ResponseEntity.status(404).build();
        }else if (prestec == ResultatPrestec.JA_ESTAVA) {
            return ResponseEntity.status(409).build();
        }
        return ResponseEntity.status(204).build();
    }
}

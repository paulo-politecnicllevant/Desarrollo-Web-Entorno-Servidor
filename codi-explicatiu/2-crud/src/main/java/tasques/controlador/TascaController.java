package tasques.controlador;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tasques.model.GestorTasques;
import tasques.model.Tasca;

import java.net.URI;
import java.util.List;

/** Les cinc operacions. Cada mètode crida el gestor, i tradueix el que li diu a un codi d'estat. */
@RestController
@RequestMapping("/api/tasques")
public class TascaController {

    private final GestorTasques gestor;

    public TascaController(GestorTasques gestor) {
        this.gestor = gestor;
    }

    // GET /api/tasques i GET /api/tasques?feta=false: 200, i un array
    @GetMapping
    public List<Tasca> llista(@RequestParam(required = false) Boolean feta) {
        return gestor.llista(feta);
    }

    // GET /api/tasques/2: 200 amb la tasca, o 404 sense cos
    @GetMapping("/{id}")
    public ResponseEntity<Tasca> una(@PathVariable int id) {
        return ResponseEntity.of(gestor.cerca(id));
    }

    // POST /api/tasques, amb la tasca en JSON al cos de la petició: 201, i la capçalera Location
    @PostMapping
    public ResponseEntity<Tasca> crea(@RequestBody Tasca tasca) {    // PROVA 1: sense @RequestBody
        Tasca nova = gestor.crea(tasca);
        URI on = ServletUriComponentsBuilder.fromCurrentRequest()     // http://localhost:8080/api/tasques
                .path("/{id}").buildAndExpand(nova.getId()).toUri();  // ... + /4
        return ResponseEntity.created(on).body(nova);
        // PROVA 2: return ResponseEntity.ok(nova);   Funciona igual, però què diu ara la resposta?
    }

    // PUT /api/tasques/1: la tasca sencera, que substitueix la que hi havia. 200, o 404
    @PutMapping("/{id}")
    public ResponseEntity<Tasca> modifica(@PathVariable int id, @RequestBody Tasca tasca) {
        return ResponseEntity.of(gestor.modifica(id, tasca));
    }

    // DELETE /api/tasques/1: 204 sense cos, o 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> esborra(@PathVariable int id) {
        if (gestor.esborra(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

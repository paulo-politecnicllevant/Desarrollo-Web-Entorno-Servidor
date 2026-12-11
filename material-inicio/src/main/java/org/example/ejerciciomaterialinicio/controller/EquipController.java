package org.example.ejerciciomaterialinicio.controller;

import org.example.ejerciciomaterialinicio.model.Equip;
import org.example.ejerciciomaterialinicio.model.GestorMaterial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equips")
public class EquipController {

    @Autowired
    GestorMaterial gestorMaterial;

    @GetMapping
    public List<Equip> a(@RequestParam(required = false) String tipus){
        return gestorMaterial.llista(tipus);
    }

    @GetMapping("/{codi}")
    public ResponseEntity<Equip> responseEntity(@PathVariable String codi) {
        return gestorMaterial.cerca(codi)
                .map(e -> ResponseEntity.status(200).body(e)) //Puedo poner ok() en vez de status()
                .orElseGet(() -> ResponseEntity.status(404).build()); //Puedo poner notFound() en vez de status(404)
    }
}
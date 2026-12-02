package com.example.hola_spring.controller;

import com.example.hola_spring.model.Car;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
@RequestMapping("/api/car")
public class CarController {

    @GetMapping()
    public Car cotxo(){
        Car uniqueCar = new Car(4, "Toyota yaris");
        return uniqueCar;
    }

    @DeleteMapping("/{id}/{nom}")
    public void deleteById(@PathVariable int id, @PathVariable(name = "nom") String student){ //Si no se llama igual el atributo del PathVariable y el del DeleteMapping, nom!=student, se ha de especificar en el PathVariable(name="nom")
        System.out.println(id);
        System.out.println(student);
    }

    @GetMapping("/dues/{llinatge}")
    public void dues(@PathVariable String llinatge, @RequestParam(required = false) Integer edad){
        System.out.println(llinatge);
        System.out.println(edad);
    }

    @GetMapping("/saluda")
    public ResponseEntity<String> saluda() throws URISyntaxException {
        //return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recurso no encontrado");
        //return ResponseEntity.status(HttpStatus.CREATED).body("Nuevo alumno creaod correctamente");
        return ResponseEntity.created(new URI("/wfwfwef")).build();
    }
}

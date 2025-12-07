package com.mx.ApiRestComedor.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.model.Meseros;
import com.mx.ApiRestComedor.service.MeseroServImp;


@RestController
@RequestMapping("/MeserosWebService")
@CrossOrigin
public class MeserosWebService {
	
	@Autowired
    private MeseroServImp meseroServImp;

    // url: http://localhost:9000/MeserosWebService/mostrarDatos
    @GetMapping("/mostrarDatos")
    public ResponseEntity<List<Meseros>> mostrar() {
        return ResponseEntity.ok(meseroServImp.mostrar());
    }

    // url: http://localhost:9000/MeserosWebService/guardar
    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Meseros mesero) {
        Meseros nuevo = meseroServImp.guardar(mesero);
        if (nuevo == null) {
            return ResponseEntity.badRequest().body("Error al guardar el mesero");
        }
        return ResponseEntity.ok(nuevo);
    }

    // url: http://localhost:9000/MeserosWebService/buscar/5
    @GetMapping("/buscar/{id}")
    public ResponseEntity<?> buscarXid(@PathVariable("id") Integer id) {
        Meseros mesero = meseroServImp.buscarXid(id);
        if (mesero == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe el mesero con id: " + id);
        }
        return ResponseEntity.ok(mesero);
    }

    // url: http://localhost:9000/MeserosWebService/editar
    @PutMapping("/editar")
    public ResponseEntity<?> editar(@RequestBody Meseros mesero) {
        boolean response = meseroServImp.editar(mesero);
        if (!response) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese registro para editar");
        }
        return ResponseEntity.ok(mesero);
    }

    // url: http://localhost:9000/MeserosWebServics/eliminar/5
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable("id") Integer id) {
        boolean response = meseroServImp.eliminar(id);
        if (!response) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe ese registro para eliminar");
        }
        return ResponseEntity.ok("Eliminado correctamente");
    }
	

}

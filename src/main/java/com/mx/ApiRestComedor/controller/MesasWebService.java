package com.mx.ApiRestComedor.controller;

import java.util.List;

import com.mx.ApiRestComedor.model.Mesas;
import com.mx.ApiRestComedor.service.MesasServImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping(path = "MesasWebService")
@CrossOrigin
public class MesasWebService {

	
	@Autowired
    private MesasServImp mesasService;

    // Mostrar todas las mesas
	//http://localhost:9000/MesasWebService/mostrar
    @GetMapping("/mostrar")
    public ResponseEntity<List<Mesas>> mostrar() {
        return ResponseEntity.ok(mesasService.mostrar());
    }

    // Buscar por id
  //http://localhost:9000/MesasWebService/bucar
    @GetMapping("/buscar/{id}")
    public ResponseEntity<?> buscarXid(@PathVariable("id") Integer id) {
        Mesas mesa = mesasService.buscarXid(id);
        if (mesa == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe la mesa con id: " + id);
        }
        return ResponseEntity.ok(mesa);
    }

    // Guardar nueva mesa
  //http://localhost:9000/MesasWebService/guardar
    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@RequestBody Mesas mesa) {
        String resultado = mesasService.guardar(mesa);

        if ("OK".equals(resultado)) {
            return ResponseEntity.status(HttpStatus.CREATED).body(mesa);
        } else {
            return ResponseEntity.badRequest().body(resultado);
        }
    }

    // Editar mesa existente
    //http://localhost:9000/MesasWebService/editar
    @PutMapping("/editar")
    public ResponseEntity<?> editar(@RequestBody Mesas mesa) {
        String resultado = mesasService.editar(mesa);

        if ("OK".equals(resultado)) {
            return ResponseEntity.ok(mesa);
        } else if (resultado.startsWith("No existe")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resultado);
        } else {
            return ResponseEntity.badRequest().body(resultado);
        }
    }

    // Actualizar mesa
  //http://localhost:9000/MesasWebService/actualizar
    @PutMapping("/actualizar")
    public ResponseEntity<?> actualizar(@RequestBody Mesas mesa) {
        String resultado = mesasService.actualizar(mesa);

        if ("OK".equals(resultado)) {
            return ResponseEntity.ok(mesa);
        } else if (resultado.startsWith("No existe")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resultado);
        } else {
            return ResponseEntity.badRequest().body(resultado);
        }
    }

    // Eliminar mesa
  //http://localhost:9000/MesasWebService/eliminar/5
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Integer id) {
        String resultado = mesasService.eliminar(id);

        if ("OK".equals(resultado)) {
            return ResponseEntity.ok("Mesa eliminada correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resultado);
        }
    }
	
}

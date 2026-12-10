package com.sas.diraya.citas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sas.diraya.citas.model.Cita;
import com.sas.diraya.citas.model.CitaService;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    // Consulta todas las citas.
    @GetMapping
    public List<Cita> getCitas() {
        return citaService.getAllCitas();
    }

    // Consulta una cita por ID.
    @GetMapping("/{id}")
    public ResponseEntity<Cita> getCita(@PathVariable("id") Long id) {
        return citaService.getCita(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Registra una cita nueva.
    @PostMapping
    public ResponseEntity<Cita> saveCita(@RequestBody Cita cita) {
        Cita nuevaCita = citaService.addCita(cita);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCita);
    }

    // Modifica una cita existente.
    @PutMapping("/{id}")
    public ResponseEntity<Cita> updateCita(@PathVariable("id") Long id, @RequestBody Cita cita) {
        return citaService.updateCita(id, cita)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Elimina una cita por ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCita(@PathVariable("id") Long id) {
        if (!citaService.removeCitaID(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}

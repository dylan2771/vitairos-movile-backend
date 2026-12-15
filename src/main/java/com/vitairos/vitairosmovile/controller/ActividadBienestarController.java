package com.vitairos.vitairosmovile.controller;

import com.vitairos.vitairosmovile.model.ActividadBienestar;
import com.vitairos.vitairosmovile.repository.ActividadBienestarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/actividades")
@CrossOrigin(origins = "*")
public class ActividadBienestarController {

    @Autowired
    private ActividadBienestarRepository repository;

    @GetMapping
    public List<ActividadBienestar> listar(@RequestParam(required = false) Long registroId) {
        if (registroId != null) {
            return repository.findByRegistroId(registroId);
        }
        return repository.findAll();
    }

    @PostMapping
    public ActividadBienestar guardar(@RequestBody ActividadBienestar actividad) {
        return repository.save(actividad);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ActividadBienestar> actualizar(@PathVariable Long id, @RequestBody ActividadBienestar datos) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setRegistroId(datos.getRegistroId());
                    existente.setTitulo(datos.getTitulo());
                    existente.setDuracionMin(datos.getDuracionMin());
                    existente.setCompletada(datos.getCompletada());
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
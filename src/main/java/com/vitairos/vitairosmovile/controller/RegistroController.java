package com.vitairos.vitairosmovile.controller;

import com.vitairos.vitairosmovile.model.RegistroEmocional;
import com.vitairos.vitairosmovile.repository.RegistroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registros")
@CrossOrigin(origins = "*")
public class RegistroController {

    @Autowired
    private RegistroRepository repository;

    @GetMapping
    public List<RegistroEmocional> listar() {
        return repository.findAll();
    }

    @PostMapping
    public RegistroEmocional guardar(@RequestBody RegistroEmocional registro) {
        return repository.save(registro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegistroEmocional> actualizar(@PathVariable Long id, @RequestBody RegistroEmocional datos) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setEmoji(datos.getEmoji());
                    existente.setEmocion(datos.getEmocion());
                    existente.setNivelAnimo(datos.getNivelAnimo());
                    existente.setNota(datos.getNota());
                    existente.setConsejo(datos.getConsejo());
                    existente.setFecha(datos.getFecha());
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
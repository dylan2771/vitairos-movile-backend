package com.vitairos.vitairosmovile.controller;

import com.vitairos.vitairosmovile.model.CategoriaEmocion;
import com.vitairos.vitairosmovile.repository.CategoriaEmocionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categorias")
@CrossOrigin(origins = "*")
public class CategoriaEmocionController {

    @Autowired
    private CategoriaEmocionRepository repository;

    @GetMapping
    public List<CategoriaEmocion> listar() {
        return repository.findAll();
    }

    @PostMapping
    public CategoriaEmocion guardar(@RequestBody CategoriaEmocion categoria) {
        return repository.save(categoria);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaEmocion> actualizar(@PathVariable Long id, @RequestBody CategoriaEmocion datos) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNombre(datos.getNombre());
                    existente.setDescripcion(datos.getDescripcion());
                    existente.setActiva(datos.getActiva());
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
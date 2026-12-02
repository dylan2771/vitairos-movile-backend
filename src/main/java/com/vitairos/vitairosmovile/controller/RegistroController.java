package com.vitairos.vitairosmovile.controller;

import com.vitairos.vitairosmovile.model.RegistroEmocional;
import com.vitairos.vitairosmovile.repository.RegistroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/registros")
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
}
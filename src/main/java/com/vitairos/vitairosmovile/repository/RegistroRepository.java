package com.vitairos.vitairosmovile.repository;

import com.vitairos.vitairosmovile.model.RegistroEmocional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistroRepository extends JpaRepository<RegistroEmocional, Long> {
}
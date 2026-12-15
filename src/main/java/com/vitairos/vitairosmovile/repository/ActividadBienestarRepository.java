package com.vitairos.vitairosmovile.repository;

import com.vitairos.vitairosmovile.model.ActividadBienestar;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActividadBienestarRepository extends JpaRepository<ActividadBienestar, Long> {
    List<ActividadBienestar> findByRegistroId(Long registroId);
}
package com.vitairos.vitairosmovile.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ACTIVIDADES_BIENESTAR")
public class ActividadBienestar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "REGISTRO_ID")
    private Long registroId;

    @Column(name = "TITULO", nullable = false)
    private String titulo;

    @Column(name = "DURACION_MIN")
    private Integer duracionMin;

    @Column(name = "COMPLETADA")
    private Boolean completada = false;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getRegistroId() { return registroId; }
    public void setRegistroId(Long registroId) { this.registroId = registroId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getDuracionMin() { return duracionMin; }
    public void setDuracionMin(Integer duracionMin) { this.duracionMin = duracionMin; }

    public Boolean getCompletada() { return completada; }
    public void setCompletada(Boolean completada) { this.completada = completada; }
}
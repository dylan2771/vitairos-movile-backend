package com.vitairos.vitairosmovile.model;

import jakarta.persistence.*;

@Entity
@Table(name = "REGISTROS")
public class RegistroEmocional {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "EMOCION")
    private String emocion;

    @Column(name = "NOTA")
    private String nota;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmocion() { return emocion; }
    public void setEmocion(String emocion) { this.emocion = emocion; }
    public String getNota() { return nota; }
    public void setNota(String nota) { this.nota = nota; }
}
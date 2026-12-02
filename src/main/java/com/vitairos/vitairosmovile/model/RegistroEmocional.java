package com.vitairos.vitairosmovile.model;

import jakarta.persistence.*;

@Entity
@Table(name = "REGISTROS")
public class RegistroEmocional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "EMOJI")
    private String emoji;

    @Column(name = "EMOCION")
    private String emocion;

    @Column(name = "NIVEL_ANIMO")
    private Integer nivelAnimo;

    @Column(name = "NOTA", length = 1000)
    private String nota;

    @Column(name = "CONSEJO", length = 1000)
    private String consejo;

    @Column(name = "FECHA")
    private String fecha;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }

    public String getEmocion() { return emocion; }
    public void setEmocion(String emocion) { this.emocion = emocion; }

    public Integer getNivelAnimo() { return nivelAnimo; }
    public void setNivelAnimo(Integer nivelAnimo) { this.nivelAnimo = nivelAnimo; }

    public String getNota() { return nota; }
    public void setNota(String nota) { this.nota = nota; }

    public String getConsejo() { return consejo; }
    public void setConsejo(String consejo) { this.consejo = consejo; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
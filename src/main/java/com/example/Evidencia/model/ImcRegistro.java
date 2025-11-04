package com.example.Evidencia.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "imc_registros")
public class ImcRegistro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String usuario;         // nombre de usuario en sesión
    private double peso;
    private double estatura;
    private double imc;
    private String categoria;
    private LocalDateTime fechaHora;

    public ImcRegistro() {}

    public ImcRegistro(String usuario, double peso, double estatura, double imc, String categoria, LocalDateTime fechaHora) {
        this.usuario = usuario;
        this.peso = peso;
        this.estatura = estatura;
        this.imc = imc;
        this.categoria = categoria;
        this.fechaHora = fechaHora;
    }

    // Getters y setters (sin Lombok)
    public Long getId() { return id; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }
    public double getImc() { return imc; }
    public void setImc(double imc) { this.imc = imc; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
}

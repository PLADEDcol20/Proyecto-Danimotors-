package com.danimotors.model;

import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * Entidad que representa una moto en el sistema Danimotors.
 * Mapea la tabla 'motos' en la base de datos.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Entity
@Table(name = "motos")
public class Moto {

    /**
     * Identificador único de la moto (clave primaria)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Marca de la moto (ej: Yamaha, Honda, etc.)
     * No puede ser nulo o vacío
     */
    @NotBlank(message = "La marca es obligatoria")
    @Column(nullable = false)
    private String marca;

    /**
     * Modelo específico de la moto
     * No puede ser nulo o vacío
     */
    @NotBlank(message = "El modelo es obligatorio")
    @Column(nullable = false)
    private String modelo;

    /**
     * Precio de la moto en pesos colombianos
     * Debe ser un valor positivo
     */
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    @Column(nullable = false)
    private Double precio;

    /**
     * Cilindraje de la moto en centímetros cúbicos (cc)
     * Debe ser un valor positivo
     */
    @NotNull(message = "El cilindraje es obligatorio")
    @Positive(message = "El cilindraje debe ser mayor a 0")
    @Column(nullable = false)
    private Integer cilindraje;

    // =============================================
    // CONSTRUCTORES
    // =============================================

    /**
     * Constructor por defecto requerido por JPA
     */
    public Moto() {
        // Constructor vacío requerido por JPA
    }

    /**
     * Constructor con parámetros para crear instancias de Moto
     * 
     * @param marca Marca de la moto
     * @param modelo Modelo de la moto
     * @param precio Precio de la moto
     * @param cilindraje Cilindraje en cc
     */
    public Moto(String marca, String modelo, Double precio, Integer cilindraje) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.cilindraje = cilindraje;
    }

    // =============================================
    // GETTERS Y SETTERS
    // =============================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(Integer cilindraje) {
        this.cilindraje = cilindraje;
    }

    // =============================================
    // MÉTODOS SOBREESCRITOS
    // =============================================

    /**
     * Representación en String del objeto Moto
     * 
     * @return String con los datos de la moto
     */
    @Override
    public String toString() {
        return "Moto{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio=" + precio +
                ", cilindraje=" + cilindraje +
                '}';
    }
}
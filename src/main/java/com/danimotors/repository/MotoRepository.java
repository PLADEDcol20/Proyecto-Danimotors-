package com.danimotors.repository;

import com.danimotors.model.Moto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para gestionar operaciones de base de datos para la entidad Moto.
 * Extiende JpaRepository que proporciona operaciones CRUD automáticamente.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@Repository
public interface MotoRepository extends JpaRepository<Moto, Long> {

    /**
     * Encuentra motos por marca (búsqueda case-insensitive)
     * 
     * @param marca Marca de la moto a buscar
     * @return Lista de motos de la marca especificada
     */
    List<Moto> findByMarcaContainingIgnoreCase(String marca);

    /**
     * Encuentra motos por modelo (búsqueda case-insensitive)
     * 
     * @param modelo Modelo de la moto a buscar
     * @return Lista de motos del modelo especificado
     */
    List<Moto> findByModeloContainingIgnoreCase(String modelo);

    /**
     * Encuentra motos por rango de precio
     * 
     * @param precioMin Precio mínimo
     * @param precioMax Precio máximo
     * @return Lista de motos dentro del rango de precios
     */
    List<Moto> findByPrecioBetween(Double precioMin, Double precioMax);

    /**
     * Encuentra motos por cilindraje mayor o igual al especificado
     * 
     * @param cilindraje Cilindraje mínimo
     * @return Lista de motos con cilindraje mayor o igual
     */
    List<Moto> findByCilindrajeGreaterThanEqual(Integer cilindraje);
}
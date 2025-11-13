package com.danimotors.controller;

import com.danimotors.model.Moto;
import com.danimotors.repository.MotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para gestionar operaciones CRUD de motos.
 * Expone endpoints API para el frontend o clientes externos.
 * 
 * @author Tu Nombre
 * @version 1.0
 */
@RestController
@RequestMapping("/api/motos")
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen
public class MotoController {

    /**
     * Inyección del repositorio de motos
     */
    @Autowired
    private MotoRepository motoRepository;

    // =============================================
    // ENDPOINTS CRUD
    // =============================================

    /**
     * Obtiene todas las motos del sistema
     * 
     * @return Lista de todas las motos con código 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Moto>> getAllMotos() {
        try {
            List<Moto> motos = motoRepository.findAll();
            return ResponseEntity.ok(motos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Obtiene una moto específica por su ID
     * 
     * @param id ID de la moto a buscar
     * @return Moto encontrada o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Moto> getMotoById(@PathVariable Long id) {
        try {
            Optional<Moto> moto = motoRepository.findById(id);
            return moto.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Crea una nueva moto en el sistema
     * 
     * @param moto Datos de la moto a crear (validados)
     * @return Moto creada con código 201 CREATED
     */
    @PostMapping
    public ResponseEntity<Moto> createMoto(@Valid @RequestBody Moto moto) {
        try {
            Moto nuevaMoto = motoRepository.save(moto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaMoto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Actualiza una moto existente
     * 
     * @param id ID de la moto a actualizar
     * @param motoDetails Nuevos datos de la moto (validados)
     * @return Moto actualizada o 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<Moto> updateMoto(@PathVariable Long id, 
                                          @Valid @RequestBody Moto motoDetails) {
        try {
            Optional<Moto> motoOptional = motoRepository.findById(id);
            
            if (motoOptional.isPresent()) {
                Moto moto = motoOptional.get();
                moto.setMarca(motoDetails.getMarca());
                moto.setModelo(motoDetails.getModelo());
                moto.setPrecio(motoDetails.getPrecio());
                moto.setCilindraje(motoDetails.getCilindraje());
                
                Moto motoActualizada = motoRepository.save(moto);
                return ResponseEntity.ok(motoActualizada);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Elimina una moto del sistema
     * 
     * @param id ID de la moto a eliminar
     * @return Código 204 NO CONTENT si se elimina, o 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMoto(@PathVariable Long id) {
        try {
            if (motoRepository.existsById(id)) {
                motoRepository.deleteById(id);
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // =============================================
    // ENDPOINTS DE BÚSQUEDA
    // =============================================

    /**
     * Busca motos por marca
     * 
     * @param marca Marca a buscar
     * @return Lista de motos de la marca especificada
     */
    @GetMapping("/buscar/marca")
    public ResponseEntity<List<Moto>> getMotosByMarca(@RequestParam String marca) {
        try {
            List<Moto> motos = motoRepository.findByMarcaContainingIgnoreCase(marca);
            return ResponseEntity.ok(motos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Busca motos por rango de precio
     * 
     * @param min Precio mínimo
     * @param max Precio máximo
     * @return Lista de motos en el rango de precios
     */
    @GetMapping("/buscar/precio")
    public ResponseEntity<List<Moto>> getMotosByPrecioRange(
            @RequestParam Double min, 
            @RequestParam Double max) {
        try {
            List<Moto> motos = motoRepository.findByPrecioBetween(min, max);
            return ResponseEntity.ok(motos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
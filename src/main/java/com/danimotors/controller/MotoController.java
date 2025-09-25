package com.danimotors.controller;

import com.danimotors.model.Moto;
import com.danimotors.repository.MotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/motos")
public class MotoController {
    
    @Autowired
    private MotoRepository motoRepository;
    
    @GetMapping
    public List<Moto> getAllMotos() {
        return motoRepository.findAll();
    }
    
    @PostMapping
    public Moto createMoto(@RequestBody Moto moto) {
        return motoRepository.save(moto);
    }
    
    @GetMapping("/buscar")
    public List<Moto> getByMarca(@RequestParam String marca) {
        return motoRepository.findByMarca(marca);
    }
}
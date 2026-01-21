package com.pruebatecnica.service;

import com.pruebatecnica.model.Categoria;
import com.pruebatecnica.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public ResponseEntity<?> saveCategoriaService(Categoria categoria) {
        try {
            Categoria savedCategoria = categoriaRepository.save(categoria);
            return ResponseEntity.ok(savedCategoria);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error guardando categoria: " + e.getMessage());
        }
    }

    public ResponseEntity<?> getAllCategoriasService() {
        try {
            return ResponseEntity.ok(categoriaRepository.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error recuperando categorias: " + e.getMessage());
        }
    }

    public ResponseEntity<?> getCategoriaByIdService(Long id) {
        try {
            return ResponseEntity.ok(categoriaRepository.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error recuperando categoria: " + e.getMessage());
        }
    }
}

package com.pruebatecnica.controller;

import com.pruebatecnica.model.Categoria;
import com.pruebatecnica.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/secure/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping("/save")
    public ResponseEntity<?> saveCategoria(@RequestBody Categoria categoria) {
        return categoriaService.saveCategoriaService(categoria);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllCategorias() {
        return categoriaService.getAllCategoriasService();
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> getCategoriaById(@PathVariable Long id) {
        return categoriaService.getCategoriaByIdService(id);
    }
}

package com.pruebatecnica.service;

import com.pruebatecnica.model.Empresa;
import com.pruebatecnica.model.Producto;
import com.pruebatecnica.repository.EmpresaRepository;
import com.pruebatecnica.repository.ProductoRepository;
import com.pruebatecnica.util.PDFGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Optional;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public ResponseEntity<?> saveEmpresaService(Empresa empresa) {
        try {
            Empresa savedEmpresa = empresaRepository.save(empresa);
            return ResponseEntity.ok(savedEmpresa);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error guardando empresa: " + e.getMessage());
        }
    }

    public ResponseEntity<?> getAllEmpresasService() {
        try {
            return ResponseEntity.ok(empresaRepository.findAll());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error recuperando empresas: " + e.getMessage());
        }
    }

    public ResponseEntity<?> getEmpresaByIdService(String id) {
        try {
            return ResponseEntity.ok(empresaRepository.findById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error recuperando empresa: " + e.getMessage());
        }
    }

    public ResponseEntity<?> downloadPDF(String id) {
        Optional<Empresa> empresa = empresaRepository.findById(id);
        if (empresa.isEmpty()) {
            return ResponseEntity.badRequest().body("Empresa no encontrada");
        }
        Producto[] products = productoRepository.findByEmpresaNit(empresa.get());
        String filePath = "products.pdf";
        try {
            PDFGenerator.generatePDF(products, filePath);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.badRequest().body("Error al generar el PDF");
        }
        File file = new File(filePath);
        Resource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

    public ResponseEntity<?> deleteEmpresaByIdService(String id) {
        try {
            empresaRepository.deleteById(id);
            return ResponseEntity.ok("Empresa eliminada correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error recuperando empresa: " + e.getMessage());
        }
    }

}

package com.pruebatecnica.repository;

import com.pruebatecnica.model.Empresa;
import com.pruebatecnica.model.InventarioItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InventarioRepository extends JpaRepository<InventarioItem, Long> {

    List<InventarioItem> findByEmpresa(Empresa empresa);

    Optional<InventarioItem> findByEmpresaNitAndProductoCodigo(String nit, String codigo);
}

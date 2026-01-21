package com.pruebatecnica.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name="inventario_item",
        uniqueConstraints = @UniqueConstraint(columnNames = {"empresa_nit", "producto_codigo"})
)
public class InventarioItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="empresa_nit", nullable=false)
    private Empresa empresa;

    @ManyToOne(optional=false)
    @JoinColumn(name="producto_codigo", nullable=false)
    private Producto producto;

    @Column(nullable=false)
    private Integer cantidad = 0;
}

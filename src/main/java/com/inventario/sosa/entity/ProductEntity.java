package com.inventario.sosa.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "product_entity")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nombre_producto")
    private String nombreProducto;

    @CreationTimestamp
    @JsonFormat(pattern = "dd-MMMM-yyyy")
    @Column(name = "fecha_ingreso_producto")
    private Instant fechaIngresoProducto;

    @Column(name = "tipo_producto")
    private String tipoProducto;
}

package com.inventario.sosa.specification;


import com.inventario.sosa.entity.ProductEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.Instant;

public class ProductSearcherSpecification {

    public static Specification<ProductEntity> searchDate(String fechaIngresoProducto){
        Instant fecha = Instant.parse(fechaIngresoProducto);
        return (root, cq, cb) -> cb.equal(root.get("fechaIngresoProducto"), fecha);
    }

    public static Specification<ProductEntity> likeNombreProducto(String nombreProducto){
        return (root, cq, cb) -> cb.like(cb.lower(root.get("nombreProducto")), "%" + nombreProducto.toLowerCase() + "%");
    }

    public static Specification<ProductEntity> equalsTipoProducto(String tipoProducto){
            return (root, cq, cb) -> cb.equal(cb.lower(root.get("tipoProducto")), tipoProducto.toLowerCase());
    }


}

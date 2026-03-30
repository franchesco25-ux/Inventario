package com.inventario.sosa.map;

import com.inventario.sosa.dto.ProductDTO;
import com.inventario.sosa.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductMapper mapper = Mappers.getMapper(ProductMapper.class);

    @Mapping(target = "fechaIngresoProducto", source = "fechaIngresoProducto", dateFormat = "dd-MMMM-yyyy")
    ProductDTO toProductDTO(ProductEntity productEntity);
}

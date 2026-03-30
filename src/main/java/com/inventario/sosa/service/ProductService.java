package com.inventario.sosa.service;

import com.inventario.sosa.dto.ProductDTO;
import com.inventario.sosa.entity.ProductEntity;
import com.inventario.sosa.map.ProductMapper;
import com.inventario.sosa.persistence.ProductRepository;
import com.inventario.sosa.specification.ProductSearcherSpecification;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;

    public List<ProductDTO> findAll(Map<String, String> searchCriteria, Pageable pageable){

        Specification<ProductEntity> spec = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();;


        if(StringUtils.hasText(searchCriteria.get("fechaIngresoProducto"))){
            spec = spec.and(ProductSearcherSpecification.searchDate(searchCriteria.get("fechaIngresoProducto")));
        }

        if(StringUtils.hasText(searchCriteria.get("nombreProducto"))){
            spec = spec.and(ProductSearcherSpecification.likeNombreProducto(searchCriteria.get("nombreProducto")));
        }

        if(StringUtils.hasText(searchCriteria.get("tipoProducto"))){
            spec = spec.and(ProductSearcherSpecification.equalsTipoProducto(searchCriteria.get("tipoProducto")));
        }

        return productRepository.findAll(spec, pageable).map(productMapper::toProductDTO).getContent();
    }
}

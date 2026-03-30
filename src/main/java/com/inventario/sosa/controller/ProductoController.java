package com.inventario.sosa.controller;

import com.inventario.sosa.dto.ProductDTO;
import com.inventario.sosa.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/page")
public class ProductoController {

    @Autowired
    private ProductService productService;

    @GetMapping("/find")
    public ResponseEntity<List<ProductDTO>> findAll(@RequestParam(defaultValue ="0", required = false) int pageNum, @RequestParam(defaultValue = "5", required = false) int pageSize, @RequestParam(defaultValue = "id", required = false) String order, @RequestParam(defaultValue = "true", required = false) Boolean asc,@RequestParam Map<String, String> criteria){
        Sort sort = asc ? Sort.by(order).ascending() : Sort.by(order).descending();

        Pageable pageable = PageRequest.of(pageNum, pageSize, sort);

        var prod = productService.findAll(criteria, pageable);

        return ResponseEntity.status(HttpStatus.OK).body(prod);
    }
}

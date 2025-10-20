package com.fiap.sprint4.soa_webservices.service;

import com.fiap.sprint4.soa_webservices.domain.dto.ProductDTO;

import java.util.List;

public interface ProductService {
    ProductDTO create(ProductDTO dto);
    ProductDTO getById(Long id);
    List<ProductDTO> listAll();
    ProductDTO update(Long id, ProductDTO dto);
    void delete(Long id);
}

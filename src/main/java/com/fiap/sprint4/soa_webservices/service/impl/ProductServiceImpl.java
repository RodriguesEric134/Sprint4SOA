package com.fiap.sprint4.soa_webservices.service.impl;

import com.fiap.sprint4.soa_webservices.domain.dto.ProductDTO;
import com.fiap.sprint4.soa_webservices.domain.entity.Product;
import com.fiap.sprint4.soa_webservices.exception.BusinessException;
import com.fiap.sprint4.soa_webservices.exception.ResourceNotFoundException;
import com.fiap.sprint4.soa_webservices.repository.ProductRepository;
import com.fiap.sprint4.soa_webservices.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductDTO create(ProductDTO dto) {
        if (repository.existsByName(dto.getName())) {
            throw new BusinessException("Já existe produto com nome: " + dto.getName());
        }
        Product entity = toEntity(dto);
        entity.setId(null); // garantir INSERT
        Product saved = repository.save(entity);
        return toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductDTO getById(Long id) {
        Product p = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: id=" + id));
        return toDTO(p);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductDTO> listAll() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: id=" + id));

        // valida duplicidade de nome (se mudou)
        if (!existing.getName().equals(dto.getName()) && repository.existsByName(dto.getName())) {
            throw new BusinessException("Já existe produto com nome: " + dto.getName());
        }

        existing.setName(dto.getName());
        existing.setPrice(dto.getPrice());
        existing.setDescription(dto.getDescription());

        Product updated = repository.save(existing);
        return toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Produto não encontrado: id=" + id);
        }
        repository.deleteById(id);
    }

    // ===== mappers locais =====
    private ProductDTO toDTO(Product p) {
        return new ProductDTO(p.getId(), p.getName(), p.getPrice(), p.getDescription());
    }

    private Product toEntity(ProductDTO dto) {
        return new Product(dto.getId(), dto.getName(), dto.getPrice(), dto.getDescription());
    }
}

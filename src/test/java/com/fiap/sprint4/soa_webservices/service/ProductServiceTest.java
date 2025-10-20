package com.fiap.sprint4.soa_webservices.service;

import com.fiap.sprint4.soa_webservices.domain.dto.ProductDTO;
import com.fiap.sprint4.soa_webservices.domain.entity.Product;
import com.fiap.sprint4.soa_webservices.exception.BusinessException;
import com.fiap.sprint4.soa_webservices.repository.ProductRepository;
import com.fiap.sprint4.soa_webservices.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductServiceImpl service;

    @Test
    void create_deveSalvarQuandoNomeNaoExiste() {
        ProductDTO dto = new ProductDTO(null, "Teclado", 100.0, "Mecânico");
        when(repository.existsByName("Teclado")).thenReturn(false);
        when(repository.save(any(Product.class)))
                .thenAnswer(inv -> {
                    Product p = inv.getArgument(0);
                    p.setId(1L);
                    return p;
                });

        ProductDTO created = service.create(dto);

        assertNotNull(created.getId());
        assertEquals("Teclado", created.getName());
        verify(repository).save(any(Product.class));
    }

    @Test
    void create_deveLancarBusinessExceptionQuandoNomeDuplicado() {
        ProductDTO dto = new ProductDTO(null, "Teclado", 100.0, "Mecânico");
        when(repository.existsByName("Teclado")).thenReturn(true);

        assertThrows(BusinessException.class, () -> service.create(dto));
        verify(repository, never()).save(any(Product.class));
    }

    @Test
    void update_deveAtualizarCamposBasicos() {
        Product existente = new Product(1L, "Antigo", 50.0, "Velho");
        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.existsByName("Novo")).thenReturn(false);
        when(repository.save(any(Product.class))).thenAnswer(inv -> inv.getArgument(0));

        ProductDTO dto = new ProductDTO(null, "Novo", 99.0, "Atualizado");
        ProductDTO atualizado = service.update(1L, dto);

        assertEquals("Novo", atualizado.getName());
        assertEquals(99.0, atualizado.getPrice());
        assertEquals("Atualizado", atualizado.getDescription());
    }
}

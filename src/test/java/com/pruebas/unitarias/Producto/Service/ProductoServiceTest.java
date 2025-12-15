package com.pruebas.unitarias.Producto.Service;

import com.pruebas.unitarias.Producto.Model.Producto;
import com.pruebas.unitarias.Producto.Repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductoServiceTest {

    private ProductoRepository repo;
    private ProductoService service;

    @BeforeEach
    void setup() {
        repo = mock(ProductoRepository.class);
        service = new ProductoService(repo);
    }

    @Test
    void testGetAll() {
        when(repo.findAll()).thenReturn(List.of(new Producto()));

        List<Producto> result = service.getAll();

        assertEquals(1, result.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void testSave() {
        Producto prod = new Producto();
        prod.setName("Mouse Gamer");
        prod.setPrice(new BigDecimal("19990"));

        when(repo.save(prod)).thenReturn(prod);

        Producto result = service.save(prod);

        assertNotNull(result);
        assertEquals("Mouse Gamer", result.getName());
        verify(repo, times(1)).save(prod);
    }

    @Test
    void testDelete() {
        service.delete(1L);

        verify(repo, times(1)).deleteById(1L);
    }

    @Test
    void testGetById() {
        Producto prod = new Producto();
        prod.setId(10L);

        when(repo.findById(10L)).thenReturn(Optional.of(prod));

        Optional<Producto> result = service.getById(10L);

        assertTrue(result.isPresent());
        assertEquals(10L, result.get().getId());
    }

    @Test
    void testGetById_NotFound() {
        when(repo.findById(99L)).thenReturn(Optional.empty());

        Optional<Producto> result = service.getById(99L);

        assertFalse(result.isPresent());
        verify(repo, times(1)).findById(99L);
    }
}

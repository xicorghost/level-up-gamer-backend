package com.pruebas.unitarias.Producto.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pruebas.unitarias.Producto.Model.Producto;
import com.pruebas.unitarias.Producto.Service.ProductoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductoController.class)
public class ProductoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductoService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void testGetAll() throws Exception {
        Producto prod = new Producto();
        prod.setName("Teclado Gamer");

        when(service.getAll()).thenReturn(List.of(prod));

        mockMvc.perform(get("/api/productos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Teclado Gamer"));

        verify(service, times(1)).getAll();
    }

    @Test
    void testGetById() throws Exception {
        Producto prod = new Producto();
        prod.setId(1L);
        prod.setName("Audífonos");

        when(service.getById(1L)).thenReturn(Optional.of(prod));

        mockMvc.perform(get("/api/productos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Audífonos"));

        verify(service, times(1)).getById(1L);
    }

    @Test
    void testGetById_NotFound() throws Exception {
        when(service.getById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/productos/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreate() throws Exception {
        Producto prod = new Producto();
        prod.setName("Mouse RGB");
        prod.setPrice(new BigDecimal("12990"));

        when(service.save(any())).thenReturn(prod);

        mockMvc.perform(post("/api/productos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(prod)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Mouse RGB"));

        verify(service, times(1)).save(any());
    }

   @Test
    void testUpdate() throws Exception {
    Producto prod = new Producto();
    prod.setId(1L);
    prod.setName("Producto Editado");

    when(service.update(eq(1L), any(Producto.class))).thenReturn(prod);

    mockMvc.perform(put("/api/productos/1")
            .contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(prod)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Producto Editado"));
}


    @Test
    void testDelete() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/productos/1"))
                .andExpect(status().isNoContent());

        verify(service, times(1)).delete(1L);
    }
}

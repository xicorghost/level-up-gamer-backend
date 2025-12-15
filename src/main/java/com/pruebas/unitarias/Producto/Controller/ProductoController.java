package com.pruebas.unitarias.Producto.Controller;

import com.pruebas.unitarias.Producto.Model.Producto;
import com.pruebas.unitarias.Producto.Service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<Producto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID (ESTO FALTABA)
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getById(@PathVariable Long id) {
        Optional<Producto> producto = service.getById(id);

        return producto
                .map(ResponseEntity::ok)          // 200 OK
                .orElse(ResponseEntity.notFound().build()); // 404 NOT FOUND
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Producto> create(@RequestBody Producto producto) {
        Producto saved = service.save(producto);
        return ResponseEntity.ok(saved); // Tests esperan 200
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204 NO CONTENT
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Producto> update(@PathVariable Long id, @RequestBody Producto producto) {
        Producto updated = service.update(id, producto);

        if (updated == null) {
            return ResponseEntity.notFound().build(); // Evita JSON vacío
        }

        return ResponseEntity.ok(updated); // 200 + JSON COMPLETO
    }
}

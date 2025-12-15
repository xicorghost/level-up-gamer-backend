package com.pruebas.unitarias.Producto.Service;

import com.pruebas.unitarias.Producto.Model.Producto;
import com.pruebas.unitarias.Producto.Repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> getAll() {
        return repository.findAll();
    }

    public Optional<Producto> getById(Long id) {
        return repository.findById(id);
    }

    public Producto save(Producto producto) {
        return repository.save(producto);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
    public Producto update(Long id, Producto updated) {
    return repository.findById(id).map(producto -> {

        producto.setCode(updated.getCode());
        producto.setCategory(updated.getCategory());
        producto.setName(updated.getName());
        producto.setPrice(updated.getPrice());
        producto.setDescription(updated.getDescription());
        producto.setImage(updated.getImage());
        producto.setStock(updated.getStock());

        return repository.save(producto);
    }).orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
}

}

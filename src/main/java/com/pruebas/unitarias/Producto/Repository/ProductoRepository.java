package com.pruebas.unitarias.Producto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pruebas.unitarias.Producto.Model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}

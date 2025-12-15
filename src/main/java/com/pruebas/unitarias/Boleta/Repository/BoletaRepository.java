package com.pruebas.unitarias.Boleta.Repository;

import com.pruebas.unitarias.Boleta.Model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoletaRepository extends JpaRepository<Boleta, Long> {
}

package com.pruebas.unitarias.Usuario.Repository;

import com.pruebas.unitarias.Usuario.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    Optional<Usuario> findByEmailAndPassword(String email, String password);

    Optional<Usuario> findByCodigoReferido(String codigoReferido);
}
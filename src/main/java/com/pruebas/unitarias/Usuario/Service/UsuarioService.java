package com.pruebas.unitarias.Usuario.Service;

import com.pruebas.unitarias.Usuario.Model.Usuario;
import com.pruebas.unitarias.Usuario.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;

    public UsuarioService(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    // =========================
    // REGISTRO
    // =========================
    public Usuario registrarUsuario(Usuario usuario) {

        // 🔞 Validar mayor de edad
        if (usuario.getEdad() < 18) {
            throw new RuntimeException("Debes ser mayor de 18 años");
        }

        // 🎓 Validar DUOC
        boolean esDuoc = usuario.getEmail().toLowerCase().endsWith("@duoc.cl");
        usuario.setDuoc(esDuoc);

        // 💸 Descuento de por vida
        if (esDuoc) {
            usuario.setDescuento(new BigDecimal("0.20"));
        } else {
            usuario.setDescuento(BigDecimal.ZERO);
        }

        // 🎮 GAMIFICACIÓN
        usuario.setPuntos(0);
        usuario.setNivel(1);
        usuario.setCodigoReferido(
                "LEVELUP-" + (int) (Math.random() * 9000 + 1000)
        );

        return usuarioRepo.save(usuario);
    }

    // =========================
    // LOGIN SIMPLE
    // =========================
    public Usuario login(String email, String password) {

        return usuarioRepo.findByEmailAndPassword(email, password)
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));
    }

    // =========================
    // SUMAR PUNTOS
    // =========================
    public Usuario sumarPuntos(Long userId, int puntos) {

        Usuario usuario = usuarioRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        int total = usuario.getPuntos() + puntos;
        usuario.setPuntos(total);
        usuario.setNivel(total / 500 + 1);

        return usuarioRepo.save(usuario);
    }
}
package com.pruebas.unitarias.Usuario.Controller;

import com.pruebas.unitarias.Usuario.Model.Usuario;
import com.pruebas.unitarias.Usuario.Service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> registrar(@RequestBody Usuario usuario) {
        Usuario creado = service.registrarUsuario(usuario);
        creado.setPassword(null); // 🔒 ocultar password
        return ResponseEntity.ok(creado);
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody Usuario usuario) {

        Usuario encontrado = service.login(
                usuario.getEmail(),
                usuario.getPassword()
        );

        encontrado.setPassword(null); // 🔒 ocultar password
        return ResponseEntity.ok(encontrado);
    }
}
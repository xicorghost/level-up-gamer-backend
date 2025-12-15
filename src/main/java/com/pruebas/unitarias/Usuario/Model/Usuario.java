package com.pruebas.unitarias.Usuario.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    private String apellido;

    @Email
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank
    private String password;

    // 🔞 EDAD (OBLIGATORIA)
    private int edad;

    // 🎓 DUOC
    private boolean duoc;

    @Column(precision = 5, scale = 2)
    private BigDecimal descuento;

    // 🎮 GAMIFICACIÓN
    private int puntos;

    private int nivel;

    @Column(unique = true)
    private String codigoReferido;
}

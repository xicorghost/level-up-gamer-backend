package com.pruebas.unitarias.Boleta.Model;

import lombok.Data;
import java.util.List;

@Data
public class CompraRequestDTO {
    
    // --- DATOS DE DIRECCIÓN (CheckoutData de TypeScript) ---
    private String nombre;
    private String apellido;
    private String correo;
    private String calle;
    private String departamento;
    private String region;
    private String comuna;
    private String indicaciones;
    
    // --- DATOS DE LA COMPRA ---
    private String userEmail; // ID del usuario para buscar
    private double subtotal;
    private double descuento;
    private double total;
    
    // --- DETALLES DE LOS ÍTEMS (Lista del DTO anterior) ---
    private List<DetalleCompraDTO> items; 
}

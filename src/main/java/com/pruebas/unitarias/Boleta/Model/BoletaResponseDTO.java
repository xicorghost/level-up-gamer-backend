package com.pruebas.unitarias.Boleta.Model;

import lombok.Data;
import java.util.List;

@Data
public class BoletaResponseDTO {
    
    // --- DATOS PRINCIPALES DE LA BOLETA (Coincide con BoletaResult) ---
    private Long id; // Si usas Long, el frontend lo interpreta como number
    private String fecha; // Formateado desde LocalDateTime a String
    private String usuarioEmail;
    
    private double total;
    private double subtotal;
    private double descuento;
    
    private String estado;

    // --- DATOS DE ENTREGA ADICIONALES ---
    private String nombreCompleto;
    private String direccionEntrega;
    
    // --- DETALLE DE ÍTEMS ---
    private List<DetalleBoletaDTO> detalles; 

    // Subclase estática para los detalles de la respuesta
    @Data
    public static class DetalleBoletaDTO {
        // Coincide con la estructura anidada en BoletaResult.detalles
        private String productoNombre;
        private int cantidad;
        private double precioUnitario; 
    }
}

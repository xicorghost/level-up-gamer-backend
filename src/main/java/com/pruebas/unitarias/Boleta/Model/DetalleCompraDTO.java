package com.pruebas.unitarias.Boleta.Model;

import lombok.Data;

@Data // Proporciona getters, setters, toString, etc.
public class DetalleCompraDTO {
    // Coincide con PurchaseItemDTO de TypeScript
    
    private Long productId; 
    private int quantity;
    private double price; // Precio unitario en el momento de la compra
}

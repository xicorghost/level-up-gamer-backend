package com.pruebas.unitarias.Producto.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal; // Importamos BigDecimal para precisión monetaria

@Data // Proporciona getters, setters, toString, equals y hashCode (gracias a Lombok)
@NoArgsConstructor // Genera un constructor sin argumentos
@AllArgsConstructor // Genera un constructor con todos los argumentos
@Entity // Indica que esta clase es una entidad de JPA (una tabla en la BD)
@Table(name = "productos") // Define el nombre de la tabla en la BD
public class Producto {
    
    // --- Mapeo de la interfaz Product de TypeScript ---

    @Id // Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-incremental
    private Long id; // Usaremos Long para el ID generado por la BD
    
    // TypeScript: code: string;
    @Column(nullable = false, unique = true) // No nulo y único
    @NotBlank(message = "El código es obligatorio")
    private String code; 
    
    // TypeScript: category: string;
    @Column(nullable = false)
    private String category;
    
    // TypeScript: name: string;
    @Column(nullable = false)
    @NotBlank(message = "El nombre es obligatorio")
    private String name;
    
    // TypeScript: price: number;
    // Usamos BigDecimal para evitar errores de precisión con dinero.
    // Si envías un número de JS, Spring lo mapea correctamente.
    @Column(nullable = false, precision = 10, scale = 2) 
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
    private BigDecimal price; 
    
    // TypeScript: description: string;
    @Lob // Usamos Lob (Large Object) si la descripción es muy larga
    private String description;
    
    // TypeScript: image: string; (URL de la imagen)
    private String image;
    
    // TypeScript: stock: number;
    @Column(nullable = false)
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;
    
    // NOTA IMPORTANTE: 
    // Los campos 'id' y 'code' (código único) son cruciales para el manejo del CRUD en el backend.
    // Aunque la interfaz de React no tiene 'id', la BD de Spring Boot lo requiere para la clave primaria.
}

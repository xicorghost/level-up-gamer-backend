package com.pruebas.unitarias.Boleta.Service;

import com.pruebas.unitarias.Boleta.Model.*;
import com.pruebas.unitarias.Boleta.Model.DetalleBoleta;
import com.pruebas.unitarias.Boleta.Repository.BoletaRepository;
import com.pruebas.unitarias.Producto.Model.Producto;
import com.pruebas.unitarias.Producto.Repository.ProductoRepository;
import com.pruebas.unitarias.Usuario.Model.Usuario;
import com.pruebas.unitarias.Usuario.Repository.UsuarioRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepo;
    private final UsuarioRepository usuarioRepo;
    private final ProductoRepository productoRepo;

    public BoletaService(
            BoletaRepository boletaRepo,
            UsuarioRepository usuarioRepo,
            ProductoRepository productoRepo) {
        this.boletaRepo = boletaRepo;
        this.usuarioRepo = usuarioRepo;
        this.productoRepo = productoRepo;
    }

    /**
     * 🛑 Método principal que el Controller invoca.
     * Procesa toda la lógica de compra, persistencia y mapeo de DTO.
     * @param compraDTO DTO con los datos de compra y dirección.
     * @return DTO de respuesta para el frontend.
     */
    @Transactional // Asegura que las operaciones de DB sean atómicas
    public BoletaResponseDTO procesarCompra(CompraRequestDTO compraDTO) {

        // 1. Obtener Entidades (Usuario)
        Usuario usuario = usuarioRepo.findByEmail(compraDTO.getUserEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no existe: " + compraDTO.getUserEmail()));

        // 2. Crear la entidad Boleta (Usando totales calculados por el frontend)
        Boleta boleta = new Boleta();
        boleta.setFecha(LocalDateTime.now());
        boleta.setUsuario(usuario);
        
        boleta.setSubtotal(BigDecimal.valueOf(compraDTO.getSubtotal()));
        boleta.setDescuento(BigDecimal.valueOf(compraDTO.getDescuento()));
        boleta.setTotal(BigDecimal.valueOf(compraDTO.getTotal()));
        
        boleta.setEstado("COMPLETADA"); 

        // 3. Crear y relacionar DetalleBoleta y actualizar stock
        List<DetalleBoleta> detalles = compraDTO.getItems().stream()
            .map(itemDTO -> {
                // Buscar el Producto real
                Producto producto = productoRepo.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new RuntimeException("Producto no existe: " + itemDTO.getProductId()));
                
                DetalleBoleta detalle = new DetalleBoleta();
                detalle.setBoleta(boleta); // Relacionar de ManyToOne a OneToMany
                detalle.setProducto(producto);
                detalle.setCantidad(itemDTO.getQuantity());
                detalle.setPrecioUnitario(BigDecimal.valueOf(itemDTO.getPrice())); 
                
                // Actualizar stock y guardar Producto (opcional, pero crucial)
                producto.setStock(producto.getStock() - itemDTO.getQuantity());
                productoRepo.save(producto);

                return detalle;
            }).collect(Collectors.toList());

        boleta.setDetalles(detalles);

        // 4. Guardar la Boleta (persiste también los detalles por CascadeType.ALL)
        Boleta boletaGuardada = boletaRepo.save(boleta);
        
        // 5. Mapear al DTO de Respuesta
        return mapToBoletaResponseDTO(boletaGuardada, compraDTO);
    }
    
    /**
     * Método helper para mapear la entidad persistida al DTO de respuesta.
     */
    private BoletaResponseDTO mapToBoletaResponseDTO(Boleta boleta, CompraRequestDTO compraDTO) {
        BoletaResponseDTO dto = new BoletaResponseDTO();
        
        dto.setId(boleta.getId());
        dto.setFecha(boleta.getFecha().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
        dto.setUsuarioEmail(boleta.getUsuario().getEmail());
        dto.setTotal(boleta.getTotal().doubleValue());
        dto.setSubtotal(boleta.getSubtotal().doubleValue());
        dto.setDescuento(boleta.getDescuento().doubleValue());
        dto.setEstado(boleta.getEstado());

        // Concatenar datos de dirección para la respuesta
        String departamento = compraDTO.getDepartamento() != null && !compraDTO.getDepartamento().isEmpty() 
            ? ", Depto: " + compraDTO.getDepartamento() 
            : "";

        dto.setNombreCompleto(compraDTO.getNombre() + " " + compraDTO.getApellido());
        dto.setDireccionEntrega(
            compraDTO.getCalle() + departamento + ", " + 
            compraDTO.getComuna() + ", " + 
            compraDTO.getRegion()
        );

        // Mapeo de Detalles
        List<BoletaResponseDTO.DetalleBoletaDTO> detallesDTO = boleta.getDetalles().stream()
            .map(detalle -> {
                BoletaResponseDTO.DetalleBoletaDTO detalleDTO = new BoletaResponseDTO.DetalleBoletaDTO();
                detalleDTO.setProductoNombre(detalle.getProducto().getName());
                detalleDTO.setCantidad(detalle.getCantidad());
                detalleDTO.setPrecioUnitario(detalle.getPrecioUnitario().doubleValue());
                return detalleDTO;
            }).collect(Collectors.toList());

        dto.setDetalles(detallesDTO);
        return dto;
    }
    
    // Este es el método original que ya no se usa y puede ser eliminado o marcado como obsoleto.
    @Deprecated
    public Boleta crearBoleta(String email, List<DetalleBoleta> detalles) {
        throw new UnsupportedOperationException("Usar procesarCompra(CompraRequestDTO) en su lugar.");
    }
}
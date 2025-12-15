package com.pruebas.unitarias.Boleta.Controller;

import com.pruebas.unitarias.Boleta.Model.Boleta;
import com.pruebas.unitarias.Boleta.Model.BoletaResponseDTO;
import com.pruebas.unitarias.Boleta.Model.CompraRequestDTO;
import com.pruebas.unitarias.Boleta.Model.DetalleBoleta;
import com.pruebas.unitarias.Boleta.Service.BoletaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin(origins = "*")
public class BoletaController {
    private final BoletaService service;

     public BoletaController(BoletaService service) {
        this.service = service;
    }

    @PostMapping // ✅ Escucha POST /api/compras
    // 🛑 Ahora espera el DTO completo del cuerpo (no RequestParam + RequestBody separados)
    public ResponseEntity<BoletaResponseDTO> crearBoleta(
    @RequestBody CompraRequestDTO compraDTO) {

     // Llama al nuevo método del servicio que procesa la compra completa
    BoletaResponseDTO response = service.procesarCompra(compraDTO);

    return ResponseEntity.ok(response);
    }
}

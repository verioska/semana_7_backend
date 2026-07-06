package com.minimarket.controller;

import com.minimarket.entity.DetalleVenta;
import com.minimarket.service.DetalleVentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-ventas")
@Tag(name = "Detalle de ventas", description = "Administracion del detalle de productos vendidos")
public class DetalleVentaController {

    @Autowired
    private DetalleVentaService detalleVentaService;

    @GetMapping
    @Operation(summary = "Listar detalles de venta")
    @ApiResponse(responseCode = "200", description = "Detalles obtenidos correctamente")
    public List<DetalleVenta> listarDetalleVentas() {
        return detalleVentaService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar detalle de venta por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Detalle encontrado",
                    content = @Content(schema = @Schema(implementation = DetalleVenta.class))),
            @ApiResponse(responseCode = "404", description = "Detalle no encontrado", content = @Content)
    })
    public ResponseEntity<DetalleVenta> obtenerDetalleVentaPorId(
            @Parameter(description = "ID del detalle de venta", example = "1") @PathVariable Long id) {
        DetalleVenta detalleVenta = detalleVentaService.findById(id);
        return (detalleVenta != null) ? ResponseEntity.ok(detalleVenta) : ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Crear detalle de venta")
    @ApiResponse(responseCode = "200", description = "Detalle creado correctamente")
    public DetalleVenta guardarDetalleVenta(@RequestBody DetalleVenta detalleVenta) {
        return detalleVentaService.save(detalleVenta);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar detalle de venta")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Detalle actualizado"),
            @ApiResponse(responseCode = "404", description = "Detalle no encontrado", content = @Content)
    })
    public ResponseEntity<DetalleVenta> actualizarDetalleVenta(
            @Parameter(description = "ID del detalle de venta", example = "1") @PathVariable Long id,
            @RequestBody DetalleVenta detalleVenta) {
        DetalleVenta existente = detalleVentaService.findById(id);
        if (existente != null) {
            detalleVenta.setId(id);
            return ResponseEntity.ok(detalleVentaService.save(detalleVenta));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar detalle de venta")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Detalle eliminado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Detalle no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminarDetalleVenta(
            @Parameter(description = "ID del detalle de venta", example = "1") @PathVariable Long id) {
        DetalleVenta detalleVenta = detalleVentaService.findById(id);
        if (detalleVenta != null) {
            detalleVentaService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

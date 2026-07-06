package com.minimarket.controller;

import com.minimarket.entity.Carrito;
import com.minimarket.service.CarritoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@Tag(name = "Carrito", description = "Operaciones para consultar y administrar productos agregados al carrito")
public class CarritoController {

    @Autowired
    private CarritoService carritoService;

    @GetMapping
    @Operation(summary = "Listar items del carrito", description = "Obtiene todos los productos agregados a carritos.")
    @ApiResponse(responseCode = "200", description = "Listado de items obtenido correctamente")
    public List<Carrito> listarCarrito() {
        return carritoService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar item del carrito por ID", description = "Obtiene un item especifico del carrito mediante su identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Item encontrado",
                    content = @Content(schema = @Schema(implementation = Carrito.class))),
            @ApiResponse(responseCode = "404", description = "Item no encontrado", content = @Content)
    })
    public ResponseEntity<Carrito> obtenerCarritoPorId(
            @Parameter(description = "ID del item del carrito", example = "1") @PathVariable Long id) {
        Carrito carrito = carritoService.findById(id);
        return (carrito != null) ? ResponseEntity.ok(carrito) : ResponseEntity.notFound().build();
    }

    @PostMapping
    @Operation(summary = "Agregar producto al carrito", description = "Registra un producto y cantidad para el carrito de un usuario.")
    @ApiResponse(responseCode = "200", description = "Producto agregado al carrito",
            content = @Content(schema = @Schema(implementation = Carrito.class)))
    public Carrito agregarProductoAlCarrito(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del item que se agregara al carrito",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Carrito.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "usuario": { "id": 1 },
                                      "producto": { "id": 1 },
                                      "cantidad": 3
                                    }
                                    """)
                    )
            )
            @RequestBody Carrito carrito) {
        return carritoService.save(carrito);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar item del carrito", description = "Modifica el producto, usuario o cantidad de un item existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Item actualizado",
                    content = @Content(schema = @Schema(implementation = Carrito.class))),
            @ApiResponse(responseCode = "404", description = "Item no encontrado", content = @Content)
    })
    public ResponseEntity<Carrito> actualizarCarrito(
            @Parameter(description = "ID del item del carrito", example = "1") @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevos datos del item del carrito",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = Carrito.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "usuario": { "id": 1 },
                                      "producto": { "id": 1 },
                                      "cantidad": 5
                                    }
                                    """)
                    )
            )
            @RequestBody Carrito carrito) {
        Carrito existente = carritoService.findById(id);
        if (existente != null) {
            carrito.setId(id);
            return ResponseEntity.ok(carritoService.save(carrito));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar item del carrito", description = "Elimina un producto agregado al carrito mediante su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Item eliminado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Item no encontrado", content = @Content)
    })
    public ResponseEntity<Void> eliminarProductoDelCarrito(
            @Parameter(description = "ID del item del carrito", example = "1") @PathVariable Long id) {
        Carrito carrito = carritoService.findById(id);
        if (carrito != null) {
            carritoService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RuizX
 */
package com.tienda.serviciosapi.config;

import com.tienda.serviciosapi.modelo.Pago;
import com.tienda.serviciosapi.servicio.PagoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.junit.jupiter.api.Tag;

@RestController
@RequestMapping("/api/pagos")
@Tag(name = "Pagos", description = "Gestión de pagos")
public class PagoControlador {

    private final PagoServicio pagoServicio;

    public PagoControlador(PagoServicio pagoServicio) {
        this.pagoServicio = pagoServicio;
    }

    @Operation(summary = "Crear un nuevo pago")
    @PostMapping
    public Pago crear(@RequestBody Pago pago) {
        return pagoServicio.crearPago(pago);
    }

    @Operation(summary = "Obtener pago por ID")
    @GetMapping("/{id}")
    public Pago obtener(@PathVariable Long id) {
        return pagoServicio.obtenerPagoPorId(id);
    }

    @Operation(summary = "Listar todos los pagos")
    @GetMapping
    public List<Pago> listar() {
        return pagoServicio.listarPagos();
    }

    @Operation(summary = "Actualizar un pago")
    @PutMapping("/{id}")
    public Pago actualizar(@PathVariable Long id, @RequestBody Pago pago) {
        return pagoServicio.actualizarPago(id, pago);
    }

    @Operation(summary = "Eliminar un pago")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        pagoServicio.eliminarPago(id);
    }
}

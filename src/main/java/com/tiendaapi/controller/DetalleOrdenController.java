/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaapi.controller;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.DetalleOrden;
import com.tienda.serviciosapi.servicio.DetalleOrdenServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-orden")
public class DetalleOrdenController {

    private final DetalleOrdenServicio detalleOrdenServicio;

    public DetalleOrdenController(DetalleOrdenServicio detalleOrdenServicio) {
        this.detalleOrdenServicio = detalleOrdenServicio;
    }

    @GetMapping
    public ResponseEntity<List<DetalleOrden>> listar() {
        return ResponseEntity.ok(detalleOrdenServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleOrden> obtener(@PathVariable Long id) {
        DetalleOrden d = detalleOrdenServicio.obtenerPorId(id);
        return d != null ? ResponseEntity.ok(d) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<DetalleOrden> crear(@RequestBody DetalleOrden detalle) {
        DetalleOrden creado = detalleOrdenServicio.guardar(detalle);
        return ResponseEntity.status(201).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleOrden> actualizar(@PathVariable Long id, @RequestBody DetalleOrden detalle) {
        DetalleOrden actualizado = detalleOrdenServicio.actualizar(id, detalle);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        detalleOrdenServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

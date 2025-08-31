/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaapi.controller;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Inventario;
import com.tienda.serviciosapi.servicio.InventarioServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    private final InventarioServicio inventarioServicio;

    public InventarioController(InventarioServicio inventarioServicio) {
        this.inventarioServicio = inventarioServicio;
    }

    @GetMapping
    public ResponseEntity<List<Inventario>> listar() {
        return ResponseEntity.ok(inventarioServicio.listarTodos());
    }

    @GetMapping("/producto/{idProducto}")
    public ResponseEntity<Inventario> obtenerPorProducto(@PathVariable Long idProducto) {
        Inventario inv = inventarioServicio.obtenerPorProducto(idProducto);
        return inv != null ? ResponseEntity.ok(inv) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Inventario> crear(@RequestBody Inventario inventario) {
        Inventario creado = inventarioServicio.guardar(inventario);
        return ResponseEntity.status(201).body(creado);
    }

    @PutMapping("/{idProducto}")
    public ResponseEntity<Inventario> actualizar(@PathVariable Long idProducto, @RequestBody Inventario inventario) {
        Inventario actualizado = inventarioServicio.actualizarPorProducto(idProducto, inventario);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idProducto}")
    public ResponseEntity<Void> eliminar(@PathVariable Long idProducto) {
        inventarioServicio.eliminarPorProducto(idProducto);
        return ResponseEntity.noContent().build();
    }
}

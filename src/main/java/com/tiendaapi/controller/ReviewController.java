/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaapi.controller;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Review;
import com.tienda.serviciosapi.servicio.ReviewServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewServicio reviewServicio;

    public ReviewController(ReviewServicio reviewServicio) {
        this.reviewServicio = reviewServicio;
    }

    @GetMapping
    public ResponseEntity<List<Review>> listar() {
        return ResponseEntity.ok(reviewServicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Review> obtener(@PathVariable Long id) {
        Review r = reviewServicio.obtenerPorId(id);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Review> crear(@RequestBody Review review) {
        Review creado = reviewServicio.guardar(review);
        return ResponseEntity.status(201).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Review> actualizar(@PathVariable Long id, @RequestBody Review review) {
        Review actualizado = reviewServicio.actualizar(id, review);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        reviewServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

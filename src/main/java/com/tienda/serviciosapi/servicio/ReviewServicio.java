/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Review;
import java.util.List;

public interface ReviewServicio {
    List<Review> listarTodos();
    Review obtenerPorId(Long id);
    Review guardar(Review review);
    Review actualizar(Long id, Review review);
    void eliminar(Long id);
}

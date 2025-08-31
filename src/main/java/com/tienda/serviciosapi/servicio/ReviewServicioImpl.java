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
import com.tiendaapi.Repository.ReviewRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewServicioImpl implements ReviewServicio {

    @Autowired
    private ReviewRepositorio reviewRepositorio;

    public List<Review> listarReviews() {
        return reviewRepositorio.findAll();
    }

    public Optional<Review> obtenerReviewPorId(Long id) {
        return reviewRepositorio.findById(id);
    }

    public Review guardarReview(Review review) {
        return reviewRepositorio.save(review);
    }

    public Review actualizarReview(Long id, Review review) {
        Optional<Review> reviewExistente = reviewRepositorio.findById(id);

        if (reviewExistente.isPresent()) {
            Review existente = reviewExistente.get();
            existente.setCalificacion(review.getCalificacion());
            existente.setComentario(review.getComentario());
            // 👇 quitamos existente.setFecha() porque se maneja automáticamente
            return reviewRepositorio.save(existente);
        } else {
            return null;
        }
    }

    public void eliminarReview(Long id) {
        reviewRepositorio.deleteById(id);
    }

    @Override
    public List<Review> listarTodos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Review obtenerPorId(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Review guardar(Review review) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Review actualizar(Long id, Review review) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaapi.Repository;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepositorio extends JpaRepository<Review, Long> {}

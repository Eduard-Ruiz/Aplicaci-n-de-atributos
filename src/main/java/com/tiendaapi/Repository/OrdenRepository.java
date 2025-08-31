/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tiendaapi.Repository;

/**
 *
 * @author RuizX
 */


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tienda.serviciosapi.modelo.Orden;
import java.util.List;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Long> {

    // Buscar todas las órdenes de un usuario
    List<Orden> findByUsuarioId(Long usuarioId);

    // Buscar órdenes por estado (ej: PENDIENTE, PAGADA, ENVIADA)
    List<Orden> findByEstado(String estado);
}

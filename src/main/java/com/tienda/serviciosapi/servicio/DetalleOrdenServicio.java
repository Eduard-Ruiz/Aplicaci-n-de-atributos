/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.DetalleOrden;
import com.tiendaapi.Repository.DetalleOrdenRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetalleOrdenServicio {

    private final DetalleOrdenRepository repository;

    public DetalleOrdenServicio(DetalleOrdenRepository repository) {
        this.repository = repository;
    }

    public List<DetalleOrden> listar() {
        return repository.findAll();
    }

    public Optional<DetalleOrden> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public DetalleOrden guardar(DetalleOrden detalle) {
        return repository.save(detalle);
    }

    public DetalleOrden actualizar(Long id, DetalleOrden detalleActualizado) {
        return repository.findById(id).map(existente -> {
            existente.setProducto(detalleActualizado.getProducto());
            existente.setCantidad(detalleActualizado.getCantidad());
            existente.setPrecio(detalleActualizado.getPrecio());
            return repository.save(existente);
        }).orElseThrow(() -> new RuntimeException("Detalle de orden no encontrado"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public DetalleOrden obtenerPorId(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

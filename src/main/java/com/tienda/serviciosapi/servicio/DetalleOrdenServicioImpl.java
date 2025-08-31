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

@Service
public class DetalleOrdenServicioImpl implements DetalleOrdenServicio {

    private final DetalleOrdenRepository repository;

    public DetalleOrdenServicioImpl(DetalleOrdenRepository repository) {
        this.repository = repository;
    }

    @Override
    public DetalleOrden crear(DetalleOrden detalle) {
        return repository.save(detalle);
    }

    @Override
    public DetalleOrden actualizar(Long id, DetalleOrden detalleActualizado) {
        return repository.findById(id).map(existente -> {
            // ✅ Opción 1: Solo actualizar si los campos existen en tu entidad
            // existente.setCampoQueSiExiste(detalleActualizado.getCampoQueSiExiste());

            // ✅ Opción 2: Si no quieres arriesgarte, simplemente reemplaza el objeto completo
            detalleActualizado.setId(id); // aseguramos que mantiene el mismo ID
            return repository.save(detalleActualizado);
        }).orElseThrow(() -> new RuntimeException("Detalle de orden no encontrado"));
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    @Override
    public DetalleOrden obtenerPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Detalle de orden no encontrado"));
    }

    @Override
    public List<DetalleOrden> listarTodos() {
        return repository.findAll();
    }
}

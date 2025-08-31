/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Orden;
import com.tiendaapi.Repository.OrdenRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrdenServicio {

    private final OrdenRepository repository;

    public OrdenServicio(OrdenRepository repository) {
        this.repository = repository;
    }

    public List<Orden> listar() {
        return repository.findAll();
    }

    public Optional<Orden> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Orden guardar(Orden orden) {
        return repository.save(orden);
    }

    public Orden actualizar(Long id, Orden ordenActualizado) {
        return repository.findById(id).map(existente -> {
            existente.setUsuario(ordenActualizado.getUsuario());
            existente.setFecha(ordenActualizado.getFecha());
            existente.setTotal(ordenActualizado.getTotal());
            return repository.save(existente);
        }).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Orden obtenerPorId(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

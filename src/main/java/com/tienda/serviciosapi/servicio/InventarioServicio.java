/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Inventario;
import com.tiendaapi.Repository.InventarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventarioServicio {

    private final InventarioRepository repository;

    public InventarioServicio(InventarioRepository repository) {
        this.repository = repository;
    }

    public List<Inventario> listar() {
        return repository.findAll();
    }

    public Optional<Inventario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Inventario guardar(Inventario inventario) {
        return repository.save(inventario);
    }

    public Inventario actualizar(Long id, Inventario inventarioActualizado) {
        return repository.findById(id).map(existente -> {
            existente.setProducto(inventarioActualizado.getProducto());
            existente.setCantidad(inventarioActualizado.getCantidad());
            existente.setUbicacion(inventarioActualizado.getUbicacion());
            return repository.save(existente);
        }).orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public Inventario obtenerPorProducto(Long idProducto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Inventario actualizarPorProducto(Long idProducto, Inventario inventario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void eliminarPorProducto(Long idProducto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}


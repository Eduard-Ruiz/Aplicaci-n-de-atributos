/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Producto;
import java.util.List;

public interface ProductoServicio {
    List<Producto> listarTodos();
    Producto obtenerPorId(Long id);
    Producto guardar(Producto producto);
    Producto actualizar(Long id, Producto producto);
    void eliminar(Long id);
}

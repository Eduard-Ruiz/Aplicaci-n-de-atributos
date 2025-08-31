/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */

import com.tienda.serviciosapi.modelo.Pago;
import java.util.List;


public interface PagoServicio {
    Pago crearPago(Pago pago);
    Pago actualizarPago(Long id, Pago pago);
    void eliminarPago(Long id);
    Pago obtenerPagoPorId(Long id);
    List<Pago> listarPagos();

    public Pago guardar(Pago pago);

    public Pago obtenerPorId(Long id);

    public Pago actualizar(Long id, Pago pago);

    public void eliminar(Long id);
}

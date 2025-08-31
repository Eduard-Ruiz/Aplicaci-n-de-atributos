/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

/**
 *
 * @author RuizX
 */


import com.tienda.serviciosapi.modelo.Envio;
import java.util.List;

public interface EnvioServicio {
    Envio crearEnvio(Envio envio);
    Envio actualizarEnvio(Long id, Envio envio);
    void eliminarEnvio(Long id);
    Envio obtenerEnvioPorId(Long id);
    List<Envio> listarEnvios();

    public void eliminar(Long id);

    public Envio actualizar(Long id, Envio envio);

    public Envio guardar(Envio envio);

    public Envio obtenerPorId(Long id);
}

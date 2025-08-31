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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import com.tienda.serviciosapi.repositorio.EnvioRepository;


@Service
public class EnvioServicioImpl implements EnvioServicio {

    private final EnvioRepository envioRepository;

    public EnvioServicioImpl(EnvioRepository envioRepository) {
        this.envioRepository = envioRepository;
    }

    @Override
    public Envio crearEnvio(Envio envio) {
        return envioRepository.save(envio);
    }

    @Override
    public Envio actualizarEnvio(Long id, Envio envio) {
        Envio existente = envioRepository.findById(id).orElseThrow();
        existente.setDireccion(envio.getDireccion());
        existente.setCiudad(envio.getCiudad());
        existente.setEstadoEnvio(envio.getEstadoEnvio());
        existente.setFechaEntrega(envio.getFechaEntrega());
        return envioRepository.save(existente);
    }

    @Override
    public void eliminarEnvio(Long id) {
        envioRepository.deleteById(id);
    }

    @Override
    public Envio obtenerEnvioPorId(Long id) {
        return envioRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Envio> listarEnvios() {
        return envioRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Envio actualizar(Long id, Envio envio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Envio guardar(Envio envio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Envio obtenerPorId(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

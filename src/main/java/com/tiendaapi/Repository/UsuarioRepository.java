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
import com.tienda.serviciosapi.modelo.Usuario;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar usuario por email (para autenticación/login)
    Optional<Usuario> findByEmail(String email);

    // Verificar si un email ya existe (validación de registro)
    boolean existsByEmail(String email);
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.serviciosapi.modelo;

/**
 *
 * @author RuizX
 */


import jakarta.persistence.*;

@Entity
@Table(name = "inventario")
public class Inventario {
    @Id
    @Column(name = "id_producto")
    private Integer idProducto;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id_producto")
    private Producto producto;

    private Integer stock;
    private String ubicacion;

    @Column(name = "actualizado_en", insertable=false, updatable=false)
    private java.time.LocalDateTime actualizadoEn;

    // getters y setters...
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.tienda.serviciosapi.servicio;

import com.tienda.serviciosapi.modelo.DetalleOrden;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RuizX
 */
public class DetalleOrdenServicioImplIT {
    
    public DetalleOrdenServicioImplIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of crear method, of class DetalleOrdenServicioImpl.
     */
    @Test
    public void testCrear() {
        System.out.println("crear");
        DetalleOrden detalle = null;
        DetalleOrdenServicioImpl instance = null;
        DetalleOrden expResult = null;
        DetalleOrden result = instance.crear(detalle);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of actualizar method, of class DetalleOrdenServicioImpl.
     */
    @Test
    public void testActualizar() {
        System.out.println("actualizar");
        Long id = null;
        DetalleOrden detalleActualizado = null;
        DetalleOrdenServicioImpl instance = null;
        DetalleOrden expResult = null;
        DetalleOrden result = instance.actualizar(id, detalleActualizado);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of eliminar method, of class DetalleOrdenServicioImpl.
     */
    @Test
    public void testEliminar() {
        System.out.println("eliminar");
        Long id = null;
        DetalleOrdenServicioImpl instance = null;
        instance.eliminar(id);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of obtenerPorId method, of class DetalleOrdenServicioImpl.
     */
    @Test
    public void testObtenerPorId() {
        System.out.println("obtenerPorId");
        Long id = null;
        DetalleOrdenServicioImpl instance = null;
        DetalleOrden expResult = null;
        DetalleOrden result = instance.obtenerPorId(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of listar method, of class DetalleOrdenServicioImpl.
     */
    @Test
    public void testListar() {
        System.out.println("listar");
        DetalleOrdenServicioImpl instance = null;
        List<DetalleOrden> expResult = null;
        List<DetalleOrden> result = instance.listar();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}

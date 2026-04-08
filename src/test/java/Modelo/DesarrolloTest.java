/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author samue
 */
public class DesarrolloTest {

    @Test
    public void testCalcularPromedio() {
        Desarrollo d = new Desarrollo(4.0, 5.0);
        assertEquals(4.5, d.calcularPromedio());
    }

    @Test
    public void testIncrementar() {
        Desarrollo d = new Desarrollo(4.0, 4.0);
        d.incrementar(0.5);
        assertEquals(4.5, d.calcularPromedio());
    }

    @Test
    public void testIncrementarConLimite() {
        Desarrollo d = new Desarrollo(5.0, 5.0);
        d.incrementar(0.5);
        assertEquals(5.0, d.calcularPromedio());
    }

    @Test
    public void testModificarNotas() {
        Desarrollo d = new Desarrollo(2.0, 3.0);
        d.modificarNotas(4.0, 4.0);
        assertEquals(4.0, d.calcularPromedio());
    }

    @Test
    public void testToString() {
        Desarrollo d = new Desarrollo(4.0, 4.0);
        String esperado = "Software: 4.0, Hardware: 4.0, Promedio: 4.0";
        assertEquals(esperado, d.toString());
    }
}
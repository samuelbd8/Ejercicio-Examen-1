/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EstudianteTest {

    @Test
    void testCalcularDefinitiva() {
        Desarrollo d = new Desarrollo(4.0, 4.0);
        Matematica m = new Matematica(3.0);
        Estudiante e = new Estudiante(22000, "Samuel", m, d);

        double esperada = (4.0 * 0.55) + (3.0 * 0.45);
        assertEquals(esperada, e.calcularDefinitiva(), 0.0001);
    }

    @Test
    void testAprueba() {
        Desarrollo d = new Desarrollo(5.0, 5.0);
        Matematica m = new Matematica(4.0);
        Estudiante e = new Estudiante(22001, "Ana", m, d);

        assertEquals("SI APRUEBA", e.aprueba());
    }

    @Test
    void testNoAprueba() {
        Desarrollo d = new Desarrollo(2.0, 2.0);
        Matematica m = new Matematica(2.0);
        Estudiante e = new Estudiante(22002, "Luis", m, d);

        assertEquals("NO APRUEBA", e.aprueba());
    }

    @Test
    void testIncrementarDesarrollo() {
        Desarrollo d = new Desarrollo(4.0, 4.0);
        Matematica m = new Matematica(3.0);
        Estudiante e = new Estudiante(22003, "Pedro", m, d);

        e.incrementarDesarrollo(0.5);
        assertEquals(4.5, d.calcularPromedio(), 0.0001);
    }

    @Test
    void testModificarMatematica() {
        Desarrollo d = new Desarrollo(4.0, 4.0);
        Matematica m = new Matematica(2.0);
        Estudiante e = new Estudiante(22004, "Maria", m, d);

        e.modificarMatematica(5.0);
        assertEquals(5.0, e.getMatematica().calcularPromedio(), 0.0001);
    }

    @Test
    void testModificarDesarrollo() {
        Desarrollo d = new Desarrollo(2.0, 2.0);
        Matematica m = new Matematica(3.0);
        Estudiante e = new Estudiante(22005, "Juan", m, d);

        e.modificarDesarrollo(5.0, 5.0);
        assertEquals(5.0, d.calcularPromedio(), 0.0001);
    }

    @Test
    void testGetters() {
        Desarrollo d = new Desarrollo(4.0, 4.0);
        Matematica m = new Matematica(3.5);
        Estudiante e = new Estudiante(21005, "Maria", m, d);

        assertEquals(21005, e.getCodigo());
        assertEquals("Maria", e.getNombre());
        assertEquals(3.5, e.getMatematica().calcularPromedio(), 0.0001);
        assertEquals(d, e.getDesarrollo());
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CursoTest {

    @Test
    public void testAgregarYBuscarEstudiante() {
        Curso curso = new Curso(2);

        Desarrollo d = new Desarrollo(4.0, 4.0);
        Matematica m = new Matematica(4.0);
        Estudiante e = new Estudiante(21001, "Juan", m, d);

        curso.agregarEstudiante(e);

        Estudiante encontrado = curso.buscarEstudiante(21001);

        assertEquals("Juan", encontrado.getNombre());
    }

    @Test
    public void testBuscarEstudianteNoExiste() {
        Curso curso = new Curso(1);
        assertNull(curso.buscarEstudiante(99999));
    }

    @Test
    public void testIncrementarDesarrolloTodos() {
        Curso curso = new Curso(1);

        Desarrollo d = new Desarrollo(4.0, 4.0);
        Matematica m = new Matematica(4.0);
        Estudiante e = new Estudiante(21001, "Juan", m, d);

        curso.agregarEstudiante(e);
        curso.incrementarDesarrolloTodos(0.5);

        assertEquals(4.5, d.calcularPromedio(), 0.0001);
    }

    @Test
    public void testOrdenarPorDefinitivaAscendente() {
        Curso curso = new Curso(2);

        Desarrollo d1 = new Desarrollo(2.0, 2.0);
        Desarrollo d2 = new Desarrollo(5.0, 5.0);

        Matematica m1 = new Matematica(2.0);
        Matematica m2 = new Matematica(5.0);

        Estudiante e1 = new Estudiante(21001, "Bajo", m1, d1);
        Estudiante e2 = new Estudiante(21002, "Alto", m2, d2);

        curso.agregarEstudiante(e2);
        curso.agregarEstudiante(e1);

        curso.ordenarPorDefinitivaAscendente();

        Estudiante primero = curso.buscarEstudiante(21001);

        assertEquals("Bajo", primero.getNombre());
    }
}
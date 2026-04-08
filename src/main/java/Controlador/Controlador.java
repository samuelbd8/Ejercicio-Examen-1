/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.*;
import Vista.Vista;

public class Controlador {

    private Vista vista;
    private Curso curso;

    public Controlador() {
        vista = new Vista();
        int cantidad = vista.pedirCantidad();
        curso = new Curso(cantidad);

        for (int i = 0; i < cantidad; i++) {
            vista.mostrarMensaje("--- Estudiante " + (i + 1) + " ---");

            int codigo      = vista.pedirCodigo();
            String nombre   = vista.pedirNombre();
            double notaMate = vista.pedirMatematica();
            double software = vista.pedirSoftware();
            double hardware = vista.pedirHardware();

            Matematica matematica = new Matematica(notaMate);
            Desarrollo desarrollo = new Desarrollo(hardware, software);
            Estudiante estudiante = new Estudiante(codigo, nombre, matematica, desarrollo);

            curso.agregarEstudiante(estudiante);
        }

        iniciarMenu();
    }

    private void iniciarMenu() {
        int opcion;
        do {
            opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    curso.ordenarPorDefinitivaAscendente();
                    curso.mostrarTodos(vista);
                    break;
                case 2:
                    double limite = vista.pedirLimite();
                    curso.mostrarMayoresQue(limite, vista);
                    break;
                case 3:
                    double incremento = vista.pedirIncremento();
                    curso.incrementarDesarrolloTodos(incremento);
                    vista.mostrarMensaje("Se aplico un incremento de " + incremento);
                    break;
                case 4:
                    int codigo = vista.pedirCodigo();
                    Estudiante e = curso.buscarEstudiante(codigo);
                    if (e != null) vista.mostrarMensaje(e.obtenerInfo());
                    else           vista.mostrarMensaje("No existe estudiante con ese codigo.");
                    break;
                case 5:
                    int codigoMod = vista.pedirCodigo();
                    Estudiante estudianteMod = curso.buscarEstudiante(codigoMod);
                    if (estudianteMod != null) {
                        int opcionMod = vista.mostrarMenuModificacion();
                        if (opcionMod == 1) {
                            double nuevaMate = vista.pedirMatematica();
                            estudianteMod.modificarMatematica(nuevaMate);
                        } else if (opcionMod == 2) {
                            double nuevoSoftware = vista.pedirSoftware();
                            double nuevoHardware = vista.pedirHardware();
                            estudianteMod.modificarDesarrollo(nuevoSoftware, nuevoHardware);
                        }
                        vista.mostrarMensaje("Nota modificada correctamente.");
                    } else {
                        vista.mostrarMensaje("Estudiante no encontrado.");
                    }
                    break;
                case 6:
                    vista.mostrarMensaje("Salio");
                    break;
                default:
                    vista.mostrarMensaje("Invalido");
            }
        } while (opcion != 6);
    }
}

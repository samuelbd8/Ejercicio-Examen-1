/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Curso {
    private Estudiante[] estudiantes;
    private int cantidad;
    private int iterador;

    public Curso(int cantidad) {
        this.cantidad = cantidad;
        estudiantes = new Estudiante[cantidad];
        iterador = 0;
    }

    public void agregarEstudiante(Estudiante e) {
        if (iterador < cantidad) {
            estudiantes[iterador] = e;
            iterador++;
        }
    }

    public void ordenarPorDefinitivaAscendente() {
        for (int i = 0; i < iterador - 1; i++) {
            for (int j = 0; j < iterador - i - 1; j++) {
                if (estudiantes[j].calcularDefinitiva() > estudiantes[j + 1].calcularDefinitiva()) {
                    Estudiante aux = estudiantes[j];
                    estudiantes[j] = estudiantes[j + 1];
                    estudiantes[j + 1] = aux;
                }
            }
        }
    }

    public void mostrarTodos(Vista.Vista vista) {
        for (int i = 0; i < iterador; i++) {
            // Polimorfismo: obtenerInfo() es abstracto en Persona
            vista.mostrarMensaje(estudiantes[i].obtenerInfo());
        }
    }

    public void mostrarMayoresQue(double limite, Vista.Vista vista) {
        for (int i = 0; i < iterador; i++) {
            Estudiante e = estudiantes[i];
            if (e.calcularDefinitiva() > limite) {
                vista.mostrarMensaje("Codigo: " + e.getCodigo()
                        + " | Nombre: " + e.getNombre()
                        + " | Definitiva: " + e.calcularDefinitiva());
            }
        }
    }

    public Estudiante buscarEstudiante(int codigo) {
        for (int i = 0; i < iterador; i++) {
            if (estudiantes[i].getCodigo() == codigo) return estudiantes[i];
        }
        return null;
    }

    public void incrementarDesarrolloTodos(double valor) {
        for (int i = 0; i < iterador; i++) {
            estudiantes[i].incrementarDesarrollo(valor);
        }
    }
}

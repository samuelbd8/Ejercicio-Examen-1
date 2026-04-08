/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import javax.swing.JOptionPane;

public class Vista {

    public int pedirCantidad() {
        int valor;
        do {
            valor = Integer.parseInt(JOptionPane.showInputDialog("Ingrese numero de estudiantes:"));
        } while (valor <= 0);
        return valor;
    }

    public int pedirCodigo() {
        int codigo;
        do {
            codigo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese codigo del estudiante:"));
        } while (codigo <= 21000);
        return codigo;
    }

    public String pedirNombre() {
        String nombre;
        do {
            nombre = JOptionPane.showInputDialog("Ingrese nombre:");
        } while (nombre == null || nombre.trim().isEmpty());
        return nombre;
    }

    public double pedirMatematica() {
        return pedirNota("Ingrese nota de Matematica (0 - 5):");
    }

    public double pedirSoftware() {
        return pedirNota("Ingrese nota de Software (0 - 5):");
    }

    public double pedirHardware() {
        return pedirNota("Ingrese nota de Hardware (0 - 5):");
    }

    private double pedirNota(String mensaje) {
        double nota;
        do {
            nota = Double.parseDouble(JOptionPane.showInputDialog(mensaje));
        } while (nota < 0 || nota > 5);
        return nota;
    }

    public double pedirLimite() {
        return pedirNota("Ingrese nota limite (0 - 5):");
    }

    public double pedirIncremento() {
        double incremento;
        do {
            incremento = Double.parseDouble(JOptionPane.showInputDialog("Ingrese incremento (0.0 - 0.5):"));
        } while (incremento < 0 || incremento > 0.5);
        return incremento;
    }

    public int mostrarMenu() {
        String[] opciones = {
            "Mostrar todos",
            "Mostrar mayores a una nota",
            "Incrementar desarrollo",
            "Buscar estudiante",
            "Modificar nota estudiante",
            "Salir"
        };

        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione una opcion:",
                "MENU",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        return seleccion + 1;
    }

    public int mostrarMenuModificacion() {
        String[] opciones = {
            "Modificar Matematica",
            "Modificar Desarrollo"
        };

        int seleccion = JOptionPane.showOptionDialog(
                null,
                "¿Que desea modificar?",
                "Modificar nota",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        return seleccion + 1;
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
}